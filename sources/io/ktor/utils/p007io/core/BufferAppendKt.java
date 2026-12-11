package io.ktor.utils.p007io.core;

import p000.C2757rs;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class BufferAppendKt {
    public static final int writeBufferAppend(C2757rs c2757rs, C2757rs c2757rs2, int i) {
        c2757rs.getClass();
        c2757rs2.getClass();
        long jMin = Math.min(c2757rs2.f14975c, i);
        c2757rs.write(c2757rs2, jMin);
        return (int) jMin;
    }
}
