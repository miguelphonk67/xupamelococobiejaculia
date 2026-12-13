package com.langlock;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.ObjectSelectionList;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.LanguageSelectScreen;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Mod.EventBusSubscriber(modid = LangLock.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ClientEvents {

    @SubscribeEvent
    public static void onScreenInit(ScreenEvent.Init.Post event) {
        if (!(event.getScreen() instanceof LanguageSelectScreen screen)) return;
        Minecraft mc = Minecraft.getInstance();

        // Si la fuente Unicode estaba activada, se apaga (ya no se puede cambiar desde esta pantalla).
        if (mc.options.forceUnicodeFont().get()) {
            mc.options.forceUnicodeFont().set(false);
        }

        filterLanguageList(event, mc);
        removeUnicodeButton(event, screen);
    }

    private static void filterLanguageList(ScreenEvent.Init.Post event, Minecraft mc) {
        // La lista de la pantalla se construye recorriendo este mismo mapa, en el mismo orden.
        List<String> codes = new ArrayList<>(mc.getLanguageManager().getLanguages().keySet());

        for (GuiEventListener listener : event.getListenersList()) {
            if (listener instanceof ObjectSelectionList<?> list) {
                if (list.children().size() != codes.size()) return; // seguridad

                for (int i = codes.size() - 1; i >= 0; i--) {
                    if (!LangLock.ALLOWED.contains(codes.get(i))) {
                        list.children().remove(i);
                    }
                }
                list.setScrollAmount(0);
                return;
            }
        }
    }

    private static void removeUnicodeButton(ScreenEvent.Init.Post event, LanguageSelectScreen screen) {
        List<AbstractWidget> buttons = new ArrayList<>();
        for (GuiEventListener listener : event.getListenersList()) {
            if (listener instanceof AbstractWidget widget) buttons.add(widget);
        }
        // La pantalla tiene 2 botones: Unicode (izquierda) y Hecho (derecha).
        if (buttons.size() != 2) return;

        buttons.sort(Comparator.comparingInt(AbstractWidget::getX));
        event.removeListener(buttons.get(0));

        // Se centra el botón "Hecho".
        AbstractWidget done = buttons.get(1);
        done.setWidth(200);
        done.setX(screen.width / 2 - 100);
    }
}
