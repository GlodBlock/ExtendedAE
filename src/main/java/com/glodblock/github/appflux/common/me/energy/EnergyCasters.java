package com.glodblock.github.appflux.common.me.energy;

import net.neoforged.neoforge.transfer.energy.EnergyHandler;

import java.util.IdentityHashMap;

public class EnergyCasters {

    private static final IdentityHashMap<Class<?>, UniversalEnergyHandler.Handler<?>> TYPE_HANDLERS = new IdentityHashMap<>();

    public static <T extends EnergyHandler> void addHandler(Class<?> type, UniversalEnergyHandler.Handler<T> handler) {
        TYPE_HANDLERS.put(type, handler);
    }

    @SuppressWarnings("unchecked")
    public static <T extends EnergyHandler> UniversalEnergyHandler.Handler<EnergyHandler> lookup(Class<T> type) {
        return (UniversalEnergyHandler.Handler<EnergyHandler>) TYPE_HANDLERS.get(type);
    }

}
