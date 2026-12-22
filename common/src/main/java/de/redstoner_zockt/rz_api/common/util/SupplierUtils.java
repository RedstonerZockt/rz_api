package de.redstoner_zockt.rz_api.common.util;

import java.util.function.Function;
import java.util.function.Supplier;

public class SupplierUtils {
    public static <T, R> Supplier<R> fromFunction(Function<T, R> function, Supplier<T> in) {
        return () -> function.apply(in.get());
    }
}
