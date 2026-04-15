package ru.timeconqueror.fortuneswheel.block;

import net.minecraft.block.BlockDirectional;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import ru.timeconqueror.fortuneswheel.tileentity.TileEntityFortunesWheel;

public class BlockFortunesWheel extends BlockDirectional implements ITileEntityProvider {
   public BlockFortunesWheel() {
      super(Material.GLASS);
      this.setBlockUnbreakable();
      this.setUnlocalizedName("fortunes_wheel");
      this.setRegistryName("fortunes_wheel");
      this.setCreativeTab(CreativeTabs.DECORATIONS);
      this.setLightLevel(1.0F);
   }

   @Override
   public IBlockState getStateFromMeta(int meta) {
      return this.getDefaultState().withProperty(FACING, EnumFacing.getFront(meta & 7));
   }

   @Override
   public int getMetaFromState(IBlockState state) {
      return state.getValue(FACING).getIndex();
   }

   @Override
   protected BlockStateContainer createBlockState() {
      return new BlockStateContainer(this, FACING);
   }

   @Override
   public void onBlockPlacedBy(World worldIn, BlockPos pos, IBlockState state, EntityLivingBase placer, ItemStack stack) {
      if (placer instanceof EntityPlayer) {
         EnumFacing enumfacing = placer.getHorizontalFacing().getOpposite();
         worldIn.setBlockState(pos, this.getDefaultState().withProperty(FACING, enumfacing), 2);
      }
   }

   public boolean onBlockActivated(World worldIn, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing side, float hitX, float hitY, float hitZ) {
      if (worldIn.isRemote) {
         return true;
      } else {
         TileEntityFortunesWheel te = (TileEntityFortunesWheel) worldIn.getTileEntity(pos);
         te.onClickedByPlayer(player);
         return true;
      }
   }

   @Override
   public boolean isOpaqueCube(IBlockState state) {
      return false;
   }

   @Override
   public boolean isFullCube(IBlockState state) {
      return false;
   }

   @Override
   public BlockRenderLayer getBlockLayer() {
      return BlockRenderLayer.TRANSLUCENT;
   }

   public TileEntity createNewTileEntity(World worldIn, int meta) {
      return new TileEntityFortunesWheel();
   }
}
