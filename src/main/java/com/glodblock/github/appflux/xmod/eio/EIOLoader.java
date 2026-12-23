package com.glodblock.github.appflux.xmod.eio;

import appeng.api.config.Actionable;
import com.enderio.enderio.content.conduits.type.energy.EnergyConduitStorage;
import com.glodblock.github.appflux.common.me.energy.EnergyCasters;
import com.glodblock.github.appflux.common.me.key.FluxKey;
import com.glodblock.github.appflux.common.me.key.type.EnergyType;
import com.glodblock.github.appflux.config.AFConfig;
import com.glodblock.github.appflux.xmod.ModConstants;
import com.glodblock.github.glodium.registry.RegistryHandler;
import com.glodblock.github.glodium.xmod.ThirdParty;
import com.glodblock.github.glodium.xmod.XModLoader;
import net.neoforged.neoforge.transfer.transaction.Transaction;

@ThirdParty(ModConstants.EIO)
public class EIOLoader implements XModLoader {

    @Override
    public String modid() {
        return ModConstants.EIO;
    }

    @Override
    public void loadCommon() {
        EnergyCasters.addHandler(EnergyConduitStorage.class, (accepter, storage, source) -> {
            int actuallyDrained = 0;
            try (var transaction = Transaction.openRoot()) {
                int toAdd = (int) Math.min(AFConfig.getFluxAccessorIO(), Integer.MAX_VALUE);
                toAdd = (int) storage.getInventory().extract(FluxKey.of(EnergyType.FE), toAdd, Actionable.SIMULATE, source);
                if (toAdd > 0) {
                    var actuallyAdded = accepter.insert(toAdd, transaction);
                    actuallyDrained = (int) storage.getInventory().extract(FluxKey.of(EnergyType.FE), actuallyAdded, Actionable.MODULATE, source);
                    if (actuallyAdded == actuallyDrained) {
                        transaction.commit();
                        return actuallyDrained;
                    }
                }
            }
            if (actuallyDrained > 0) {
                try (var transaction = Transaction.openRoot()) {
                    accepter.insert(actuallyDrained, transaction);
                    transaction.commit();
                    return actuallyDrained;
                }
            }
            return 0;
        });
    }

    @Override
    public void loadClient() {

    }

    @Override
    public void onRegister(RegistryHandler registryHandler) {

    }

}
