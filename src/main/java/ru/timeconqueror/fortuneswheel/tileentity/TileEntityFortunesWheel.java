package ru.timeconqueror.fortuneswheel.tileentity;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ITickable;
import net.minecraft.util.math.AxisAlignedBB;
import ru.timeconqueror.fortuneswheel.FortunesWheel;

public class TileEntityFortunesWheel extends TileEntity implements ITickable {
   private int angle = 0;
   private int oldAngle = 0;
   private int ticks = 0;
   private boolean update = false;
   private TileEntityFortunesWheel.Stage stage;

   public TileEntityFortunesWheel() {
      this.stage = TileEntityFortunesWheel.Stage.WAITING;
   }

   public AxisAlignedBB getRenderBoundingBox() {
      return INFINITE_EXTENT_AABB;
   }

   public void update() {
      if (this.world == null) return;

      if (!this.world.isRemote && this.update) {
         this.markDirty();
         this.world.notifyBlockUpdate(this.pos, this.world.getBlockState(this.pos), this.world.getBlockState(this.pos), 3);
         this.update = false;
      }

      if (this.stage == Stage.SPINNING) {
         if (this.ticks >= 120 && !this.world.isRemote) {
            this.setStage(Stage.SHOWING_RESULT);
         }
         ++this.ticks;
      }
   }

   public void onClickedByPlayer(EntityPlayer player) {
      if (this.stage == TileEntityFortunesWheel.Stage.WAITING || this.stage == TileEntityFortunesWheel.Stage.SHOWING_RESULT) {
         this.setStage(TileEntityFortunesWheel.Stage.SPINNING);
      }
   }

   public TileEntityFortunesWheel.Stage getStage() {
      return this.stage;
   }

   public void setStage(TileEntityFortunesWheel.Stage stage) {
      this.stage = stage;
      this.onStageSetting();
      this.markDirty();
      this.update = true;
   }

   public SPacketUpdateTileEntity getUpdatePacket() {
      NBTTagCompound tag = new NBTTagCompound();
      this.writeToNBT(tag);
      return new SPacketUpdateTileEntity(this.pos, 0, tag);
   }

   public void readFromNBT(NBTTagCompound compound) {
      super.readFromNBT(compound);
      this.angle = compound.getInteger("angle");
      this.oldAngle = compound.getInteger("old_angle");
      this.ticks = compound.getInteger("ticks");
      this.stage = Stage.values()[compound.getInteger("stage")];
   }

   public NBTTagCompound writeToNBT(NBTTagCompound compound) {
      compound.setInteger("old_angle", this.oldAngle);
      compound.setInteger("angle", this.angle);
      compound.setInteger("ticks", this.ticks);
      compound.setInteger("stage", this.stage.ordinal());
      super.writeToNBT(compound);
      return compound;
   }

   public void onDataPacket(NetworkManager net, SPacketUpdateTileEntity pkt) {
      super.onDataPacket(net, pkt);
      this.readFromNBT(pkt.getNbtCompound());
   }

   private void onStageSetting() {
      if (this.stage == Stage.SPINNING) {
         this.ticks = 0;
         if (this.world != null && !this.world.isRemote) {
            int sector = FortunesWheel.rand.nextInt(8);
            int degrees = FortunesWheel.rand.nextInt(36) - 18;
            this.angle = sector * 45 + degrees + 22;
         }
      }

      if (this.stage == Stage.SHOWING_RESULT && this.world != null && !this.world.isRemote) {
         this.oldAngle = this.angle;
      }
   }

   public int getAngle() {
      return this.angle;
   }

   public int getOldAngle() {
      return this.oldAngle;
   }

   public int getTicks() {
      return this.ticks;
   }

   public enum Stage {
      WAITING,
      SPINNING,
      SHOWING_RESULT
   }

   @Override
   public NBTTagCompound getUpdateTag() {
      NBTTagCompound compound = new NBTTagCompound();
      this.writeToNBT(compound);
      return compound;
   }

   @Override
   public void handleUpdateTag(NBTTagCompound tag) {
      this.readFromNBT(tag);
   }
}
