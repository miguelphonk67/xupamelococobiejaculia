package com.langlock;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

import java.util.Set;

@Mod(LangLock.MODID)
public class LangLock {
    public static final String MODID = "langlock";

    /** Idiomas permitidos. Para agregar otro (ej. "en_gb") solo añádelo aquí. */
    public static final Set<String> ALLOWED = Set.of("en_us", "es_es");

    /**
     * Canal obligatorio en cliente y servidor. Si el cliente no tiene el mod,
     * Forge rechaza la conexión durante el handshake de login.
     * Este número es la versión del protocolo, no la del mod: subirlo
     * solo hace falta si quieres obligar a actualizar a todos.
     */
    private static final String PROTOCOL = "1";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(MODID, "main"),
            () -> PROTOCOL,
            PROTOCOL::equals,
            PROTOCOL::equals
    );

    public LangLock() {
    }
}
