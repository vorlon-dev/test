package io.ktor.utils.p007io.core;

import p000.C2757rs;
import p000.g36;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class BuffersKt {
    public static final boolean isEmpty(C2757rs c2757rs) {
        c2757rs.getClass();
        return c2757rs.f14975c == 0;
    }

    public static final byte[] readBytes(C2757rs c2757rs, int i) {
        c2757rs.getClass();
        return g36.m4029o(c2757rs, i);
    }

    public static byte[] readBytes$default(C2757rs c2757rs, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = (int) c2757rs.f14975c;
        }
        return readBytes(c2757rs, i);
    }
}
