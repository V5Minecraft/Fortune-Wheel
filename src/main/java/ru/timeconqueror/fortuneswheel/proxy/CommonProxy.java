package ru.timeconqueror.fortuneswheel.proxy;

import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import ru.timeconqueror.fortuneswheel.register.RegisterBlocks;
import ru.timeconqueror.fortuneswheel.tileentity.TileEntityFortunesWheel;

public class CommonProxy {
   public void preInit(FMLPreInitializationEvent event) {
      RegisterBlocks.register();
      GameRegistry.registerTileEntity(TileEntityFortunesWheel.class, "fortunes_wheel");
   }

   public void init(FMLInitializationEvent event) {
   }

   public void postInit(FMLPostInitializationEvent event) {
   }
}
