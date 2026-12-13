package com.langlock;

import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = LangLock.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEvents {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            Minecraft mc = Minecraft.getInstance();
            // Si el jugador tenía otro idioma guardado, se pasa a inglés.
            if (!LangLock.ALLOWED.contains(mc.options.languageCode)) {
                mc.options.languageCode = "en_us";
                mc.getLanguageManager().setSelected("en_us");
                mc.options.save();
            }
        });
    }
}
