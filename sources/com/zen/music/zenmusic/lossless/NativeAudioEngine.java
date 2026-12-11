package com.zen.music.zenmusic.lossless;

import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;
import kotlin.Unit;
import p000.C0522cg;
import p000.n91;
import p000.si0;
import p000.w95;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class NativeAudioEngine implements Closeable {
    public static final int CLARITY_PRESET_DAC = 3;
    public static final int CLARITY_PRESET_HEADPHONE = 2;
    public static final int CLARITY_PRESET_REFERENCE = 0;
    public static final int CLARITY_PRESET_SPEAKER = 1;
    public static final int CLARITY_TRIM_COUNT = 8;
    public static final float CLARITY_TRIM_MAX_DB = 12.0f;
    public static final Companion Companion = new Companion(null);
    public static final int EQUALIZER_BAND_COUNT = 15;
    public static final float EQ_MAX_GAIN_DB = 8.0f;
    public static final String TAG = "ZenLosslessEngine";
    private static volatile NativeAudioEngine instance;
    private static final boolean libraryLoaded;
    private final Object handleLock = new Object();
    private volatile long nativeHandle;
    private volatile boolean systemFlattened;

    static {
        boolean z = false;
        try {
            System.loadLibrary("zen_lossless_audio");
            z = true;
        } catch (LinkageError e) {
            Log.e(TAG, "Could not load native audio library", e);
        } catch (SecurityException e2) {
            Log.e(TAG, "Native audio loading was blocked", e2);
        }
        libraryLoaded = z;
    }

    public NativeAudioEngine() {
        long jNativeCreate = 0;
        if (libraryLoaded) {
            try {
                jNativeCreate = nativeCreate();
            } catch (LinkageError e) {
                Log.e(TAG, "Native audio engine is unavailable; using Android audio", e);
            }
        }
        this.nativeHandle = jNativeCreate;
    }

    private final native long nativeBufferedFrames(long j);

    private final native boolean nativeConfigureMediaProcessor(long j, int i, int i2, int i3);

    private final native long nativeCreate();

    private final native void nativeDestroy(long j);

    private final native int nativeFlushMediaProcessor(long j, ByteBuffer byteBuffer, int i, int i2);

    private final native void nativeFlushOutput(long j);

    private final native void nativeFlushResampler(long j);

    private final native boolean nativeIsBitPerfect(long j);

    private final native boolean nativeIsRunning(long j);

    private final native int nativeOutputSampleRate(long j);

    private final native int nativeProcessMediaPcm(long j, ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, int i3, int i4, int i5);

    private final native long nativeRateAdaptationCount(long j);

    private final native long nativeRenderedFrames(long j);

    private final native int nativeRequestedSampleRate(long j);

    private final native void nativeResetMediaProcessor(long j);

    private final native void nativeSetBitPerfect(long j, boolean z);

    private final native void nativeSetClarityAtmosBypass(long j, boolean z);

    private final native void nativeSetClarityPreset(long j, int i);

    private final native void nativeSetClarityTrims(long j, float[] fArr);

    private final native void nativeSetClarityWet(long j, float f);

    private final native void nativeSetEqualizer(long j, boolean z, float[] fArr);

    private final native void nativeSetOutputVolume(long j, float f);

    private final native void nativeSetPlaying(long j, boolean z);

    private final native void nativeSetStudioMasterClarity(long j, boolean z);

    private final native boolean nativeStart(long j, int i);

    private final native void nativeStop(long j);

    private final native long nativeStreamOpenCount(long j);

    private final native long nativeStreamRestartCount(long j);

    private final native long nativeUnderrunCount(long j);

    private final native int nativeWritePcm(long j, ByteBuffer byteBuffer, int i, int i2, int i3, int i4, int i5);

    private final native int nativeWriteProcessedPcm(long j, ByteBuffer byteBuffer, int i, int i2, int i3, int i4);

    public static /* synthetic */ boolean start$default(NativeAudioEngine nativeAudioEngine, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return nativeAudioEngine.start(i);
    }

    private final <T> T withHandle(T t, n91 n91Var) {
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    t = (T) n91Var.invoke(Long.valueOf(j));
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return t;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            this.nativeHandle = 0L;
            if (j != 0) {
                try {
                    nativeDestroy(j);
                } catch (LinkageError e) {
                    Log.e(TAG, "Could not release native audio engine", e);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final boolean configureMediaProcessor(int i, int i2, int i3) {
        boolean zNativeConfigureMediaProcessor = false;
        if (i <= 0 || i2 <= 0) {
            C0522cg.m1952l("Failed requirement.");
            return false;
        }
        if (1 > i3 || i3 >= 3) {
            C0522cg.m1952l("Failed requirement.");
            return false;
        }
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    zNativeConfigureMediaProcessor = nativeConfigureMediaProcessor(j, i, i2, i3);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return zNativeConfigureMediaProcessor;
    }

    public final int flushMediaProcessor(ByteBuffer byteBuffer, int i) {
        int iNativeFlushMediaProcessor;
        NativeAudioEngine nativeAudioEngine;
        byteBuffer.getClass();
        if (!byteBuffer.isDirect()) {
            C0522cg.m1952l("Failed requirement.");
            return 0;
        }
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            iNativeFlushMediaProcessor = -1;
            if (j != 0) {
                try {
                    nativeAudioEngine = this;
                    try {
                        iNativeFlushMediaProcessor = nativeAudioEngine.nativeFlushMediaProcessor(j, byteBuffer, byteBuffer.position(), i);
                    } catch (LinkageError e) {
                        e = e;
                        LinkageError linkageError = e;
                        nativeAudioEngine.nativeHandle = 0L;
                        Log.e(TAG, "Native audio call failed; falling back to Android audio", linkageError);
                    }
                } catch (LinkageError e2) {
                    e = e2;
                    nativeAudioEngine = this;
                }
            }
        }
        return iNativeFlushMediaProcessor;
    }

    public final void flushOutput() {
        Unit unit = Unit.INSTANCE;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeFlushOutput(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final void flushResampler() {
        Unit unit = Unit.INSTANCE;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeFlushResampler(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final long getBufferedFrames() {
        long jNativeBufferedFrames;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            jNativeBufferedFrames = 0;
            if (j != 0) {
                try {
                    jNativeBufferedFrames = nativeBufferedFrames(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return jNativeBufferedFrames;
    }

    public final int getOutputSampleRate() {
        int iNativeOutputSampleRate;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            iNativeOutputSampleRate = 0;
            if (j != 0) {
                try {
                    iNativeOutputSampleRate = nativeOutputSampleRate(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return iNativeOutputSampleRate;
    }

    public final long getRateAdaptationCount() {
        long jNativeRateAdaptationCount;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            jNativeRateAdaptationCount = 0;
            if (j != 0) {
                try {
                    jNativeRateAdaptationCount = nativeRateAdaptationCount(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return jNativeRateAdaptationCount;
    }

    public final long getRenderedFrames() {
        long jNativeRenderedFrames;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            jNativeRenderedFrames = 0;
            if (j != 0) {
                try {
                    jNativeRenderedFrames = nativeRenderedFrames(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return jNativeRenderedFrames;
    }

    public final int getRequestedSampleRate() {
        int iNativeRequestedSampleRate;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            iNativeRequestedSampleRate = 0;
            if (j != 0) {
                try {
                    iNativeRequestedSampleRate = nativeRequestedSampleRate(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return iNativeRequestedSampleRate;
    }

    public final long getStreamOpenCount() {
        long jNativeStreamOpenCount;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            jNativeStreamOpenCount = 0;
            if (j != 0) {
                try {
                    jNativeStreamOpenCount = nativeStreamOpenCount(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return jNativeStreamOpenCount;
    }

    public final long getStreamRestartCount() {
        long jNativeStreamRestartCount;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            jNativeStreamRestartCount = 0;
            if (j != 0) {
                try {
                    jNativeStreamRestartCount = nativeStreamRestartCount(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return jNativeStreamRestartCount;
    }

    public final boolean getSystemFlattened() {
        return this.systemFlattened;
    }

    public final long getUnderrunCount() {
        long jNativeUnderrunCount;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            jNativeUnderrunCount = 0;
            if (j != 0) {
                try {
                    jNativeUnderrunCount = nativeUnderrunCount(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return jNativeUnderrunCount;
    }

    public final boolean isAvailable() {
        return this.nativeHandle != 0;
    }

    public final boolean isBitPerfectActive() {
        boolean zNativeIsBitPerfect;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            zNativeIsBitPerfect = false;
            if (j != 0) {
                try {
                    zNativeIsBitPerfect = nativeIsBitPerfect(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return zNativeIsBitPerfect;
    }

    public final boolean isRunning() {
        boolean zNativeIsRunning;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            zNativeIsRunning = false;
            if (j != 0) {
                try {
                    zNativeIsRunning = nativeIsRunning(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return zNativeIsRunning;
    }

    public final int processMediaPcm(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, int i3, NativePcmEncoding nativePcmEncoding, int i4) {
        int iNativeProcessMediaPcm;
        byteBuffer.getClass();
        byteBuffer2.getClass();
        nativePcmEncoding.getClass();
        if (!byteBuffer.isDirect() || !byteBuffer2.isDirect()) {
            C0522cg.m1952l("Native PCM buffers must be direct");
            return 0;
        }
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            iNativeProcessMediaPcm = -1;
            if (j != 0) {
                try {
                    iNativeProcessMediaPcm = nativeProcessMediaPcm(j, byteBuffer, i, byteBuffer2, i2, i3, nativePcmEncoding.getNativeValue$android_lossless_release(), i4);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return iNativeProcessMediaPcm;
    }

    public final void resetMediaProcessor() {
        Unit unit = Unit.INSTANCE;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeResetMediaProcessor(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final void setBitPerfect(boolean z) {
        Unit unit = Unit.INSTANCE;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeSetBitPerfect(j, z);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final void setClarityAtmosBypass(boolean z) {
        if (this.systemFlattened) {
            return;
        }
        Unit unit = Unit.INSTANCE;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeSetClarityAtmosBypass(j, z);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final void setClarityPreset(int i) {
        if (this.systemFlattened) {
            return;
        }
        Unit unit = Unit.INSTANCE;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeSetClarityPreset(j, i);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final void setClarityTrims(float[] fArr) {
        fArr.getClass();
        if (this.systemFlattened) {
            return;
        }
        if (fArr.length != 8) {
            C0522cg.m1952l("Expected 8 clarity trims");
            return;
        }
        int length = fArr.length;
        float[] fArr2 = new float[length];
        for (int i = 0; i < length; i++) {
            float f = fArr[i];
            fArr2[i] = Math.abs(f) <= Float.MAX_VALUE ? w95.m10940e(f, -12.0f, 12.0f) : 0.0f;
        }
        Unit unit = Unit.INSTANCE;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeSetClarityTrims(j, fArr2);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final void setClarityWet(float f) {
        if (this.systemFlattened) {
            return;
        }
        Unit unit = Unit.INSTANCE;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeSetClarityWet(j, w95.m10940e(f, 0.0f, 1.0f));
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final void setEqualizer(boolean z, float[] fArr) {
        fArr.getClass();
        if (this.systemFlattened) {
            return;
        }
        if (fArr.length != 15) {
            C0522cg.m1952l("Expected 15 equalizer bands");
            return;
        }
        int length = fArr.length;
        float[] fArr2 = new float[length];
        for (int i = 0; i < length; i++) {
            float f = fArr[i];
            fArr2[i] = Math.abs(f) <= Float.MAX_VALUE ? w95.m10940e(f, -8.0f, 8.0f) : 0.0f;
        }
        Unit unit = Unit.INSTANCE;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeSetEqualizer(j, z, fArr2);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final void setOutputVolume(float f) {
        Unit unit = Unit.INSTANCE;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeSetOutputVolume(j, w95.m10940e(f, 0.0f, 1.0f));
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final void setPlaying(boolean z) {
        Unit unit = Unit.INSTANCE;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeSetPlaying(j, z);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final void setStudioMasterClarity(boolean z) {
        if (this.systemFlattened) {
            return;
        }
        Unit unit = Unit.INSTANCE;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeSetStudioMasterClarity(j, z);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final void setSystemFlattened(boolean z) {
        this.systemFlattened = z;
    }

    public final boolean start(int i) {
        boolean zNativeStart;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            zNativeStart = false;
            if (j != 0) {
                if (i < 0) {
                    i = 0;
                }
                try {
                    zNativeStart = nativeStart(j, i);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
        return zNativeStart;
    }

    public final void stop() {
        Unit unit = Unit.INSTANCE;
        synchronized (this.handleLock) {
            long j = this.nativeHandle;
            if (j != 0) {
                try {
                    nativeStop(j);
                } catch (LinkageError e) {
                    this.nativeHandle = 0L;
                    Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                }
            }
        }
    }

    public final int writePcm(ByteBuffer byteBuffer, int i, NativePcmEncoding nativePcmEncoding, int i2, int i3) {
        byteBuffer.getClass();
        nativePcmEncoding.getClass();
        int iNativeWritePcm = 0;
        if (!byteBuffer.isDirect()) {
            C0522cg.m1952l("NativeAudioEngine requires a direct ByteBuffer");
            return 0;
        }
        if (i3 != 1 && i3 != 2) {
            C0522cg.m1952l("Only mono or stereo PCM is supported");
            return 0;
        }
        if (i2 <= 0) {
            C0522cg.m1952l("inputSampleRate must be positive");
            return 0;
        }
        if (i < 0) {
            C0522cg.m1952l("frameCount must not be negative");
            return 0;
        }
        if (((long) i) * ((long) i3) * ((long) nativePcmEncoding.getBytesPerSample$android_lossless_release()) > byteBuffer.remaining()) {
            C0522cg.m1952l("PCM buffer is too small");
            return 0;
        }
        if (i == 0) {
            return 0;
        }
        synchronized (this.handleLock) {
            try {
                long j = this.nativeHandle;
                if (j != 0) {
                    try {
                        iNativeWritePcm = nativeWritePcm(j, byteBuffer, byteBuffer.position(), i, nativePcmEncoding.getNativeValue$android_lossless_release(), i2, i3);
                    } catch (LinkageError e) {
                        this.nativeHandle = 0L;
                        Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iNativeWritePcm > 0) {
            byteBuffer.position((nativePcmEncoding.getBytesPerSample$android_lossless_release() * iNativeWritePcm * i3) + byteBuffer.position());
        }
        return iNativeWritePcm;
    }

    public final int writeProcessedPcm(ByteBuffer byteBuffer, int i, int i2, int i3) {
        byteBuffer.getClass();
        int iNativeWriteProcessedPcm = 0;
        if (!byteBuffer.isDirect()) {
            C0522cg.m1952l("Processed PCM must use a direct ByteBuffer");
            return 0;
        }
        if (1 > i3 || i3 >= 3) {
            C0522cg.m1952l("Failed requirement.");
            return 0;
        }
        if (i2 <= 0) {
            C0522cg.m1952l("Failed requirement.");
            return 0;
        }
        if (i < 0) {
            C0522cg.m1952l("Failed requirement.");
            return 0;
        }
        if (((long) i) * ((long) i3) * 4 > byteBuffer.remaining()) {
            C0522cg.m1952l("Processed PCM buffer is too small");
            return 0;
        }
        if (i == 0) {
            return 0;
        }
        synchronized (this.handleLock) {
            try {
                long j = this.nativeHandle;
                if (j != 0) {
                    try {
                        iNativeWriteProcessedPcm = nativeWriteProcessedPcm(j, byteBuffer, byteBuffer.position(), i, i2, i3);
                    } catch (LinkageError e) {
                        this.nativeHandle = 0L;
                        Log.e(TAG, "Native audio call failed; falling back to Android audio", e);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iNativeWriteProcessedPcm > 0) {
            byteBuffer.position((iNativeWriteProcessedPcm * i3 * 4) + byteBuffer.position());
        }
        return iNativeWriteProcessedPcm;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final NativeAudioEngine getInstance() {
            NativeAudioEngine nativeAudioEngine;
            NativeAudioEngine nativeAudioEngine2 = NativeAudioEngine.instance;
            if (nativeAudioEngine2 != null) {
                return nativeAudioEngine2;
            }
            synchronized (this) {
                nativeAudioEngine = NativeAudioEngine.instance;
                if (nativeAudioEngine == null) {
                    nativeAudioEngine = new NativeAudioEngine();
                    NativeAudioEngine.instance = nativeAudioEngine;
                }
            }
            return nativeAudioEngine;
        }

        public final boolean getLibraryLoaded() {
            return NativeAudioEngine.libraryLoaded;
        }

        private Companion() {
        }
    }
}
