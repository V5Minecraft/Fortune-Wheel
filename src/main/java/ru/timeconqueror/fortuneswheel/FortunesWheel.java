package ru.timeconqueror.fortuneswheel;

import java.util.Random;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import ru.timeconqueror.fortuneswheel.proxy.CommonProxy;

@Mod(modid = "fortuneswheel", dependencies = "required-after:timecore;", name = "Fortune's Wheel", version = "1.0.0")
public class FortunesWheel {
   public static Random rand = new Random();

   @SidedProxy(clientSide = "ru.timeconqueror.fortuneswheel.proxy.ClientProxy", serverSide = "ru.timeconqueror.fortuneswheel.proxy.CommonProxy")
   public static CommonProxy proxy;

   @Mod.EventHandler
   public void preInit(FMLPreInitializationEvent event) {
      proxy.preInit(event);
   }

   @Mod.EventHandler
   public void init(FMLInitializationEvent event) {
      proxy.init(event);
   }

   @Mod.EventHandler
   public void postInit(FMLPostInitializationEvent event) {
      proxy.postInit(event);
   }
}
