package com.zen.music.zenmusic.dsp.audio;

import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p000.n32;
import p000.si0;
import p000.w95;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class AutomixDuckAudioProcessor implements AudioProcessor {
    public static final Companion Companion = new Companion(null);
    private static final ByteBuffer EMPTY_BUFFER;
    private static final double MIX_EASE_MS = 15.0d;

    /* JADX INFO: renamed from: a1 */
    private double f3169a1;

    /* JADX INFO: renamed from: a2 */
    private double f3170a2;

    /* JADX INFO: renamed from: b0 */
    private double f3171b0;

    /* JADX INFO: renamed from: b1 */
    private double f3172b1;

    /* JADX INFO: renamed from: b2 */
    private double f3173b2;
    private int channelCount;
    private float currentMix;
    private int encoding;
    private ByteBuffer inputBuffer;
    private boolean inputEnded;
    private boolean isActive;
    private final double maxDuckDb;
    private ByteBuffer outputBuffer;
    private int sampleRate;
    private final double shelfFrequencyHz;
    private volatile float targetMix;
    private double x1L;
    private double x1R;
    private double x2L;
    private double x2R;
    private double y1L;
    private double y1R;
    private double y2L;
    private double y2R;

    static {
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
        byteBufferOrder.getClass();
        EMPTY_BUFFER = byteBufferOrder;
    }

    public /* synthetic */ AutomixDuckAudioProcessor(double d, double d2, int i, si0 si0Var) {
        this((i & 1) != 0 ? 150.0d : d, (i & 2) != 0 ? -10.0d : d2);
    }

    private final void computeShelfCoefficients() {
        double dSqrt = Math.sqrt(Math.pow(10.0d, this.maxDuckDb / 20.0d));
        double d = (this.shelfFrequencyHz * 6.283185307179586d) / ((double) this.sampleRate);
        double dSin = Math.sin(d);
        double dCos = Math.cos(d);
        double d2 = dSqrt + 1.0d;
        double d3 = dSqrt - 1.0d;
        double dSqrt2 = Math.sqrt(dSqrt) * 2.0d * Math.sqrt(2.0d) * (dSin / 2.0d);
        double d4 = d3 * dCos;
        double d5 = d2 - d4;
        double d6 = (d5 + dSqrt2) * dSqrt;
        double d7 = dCos * d2;
        double d8 = (d3 - d7) * 2.0d * dSqrt;
        double d9 = (d5 - dSqrt2) * dSqrt;
        double d10 = d2 + d4;
        double d11 = d10 + dSqrt2;
        this.f3171b0 = d6 / d11;
        this.f3172b1 = d8 / d11;
        this.f3173b2 = d9 / d11;
        this.f3169a1 = ((d3 + d7) * (-2.0d)) / d11;
        this.f3170a2 = (d10 - dSqrt2) / d11;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public AudioProcessor.AudioFormat configure(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        audioFormat.getClass();
        this.sampleRate = audioFormat.sampleRate;
        int i = audioFormat.channelCount;
        this.channelCount = i;
        int i2 = audioFormat.encoding;
        this.encoding = i2;
        if (i2 != 2 || i > 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        computeShelfCoefficients();
        this.isActive = true;
        return audioFormat;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void flush() {
        this.outputBuffer = EMPTY_BUFFER;
        this.inputEnded = false;
        this.x1L = 0.0d;
        this.x2L = 0.0d;
        this.y1L = 0.0d;
        this.y2L = 0.0d;
        this.x1R = 0.0d;
        this.x2R = 0.0d;
        this.y1R = 0.0d;
        this.y2R = 0.0d;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.outputBuffer;
        this.outputBuffer = EMPTY_BUFFER;
        return byteBuffer;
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
        float fM10940e = w95.m10940e((float) (1000.0d / (((double) this.sampleRate) * MIX_EASE_MS)), 0.0f, 1.0f);
        int i = iRemaining / 2;
        int i2 = this.channelCount;
        int i3 = 0;
        double d = 32768.0d;
        if (i2 == 1) {
            while (i3 < i) {
                this.currentMix = n32.m7625a(this.targetMix, this.currentMix, fM10940e, this.currentMix);
                double d2 = ((double) byteBuffer.getShort()) / 32768.0d;
                double d3 = this.f3171b0 * d2;
                double d4 = this.f3172b1;
                double d5 = this.x1L;
                double d6 = (this.f3173b2 * this.x2L) + (d4 * d5) + d3;
                double d7 = this.f3169a1;
                double d8 = this.y1L;
                double d9 = (d6 - (d7 * d8)) - (this.f3170a2 * this.y2L);
                this.x2L = d5;
                this.x1L = d2;
                this.y2L = d8;
                this.y1L = d9;
                this.outputBuffer.putShort((short) w95.m10938d((((d9 - d2) * ((double) this.currentMix)) + d2) * 32768.0d, -32768.0d, 32767.0d));
                i3++;
                fM10940e = fM10940e;
                i = i;
            }
        } else if (i2 != 2) {
            while (i3 < i) {
                this.outputBuffer.putShort(byteBuffer.getShort());
                i3++;
            }
        } else {
            int i4 = i / 2;
            while (i3 < i4) {
                this.currentMix = n32.m7625a(this.targetMix, this.currentMix, fM10940e, this.currentMix);
                double d10 = ((double) byteBuffer.getShort()) / d;
                double d11 = ((double) byteBuffer.getShort()) / d;
                double d12 = this.f3171b0;
                double d13 = d;
                double d14 = this.f3172b1;
                int i5 = i3;
                double d15 = this.x1L;
                double d16 = this.f3173b2;
                double d17 = (this.x2L * d16) + (d14 * d15) + (d12 * d10);
                double d18 = this.f3169a1;
                double d19 = this.y1L;
                double d20 = this.f3170a2;
                double d21 = (d17 - (d18 * d19)) - (this.y2L * d20);
                this.x2L = d15;
                this.x1L = d10;
                this.y2L = d19;
                this.y1L = d21;
                double d22 = this.x1R;
                double d23 = (d16 * this.x2R) + (d14 * d22) + (d12 * d11);
                double d24 = this.y1R;
                double d25 = (d23 - (d18 * d24)) - (this.y2R * d20);
                this.x2R = d22;
                this.x1R = d11;
                this.y2R = d24;
                this.y1R = d25;
                double d26 = d21 - d10;
                float f = this.currentMix;
                this.outputBuffer.putShort((short) w95.m10938d(((d26 * ((double) f)) + d10) * d13, -32768.0d, 32767.0d));
                this.outputBuffer.putShort((short) w95.m10938d((((d25 - d11) * ((double) f)) + d11) * d13, -32768.0d, 32767.0d));
                i3 = i5 + 1;
                d = d13;
            }
        }
        this.outputBuffer.flip();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void reset() {
        flush();
        this.inputBuffer = EMPTY_BUFFER;
        this.sampleRate = 0;
        this.channelCount = 0;
        this.encoding = 0;
        this.isActive = false;
        this.currentMix = 0.0f;
        this.targetMix = 0.0f;
    }

    public final void resetGain() {
        this.targetMix = 0.0f;
    }

    public final void setMix(float f) {
        this.targetMix = w95.m10940e(f, 0.0f, 1.0f);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        private Companion() {
        }
    }

    public AutomixDuckAudioProcessor(double d, double d2) {
        this.shelfFrequencyHz = d;
        this.maxDuckDb = d2;
        ByteBuffer byteBuffer = EMPTY_BUFFER;
        this.inputBuffer = byteBuffer;
        this.outputBuffer = byteBuffer;
        this.f3171b0 = 1.0d;
    }

    public AutomixDuckAudioProcessor() {
        this(0.0d, 0.0d, 3, null);
    }
}
