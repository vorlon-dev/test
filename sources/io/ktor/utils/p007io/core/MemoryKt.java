package io.ktor.utils.p007io.core;

import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class MemoryKt {
    public static final void storeIntAt(byte[] bArr, int i, int i2) {
        bArr.getClass();
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    public static final <T> T withMemory(int i, n91 n91Var) {
        n91Var.getClass();
        return (T) n91Var.invoke(new byte[i]);
    }

    public static /* synthetic */ void Memory$annotations() {
    }
}
