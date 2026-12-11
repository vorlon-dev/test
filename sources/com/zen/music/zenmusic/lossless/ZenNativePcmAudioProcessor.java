package com.zen.music.zenmusic.lossless;

import android.util.Log;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.BaseAudioProcessor;
import com.google.firebase.firestore.FirebaseFirestoreSettings;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Result;
import kotlin.Unit;
import p000.ba0;
import p000.nz1;
import p000.si0;
import p000.w95;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ZenNativePcmAudioProcessor extends BaseAudioProcessor {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int RESAMPLER_FLUSH_CAPACITY_FRAMES = 65536;
    private ByteBuffer copyBuffer;
    private final NativeAudioEngine engine;
    private ByteBuffer engineOutputBuffer;
    private NativePcmEncoding nativeEncoding;

    public ZenNativePcmAudioProcessor(NativeAudioEngine nativeAudioEngine) {
        nativeAudioEngine.getClass();
        this.engine = nativeAudioEngine;
        ByteBuffer byteBuffer = AudioProcessor.EMPTY_BUFFER;
        byteBuffer.getClass();
        this.copyBuffer = byteBuffer;
        byteBuffer.getClass();
        this.engineOutputBuffer = byteBuffer;
    }

    private final short floatToPcm16Sample(float f) {
        if (Math.abs(f) > Float.MAX_VALUE) {
            return (short) 0;
        }
        float f2 = f * 32768.0f;
        return (short) w95.m10940e(f2 >= 0.0f ? f2 + 0.5f : f2 - 0.5f, -32768.0f, 32767.0f);
    }

    public final boolean isEngineActive() {
        return this.engine.isAvailable() && this.nativeEncoding != null;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public AudioProcessor.AudioFormat onConfigure(AudioProcessor.AudioFormat audioFormat) {
        int i;
        int i2;
        Object objM1370i;
        audioFormat.getClass();
        this.nativeEncoding = null;
        ByteBuffer byteBuffer = AudioProcessor.EMPTY_BUFFER;
        byteBuffer.getClass();
        this.copyBuffer = byteBuffer;
        byteBuffer.getClass();
        this.engineOutputBuffer = byteBuffer;
        if (this.engine.isAvailable() && audioFormat.encoding == 2 && 1 <= (i = audioFormat.channelCount) && i < 3 && (i2 = audioFormat.sampleRate) > 0) {
            try {
                objM1370i = Result.m12273constructorimpl(Boolean.valueOf(this.engine.configureMediaProcessor(i2, i2, i)));
            } catch (Throwable th) {
                objM1370i = ba0.m1370i(th);
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m12279isFailureimpl(objM1370i)) {
                objM1370i = bool;
            }
            if (((Boolean) objM1370i).booleanValue()) {
                this.nativeEncoding = NativePcmEncoding.PCM_I16;
                Log.i("ZenLossless", "engine media path configured: " + audioFormat.sampleRate + "Hz/" + audioFormat.channelCount + "ch PCM16");
                return new AudioProcessor.AudioFormat(audioFormat.sampleRate, audioFormat.channelCount, 2);
            }
        }
        return audioFormat;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public void onFlush() {
        try {
            this.engine.resetMediaProcessor();
            Result.m12273constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.m12273constructorimpl(new Result.Failure(th));
        }
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public void onQueueEndOfStream() {
        Object objM1370i;
        if (nz1.m7903b(this.outputAudioFormat, AudioProcessor.AudioFormat.NOT_SET) || this.nativeEncoding == null) {
            return;
        }
        int i = this.outputAudioFormat.channelCount;
        int i2 = FirebaseFirestoreSettings.DEFAULT_GRPC_FLOW_CONTROL_WINDOW * i;
        if (this.engineOutputBuffer.capacity() < i2) {
            ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i2).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.getClass();
            this.engineOutputBuffer = byteBufferOrder;
        }
        this.engineOutputBuffer.clear();
        try {
            objM1370i = Result.m12273constructorimpl(Integer.valueOf(this.engine.flushMediaProcessor(this.engineOutputBuffer, i)));
        } catch (Throwable th) {
            objM1370i = ba0.m1370i(th);
        }
        if (Result.m12279isFailureimpl(objM1370i)) {
            objM1370i = 0;
        }
        int iIntValue = ((Number) objM1370i).intValue();
        if (iIntValue <= 0) {
            return;
        }
        int i3 = iIntValue * i;
        ByteBuffer byteBufferReplaceOutputBuffer = replaceOutputBuffer(i3 * 2);
        byteBufferReplaceOutputBuffer.getClass();
        for (int i4 = 0; i4 < i3; i4++) {
            byteBufferReplaceOutputBuffer.putShort(floatToPcm16Sample(this.engineOutputBuffer.getFloat(i4 * 4)));
        }
        byteBufferReplaceOutputBuffer.flip();
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public void onReset() {
        this.nativeEncoding = null;
        ByteBuffer byteBuffer = AudioProcessor.EMPTY_BUFFER;
        byteBuffer.getClass();
        this.copyBuffer = byteBuffer;
        byteBuffer.getClass();
        this.engineOutputBuffer = byteBuffer;
        try {
            this.engine.resetMediaProcessor();
            Result.m12273constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.m12273constructorimpl(new Result.Failure(th));
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        int i;
        Object objM1370i;
        byteBuffer.getClass();
        if (this.nativeEncoding == null) {
            int iRemaining = byteBuffer.remaining();
            if (iRemaining == 0) {
                return;
            }
            ByteBuffer byteBufferReplaceOutputBuffer = replaceOutputBuffer(iRemaining);
            byteBufferReplaceOutputBuffer.getClass();
            byteBufferReplaceOutputBuffer.put(byteBuffer);
            byteBufferReplaceOutputBuffer.flip();
            return;
        }
        int i2 = this.inputAudioFormat.bytesPerFrame;
        if (i2 <= 0) {
            byteBuffer.position(byteBuffer.limit());
            return;
        }
        int iRemaining2 = byteBuffer.remaining() / i2;
        if (iRemaining2 == 0) {
            byteBuffer.position(byteBuffer.limit());
            return;
        }
        int i3 = this.inputAudioFormat.channelCount;
        int iPosition = byteBuffer.position();
        int i4 = iRemaining2 * i2;
        int i5 = iPosition + i4;
        int i6 = iRemaining2 * i3 * 4;
        if (this.engineOutputBuffer.capacity() < i6) {
            ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i6).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.getClass();
            this.engineOutputBuffer = byteBufferOrder;
        }
        this.engineOutputBuffer.clear();
        if (byteBuffer.isDirect()) {
            byteBuffer2 = byteBuffer;
            i = iPosition;
        } else {
            if (this.copyBuffer.capacity() < i4) {
                ByteBuffer byteBufferOrder2 = ByteBuffer.allocateDirect(i4).order(ByteOrder.LITTLE_ENDIAN);
                byteBufferOrder2.getClass();
                this.copyBuffer = byteBufferOrder2;
            }
            this.copyBuffer.clear();
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.position(iPosition);
            byteBufferDuplicate.limit(i5);
            this.copyBuffer.put(byteBufferDuplicate);
            this.copyBuffer.flip();
            byteBuffer2 = this.copyBuffer;
            i = 0;
        }
        try {
            objM1370i = Result.m12273constructorimpl(Integer.valueOf(this.engine.processMediaPcm(byteBuffer2, i, this.engineOutputBuffer, 0, iRemaining2, NativePcmEncoding.PCM_I16, i3)));
        } catch (Throwable th) {
            objM1370i = ba0.m1370i(th);
        }
        if (Result.m12279isFailureimpl(objM1370i)) {
            objM1370i = -1;
        }
        int iIntValue = ((Number) objM1370i).intValue();
        byteBuffer.position(i5);
        if (iIntValue < 0) {
            ByteBuffer byteBufferReplaceOutputBuffer2 = replaceOutputBuffer(i4);
            byteBufferReplaceOutputBuffer2.getClass();
            ByteBuffer byteBufferDuplicate2 = byteBuffer.duplicate();
            byteBufferDuplicate2.position(iPosition);
            byteBufferDuplicate2.limit(i5);
            byteBufferReplaceOutputBuffer2.put(byteBufferDuplicate2);
            byteBufferReplaceOutputBuffer2.flip();
            return;
        }
        this.engineOutputBuffer.order(ByteOrder.LITTLE_ENDIAN);
        int i7 = iIntValue * i3;
        ByteBuffer byteBufferReplaceOutputBuffer3 = replaceOutputBuffer(i7 * 2);
        byteBufferReplaceOutputBuffer3.getClass();
        for (int i8 = 0; i8 < i7; i8++) {
            byteBufferReplaceOutputBuffer3.putShort(floatToPcm16Sample(this.engineOutputBuffer.getFloat(i8 * 4)));
        }
        byteBufferReplaceOutputBuffer3.flip();
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        private Companion() {
        }
    }
}
