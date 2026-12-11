package io.ktor.utils.p007io.core.internal;

import p000.j40;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class NumbersKt {
    public static final Void failLongToIntConversion(long j, String str) {
        str.getClass();
        throw new IllegalArgumentException("Long value " + j + " of " + str + " doesn't fit into 32-bit integer");
    }

    public static final int toIntOrFail(long j, String str) {
        str.getClass();
        if (j < 2147483647L) {
            return (int) j;
        }
        failLongToIntConversion(j, str);
        throw new j40(3);
    }
}
