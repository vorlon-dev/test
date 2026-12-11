package io.ktor.util;

import io.ktor.utils.p007io.InternalAPI;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class BytesKt {
    @InternalAPI
    public static final short readShort(byte[] bArr, int i) {
        bArr.getClass();
        return (short) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }
}
