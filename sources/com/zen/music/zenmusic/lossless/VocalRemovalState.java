package com.zen.music.zenmusic.lossless;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class VocalRemovalState {
    public static final VocalRemovalState INSTANCE = new VocalRemovalState();
    private static volatile float amount;

    private VocalRemovalState() {
    }

    public final float getAmount() {
        return amount;
    }

    public final void setAmount(float f) {
        amount = f;
    }
}
