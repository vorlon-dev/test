package com.zen.music.zenmusic.lossless;

import p000.AbstractC2606oe;
import p000.gs0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public enum NativePcmEncoding {
    PCM_I16(0, 2),
    PCM_I24_PACKED(1, 3),
    PCM_I32(2, 4),
    PCM_FLOAT(3, 4);

    private static final /* synthetic */ gs0 $ENTRIES = AbstractC2606oe.m8104t(values());
    private final int bytesPerSample;
    private final int nativeValue;

    NativePcmEncoding(int i, int i2) {
        this.nativeValue = i;
        this.bytesPerSample = i2;
    }

    public static gs0 getEntries() {
        return $ENTRIES;
    }

    public final int getBytesPerSample$android_lossless_release() {
        return this.bytesPerSample;
    }

    public final int getNativeValue$android_lossless_release() {
        return this.nativeValue;
    }
}
