package com.zen.music.zenmusic.lossless;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SpatialAudioState {
    public static final SpatialAudioState INSTANCE = new SpatialAudioState();
    private static volatile int mode;
    private static volatile float room;

    private SpatialAudioState() {
    }

    public final int getMode() {
        return mode;
    }

    public final float getRoom() {
        return room;
    }

    public final void setMode(int i) {
        mode = i;
    }

    public final void setRoom(float f) {
        room = f;
    }
}
