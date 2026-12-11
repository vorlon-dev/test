package com.zen.music.zenmusic.lossless;

import android.util.Log;
import p000.w95;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class NativeAudioEngineKt {
    public static final void broadcastNativeEqualizer(boolean z, float[] fArr) {
        fArr.getClass();
        if (fArr.length == 15 && NativeAudioEngine.Companion.getLibraryLoaded()) {
            int length = fArr.length;
            float[] fArr2 = new float[length];
            for (int i = 0; i < length; i++) {
                float f = fArr[i];
                fArr2[i] = Math.abs(f) <= Float.MAX_VALUE ? w95.m10940e(f, -8.0f, 8.0f) : 0.0f;
            }
            try {
                nativeBroadcastEqualizer(z, fArr2);
            } catch (LinkageError e) {
                Log.e(NativeAudioEngine.TAG, "EQ broadcast failed; native DSP stays off", e);
            }
        }
    }

    private static final native void nativeBroadcastEqualizer(boolean z, float[] fArr);
}
