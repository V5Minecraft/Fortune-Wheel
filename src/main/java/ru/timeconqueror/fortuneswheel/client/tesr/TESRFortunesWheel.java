package ru.timeconqueror.fortuneswheel.client.tesr;

import java.util.List;

import net.minecraft.block.BlockDirectional;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import ru.timeconqueror.fortuneswheel.tileentity.TileEntityFortunesWheel;
import ru.timeconqueror.timecore.api.client.obj.ObjModelLoader;
import ru.timeconqueror.timecore.api.client.obj.model.AbstractObjModel;
import ru.timeconqueror.timecore.api.client.obj.model.ObjModelRenderer;

public class TESRFortunesWheel extends TileEntitySpecialRenderer<TileEntityFortunesWheel> {
   private static final AbstractObjModel MODEL_STAND = ObjModelLoader.load(new ResourceLocation("fortuneswheel", "models/block/stand.obj"));
   private static final AbstractObjModel MODEL_WHEEL = ObjModelLoader.load(new ResourceLocation("fortuneswheel", "models/block/fortune_wheel.obj"));
   private static final ResourceLocation TEXTURE_STAND = new ResourceLocation("fortuneswheel", "textures/blocks/stand.png");
   private static final ResourceLocation TEXTURE_WHEEL = new ResourceLocation("fortuneswheel", "textures/blocks/fortune_wheel.png");
   private static final ResourceLocation TEXTURE_DIRT = new ResourceLocation("textures/blocks/grass_side.png");
   private static ObjModelRenderer spinningPart;
   private static ObjModelRenderer centerPart;

   @Override
   public void render(TileEntityFortunesWheel te, double x, double y, double z, float partialTicks, int destroyStage, float alpha) {
      GlStateManager.pushMatrix();
      GlStateManager.translate(x + 0.5, y + 0.5, z + 0.5);
      GlStateManager.rotate(180.0F, 0.0F, 1.0F, 0.0F);
      EnumFacing enumfacing = te.getWorld().getBlockState(te.getPos()).getValue(BlockDirectional.FACING);
      int angleModifier = enumfacing.getHorizontalIndex();
      GlStateManager.rotate((float) (-90 * angleModifier), 0.0F, 1.0F, 0.0F);
      this.bindTexture(TEXTURE_STAND);
      float f = 0.0625F;
      MODEL_STAND.renderAll(f);
      GlStateManager.rotate(180.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.translate(0.0F, 1.5F, 0.0F);
      GlStateManager.disableLighting();
      this.bindTexture(TEXTURE_WHEEL);
      MODEL_WHEEL.renderAllExcept(1.0F, spinningPart, centerPart);
      int resultAngle = te.getAngle();
      int oldAngle = te.getOldAngle();
      double angle;

      if (te.getStage() == TileEntityFortunesWheel.Stage.SPINNING) {
         double ticks = te.getTicks();
         double progress = Math.min(1.0D, ticks / 120.0D);
         int circlesCount = 5;
         angle = (double) oldAngle + (double) (360 * circlesCount + resultAngle - oldAngle) * this.func(progress);
         GlStateManager.rotate((float) angle, 0.0F, 0.0F, 1.0F);
      } else {
         GlStateManager.rotate((float) resultAngle, 0.0F, 0.0F, 1.0F);
      }

      MODEL_WHEEL.renderOnly(1.0F, spinningPart, centerPart);
      GlStateManager.translate(0.0F, 0.0F, 0.255F);
      GlStateManager.scale(0.17F, 0.17F, 0.0F);
      GlStateManager.translate(0.5F, 0.5F, 0.0F);
      GlStateManager.rotate(-180.0F, 0.0F, 0.0F, 1.0F);
      this.bindTexture(TEXTURE_DIRT);
      Tessellator tess = Tessellator.getInstance();
      BufferBuilder buffer = tess.getBuffer();
      buffer.begin(7, DefaultVertexFormats.POSITION_TEX);
      buffer.pos(0.0D, 0.0D, 0.0D).tex(0.0D, 0.0D).endVertex();
      buffer.pos(1.0D, 0.0D, 0.0D).tex(1.0D, 0.0D).endVertex();
      buffer.pos(1.0D, 1.0D, 0.0D).tex(1.0D, 1.0D).endVertex();
      buffer.pos(0.0D, 1.0D, 0.0D).tex(0.0D, 1.0D).endVertex();
      tess.draw();
      GlStateManager.enableLighting();
      GlStateManager.popMatrix();
   }

   private double func(double x) {
      return x < 0.5D ? 8.0D * Math.pow(x, 4.0D) : -8.0D * Math.pow(x - 1.0D, 4.0D) + 1.0D;
   }

   static {
      List<ObjModelRenderer> parts = MODEL_WHEEL.getParts();
      spinningPart = null;

      for (ObjModelRenderer part : parts) {
         if (part.getName().equals("Circle_main")) {
            spinningPart = part;
         }

         if (part.getName().equals("Circle_center")) {
            centerPart = part;
         }
      }

      MODEL_WHEEL.clearDuplications();
   }
}
