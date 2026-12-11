package com.zen.music.zenmusic.dsp.audio;

import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p000.si0;
import p000.w95;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class StereoWidenerAudioProcessor implements AudioProcessor {
    public static final Companion Companion = new Companion(null);
    private static final ByteBuffer EMPTY_BUFFER;
    private int channelCount;
    private int encoding;
    private boolean inputEnded;
    private boolean isActive;
    private volatile float width = 1.0f;
    private ByteBuffer outputBuffer = EMPTY_BUFFER;

    static {
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
        byteBufferOrder.getClass();
        EMPTY_BUFFER = byteBufferOrder;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public AudioProcessor.AudioFormat configure(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        audioFormat.getClass();
        int i = audioFormat.channelCount;
        this.channelCount = i;
        int i2 = audioFormat.encoding;
        this.encoding = i2;
        if (i2 != 2 || i > 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        this.isActive = true;
        return audioFormat;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void flush() {
        this.outputBuffer = EMPTY_BUFFER;
        this.inputEnded = false;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.outputBuffer;
        this.outputBuffer = EMPTY_BUFFER;
        return byteBuffer;
    }

    public final float getWidth() {
        return this.width;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean isActive() {
        return this.isActive;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean isEnded() {
        return this.inputEnded && this.outputBuffer.remaining() == 0;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueEndOfStream() {
        this.inputEnded = true;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        if (iRemaining == 0) {
            return;
        }
        if (this.outputBuffer.capacity() < iRemaining) {
            ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iRemaining).order(ByteOrder.nativeOrder());
            byteBufferOrder.getClass();
            this.outputBuffer = byteBufferOrder;
        } else {
            this.outputBuffer.clear();
        }
        float f = this.width;
        int i = iRemaining / 2;
        int i2 = 0;
        if (this.channelCount == 2) {
            int i3 = i / 2;
            while (i2 < i3) {
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                double d = ((double) (s + s2)) * 0.5d;
                double d2 = ((double) (s - s2)) * 0.5d * ((double) f);
                double d3 = d + d2;
                double d4 = d - d2;
                double dMax = Math.max(Math.abs(d3), Math.abs(d4));
                if (dMax > 32767.0d) {
                    double d5 = 32767.0d / dMax;
                    d3 *= d5;
                    d4 *= d5;
                }
                this.outputBuffer.putShort((short) d3);
                this.outputBuffer.putShort((short) d4);
                i2++;
            }
        } else {
            while (i2 < i) {
                this.outputBuffer.putShort(byteBuffer.getShort());
                i2++;
            }
        }
        this.outputBuffer.flip();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void reset() {
        flush();
        this.channelCount = 0;
        this.encoding = 0;
        this.isActive = false;
    }

    public final void setWidth(float f) {
        this.width = w95.m10940e(f, 1.0f, 2.0f);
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
