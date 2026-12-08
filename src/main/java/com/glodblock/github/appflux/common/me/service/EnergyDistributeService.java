package com.glodblock.github.appflux.common.me.service;

import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridService;
import appeng.api.networking.IGridServiceProvider;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;

public class EnergyDistributeService implements IGridService, IGridServiceProvider {

    private final Map<IGridNode, IEnergyDistributor> distributors = new IdentityHashMap<>();
    // IdentityHashMap is faster
    private final Map<Level, Set<IEnergyDistributor>> activeNodes = new IdentityHashMap<>();
    private long tickCounter = 0;

    public EnergyDistributeService() {
        // NO-OP
    }

    @Override
    public void onServerStartTick() {
        this.tickCounter++;
    }

    @Override
    public void onLevelEndTick(Level level) {
        var nodes = this.activeNodes.get(level);
        if (nodes != null) {
            for (var dis : nodes) {
                if (dis.isActive()) {
                    dis.distribute(this.tickCounter);
                }
            }
        }
        for (var dis : this.deprecatedSet) {
            if (dis.isActive()) {
                dis.distribute(this.tickCounter);
            }
        }
    }

    @Override
    public void removeNode(IGridNode gridNode) {
        var node = this.distributors.get(gridNode);
        if (node != null) {
            node.setServiceHost(null);
            this.deprecatedSet.remove(node);
            var nodes = this.activeNodes.get(gridNode.getLevel());
            if (nodes != null) {
                nodes.remove(node);
            }
            this.distributors.remove(gridNode);
        }
    }

    @Override
    public void addNode(IGridNode gridNode, @Nullable CompoundTag savedData) {
        var distributor = gridNode.getService(IEnergyDistributor.class);
        if (distributor != null) {
            this.distributors.put(gridNode, distributor);
            distributor.setServiceHost(this);
        }
    }

    public void wake(Level world, IEnergyDistributor node) {
        this.activeNodes.computeIfAbsent(world, _ -> Collections.newSetFromMap(new IdentityHashMap<>())).add(node);
    }

    public void sleep(Level world, IEnergyDistributor node) {
        this.activeNodes.computeIfAbsent(world, _ -> Collections.newSetFromMap(new IdentityHashMap<>())).remove(node);
    }

    // Old API for other mods
    private final Set<IEnergyDistributor> deprecatedSet = Collections.newSetFromMap(new IdentityHashMap<>());

    @Deprecated(forRemoval = true)
    public void sleep(IEnergyDistributor node) {
        this.deprecatedSet.remove(node);
    }

    @Deprecated(forRemoval = true)
    public void wake(IEnergyDistributor node) {
        this.deprecatedSet.add(node);
    }

}
