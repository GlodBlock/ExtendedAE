package com.glodblock.github.appflux.xmod.gtceu;

import com.gregtechceu.gtceu.api.capability.compat.FeCompat;

public class EUtil {

    public static long toEU(long fe) {
        return fe / FeCompat.ratio(true);
    }

    public static long toFe(long eu) {
        return eu * FeCompat.ratio(false);
    }

    public static long toFeSafe(long eu) {
        var high128 = Math.multiplyHigh(eu, FeCompat.ratio(false));
        var low128 = eu * FeCompat.ratio(false);
        if (high128 != (low128 >> 63)) {
            return eu > 0 ? Long.MAX_VALUE : Long.MIN_VALUE;
        }
        return low128;
    }

}
