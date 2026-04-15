package ru.timeconqueror.fortuneswheel.proxy;

import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import ru.timeconqueror.fortuneswheel.client.tesr.TESRFortunesWheel;
import ru.timeconqueror.fortuneswheel.register.RegisterBlocks;
import ru.timeconqueror.fortuneswheel.tileentity.TileEntityFortunesWheel;

public class ClientProxy extends CommonProxy {
   public void preInit(FMLPreInitializationEvent event) {
      super.preInit(event);
      ClientRegistry.bindTileEntitySpecialRenderer(TileEntityFortunesWheel.class, new TESRFortunesWheel());
   }

   public void init(FMLInitializationEvent event) {
      super.init(event);
      RegisterBlocks.registerRender();
   }

   public void postInit(FMLPostInitializationEvent event) {
      super.postInit(event);
   }
}
