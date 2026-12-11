package com.zen.music.zenmusic.lossless;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.BaseAudioProcessor;
import java.nio.ByteBuffer;
import java.util.Iterator;
import p000.AbstractC2606oe;
import p000.i10;
import p000.n32;
import p000.w95;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SpatialAudioProcessor extends BaseAudioProcessor {
    private float amount;
    private float depth;
    private int encoding;
    private float far;
    private float lpd;
    private float lpl;
    private float lpr;
    private float maxItd;
    private float omega;
    private float outL;
    private float outR;
    private float phase;
    private float plain;
    private float preDelay;

    /* JADX INFO: renamed from: pw */
    private int f3192pw;

    /* JADX INFO: renamed from: w */
    private int f3194w;
    private float wet;
    private float width;

    /* JADX INFO: renamed from: sr */
    private float f3193sr = 44100.0f;

    /* JADX INFO: renamed from: dl */
    private float[] f3190dl = new float[0];

    /* JADX INFO: renamed from: dr */
    private float[] f3191dr = new float[0];
    private Comb combL1 = new Comb(new float[1]);
    private Comb combL2 = new Comb(new float[1]);
    private Comb combR1 = new Comb(new float[1]);
    private Comb combR2 = new Comb(new float[1]);
    private AllPass apL = new AllPass(new float[1]);
    private AllPass apR = new AllPass(new float[1]);
    private float[] pre = new float[0];

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class AllPass {
        private final float[] buf;

        /* JADX INFO: renamed from: i */
        private int f3195i;

        public AllPass(float[] fArr) {
            fArr.getClass();
            this.buf = fArr;
        }

        public final float[] getBuf() {
            return this.buf;
        }

        public final int getI() {
            return this.f3195i;
        }

        public final float run(float f) {
            float[] fArr = this.buf;
            int i = this.f3195i;
            float f2 = fArr[i];
            fArr[i] = (0.5f * f2) + f;
            int i2 = i + 1;
            this.f3195i = i2;
            if (i2 == fArr.length) {
                this.f3195i = 0;
            }
            return f2 - f;
        }

        public final void setI(int i) {
            this.f3195i = i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Comb {
        private final float[] buf;

        /* JADX INFO: renamed from: i */
        private int f3196i;

        public Comb(float[] fArr) {
            fArr.getClass();
            this.buf = fArr;
        }

        public final float[] getBuf() {
            return this.buf;
        }

        public final int getI() {
            return this.f3196i;
        }

        public final float run(float f, float f2) {
            float[] fArr = this.buf;
            int i = this.f3196i;
            float f3 = fArr[i];
            fArr[i] = (f2 * f3) + f;
            int i2 = i + 1;
            this.f3196i = i2;
            if (i2 == fArr.length) {
                this.f3196i = 0;
            }
            return f3;
        }

        public final void setI(int i) {
            this.f3196i = i;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009f  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:39:0x0104  */
    /* JADX WARN: Code duplicated, block: B:42:0x0118  */
    /* JADX WARN: Code duplicated, block: B:43:0x011b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0182  */
    /* JADX WARN: Code duplicated, block: B:47:0x0184  */
    /* JADX WARN: Code duplicated, block: B:51:0x01ca  */
    private final void frame(float f, float f2, int i) {
        float fM10940e;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float fCos;
        int i2;
        int i3;
        float f11;
        float f12 = 1.0f;
        float f13 = i == 0 ? 0.0f : 1.0f;
        float f14 = this.amount;
        float f15 = this.f3193sr;
        this.amount = w95.m10940e(f13 - f14, (-1.0f) / (f15 * 0.3f), 1.0f / (f15 * 0.3f)) + f14;
        double d = 10.0d;
        if (i != 6) {
            if (i == 8) {
                d = 8.0d;
                fM10940e = 0.1f;
                f12 = 1.0f;
                f12 = 0.0f;
                f4 = 0.0f;
                f5 = 0.3f;
                f3 = 0.0f;
            } else if (i == 16) {
                d = 5.0d;
                fM10940e = 0.28f;
                f4 = 1.0f;
                f12 = 1.0f;
                f12 = 0.0f;
                f3 = 0.0f;
                f5 = 0.35f;
            } else if (i != 18) {
                if (i == 100) {
                    fM10940e = 0.45f;
                    f11 = 0.025f;
                    f5 = 1.0f;
                    f12 = 1.0f;
                    f4 = 0.0f;
                } else if (i != 200) {
                    f12 = 0.0f;
                    fM10940e = 0.0f;
                    f3 = 0.0f;
                } else {
                    fM10940e = w95.m10940e(SpatialAudioState.INSTANCE.getRoom(), 0.0f, 1.0f) * 0.4f;
                    f11 = 0.015f;
                    f5 = 1.0f;
                    f12 = 1.0f;
                    f12 = 0.0f;
                    f4 = 0.0f;
                }
                f3 = f11;
                d = 0.0d;
            } else {
                d = 3.5d;
                fM10940e = 0.38f;
                f4 = 1.0f;
                f12 = 1.0f;
                f12 = 0.0f;
                f3 = 0.0f;
                f5 = 0.5f;
            }
            if (i == 200) {
                f6 = f12;
            } else {
                f6 = 0.0f;
            }
            if (d > 0.0d) {
                f7 = (float) (6.283185307179586d / (d * ((double) this.f3193sr)));
            } else {
                f7 = 0.0f;
            }
            f8 = f12 / (this.f3193sr * 0.5f);
            if (i != 0) {
                float f16 = f8 * 4.0f;
                float f17 = this.omega;
                this.omega = n32.m7625a(f7, f17, f16, f17);
                float f18 = this.depth;
                this.depth = n32.m7625a(f4, f18, f16, f18);
                float f19 = this.wet;
                this.wet = n32.m7625a(fM10940e, f19, f16, f19);
                float f20 = this.width;
                this.width = n32.m7625a(f5, f20, f16, f20);
                float f21 = this.far;
                this.far = n32.m7625a(f12, f21, f16, f21);
                float f22 = this.plain;
                this.plain = n32.m7625a(f6, f22, f16, f22);
                float f23 = this.preDelay;
                this.preDelay = n32.m7625a(f3, f23, f16, f23);
            }
            f9 = this.phase + this.omega;
            this.phase = f9;
            if (f9 > 6.2831855f) {
                this.phase = f9 - 6.2831855f;
            }
            float fSin = (float) Math.sin(this.phase);
            f10 = this.far;
            float f24 = (f12 - f10) * fSin;
            if (f10 > 0.5f) {
                fCos = f12;
            } else {
                fCos = (float) Math.cos(this.phase);
            }
            float f25 = (f12 - fCos) * 0.5f;
            float f26 = (f + f2) * 0.5f;
            float f27 = (f - f2) * 0.5f;
            float f28 = (f12 - (this.far * 0.35f)) * (f12 - ((0.25f * f25) * this.depth)) * 1.35f;
            double d2 = (f24 + f12) * 0.7853982f;
            float fCos2 = ((float) Math.cos(d2)) * f26 * f28;
            float fSin2 = ((float) Math.sin(d2)) * f26 * f28;
            float[] fArr = this.f3190dl;
            int i4 = this.f3194w;
            fArr[i4] = fCos2;
            this.f3191dr[i4] = fSin2;
            float delayed = readDelayed(fArr, i4, Math.max(f24, 0.0f) * this.maxItd);
            float f29 = -f24;
            float delayed2 = readDelayed(this.f3191dr, this.f3194w, Math.max(f29, 0.0f) * this.maxItd);
            i2 = this.f3194w;
            if (i2 + 1 == this.f3190dl.length) {
                i3 = 0;
            } else {
                i3 = i2 + 1;
            }
            this.f3194w = i3;
            float f30 = f12 - ((f25 * 0.5f) * this.depth);
            float fMax = (f12 - (Math.max(f24, 0.0f) * 0.7f)) * f30;
            float fMax2 = (f12 - (Math.max(f29, 0.0f) * 0.7f)) * f30;
            float f31 = this.lpl;
            this.lpl = n32.m7625a(delayed, f31, fMax, f31);
            float f32 = this.lpr;
            this.lpr = n32.m7625a(delayed2, f32, fMax2, f32);
            float[] fArr2 = this.pre;
            int i5 = this.f3192pw;
            fArr2[i5] = f26;
            float delayed3 = readDelayed(fArr2, i5, this.preDelay * this.f3193sr);
            int i6 = this.f3192pw;
            this.f3192pw = i6 + 1 != this.pre.length ? i6 + 1 : 0;
            float f33 = (this.far * 0.06f) + 0.82f;
            float fRun = this.apL.run((this.combL1.run(delayed3, f33) + this.combL2.run(delayed3, f33)) * 0.5f);
            float fRun2 = this.apR.run((this.combR1.run(delayed3, f33) + this.combR2.run(delayed3, f33)) * 0.5f);
            float f34 = this.far;
            float f35 = this.lpd;
            float f36 = this.lpl;
            float f37 = this.lpr;
            float f38 = ((((f36 + f37) * 0.5f) - f35) * (f12 - (0.55f * f34))) + f35;
            this.lpd = f38;
            float fM7625a = n32.m7625a(f38, f36, f34, f36);
            float fM7625a2 = n32.m7625a(f38, f37, f34, f37);
            float f39 = this.width;
            float f40 = (f27 * f39) + fM7625a;
            float f41 = fM7625a2 - (f27 * f39);
            float f42 = this.plain;
            float f43 = this.wet;
            float f44 = fRun * f43;
            float fM7625a3 = ((f43 * fRun2) + n32.m7625a(f2, f41, f42, f41)) * 0.9f;
            float f45 = this.amount;
            this.outL = ((((f44 + (((f - f40) * f42) + f40)) * 0.9f) - f) * f45) + f;
            this.outR = n32.m7625a(fM7625a3, f2, f45, f2);
        }
        fM10940e = 0.14f;
        f12 = 0.0f;
        f3 = 0.0f;
        f4 = f3;
        f5 = 0.35f;
        if (i == 200) {
            f6 = f12;
        } else {
            f6 = 0.0f;
        }
        if (d > 0.0d) {
            f7 = (float) (6.283185307179586d / (d * ((double) this.f3193sr)));
        } else {
            f7 = 0.0f;
        }
        f8 = f12 / (this.f3193sr * 0.5f);
        if (i != 0) {
            float f110 = f8 * 4.0f;
            float f111 = this.omega;
            this.omega = n32.m7625a(f7, f111, f110, f111);
            float f112 = this.depth;
            this.depth = n32.m7625a(f4, f112, f110, f112);
            float f113 = this.wet;
            this.wet = n32.m7625a(fM10940e, f113, f110, f113);
            float f210 = this.width;
            this.width = n32.m7625a(f5, f210, f110, f210);
            float f211 = this.far;
            this.far = n32.m7625a(f12, f211, f110, f211);
            float f212 = this.plain;
            this.plain = n32.m7625a(f6, f212, f110, f212);
            float f213 = this.preDelay;
            this.preDelay = n32.m7625a(f3, f213, f110, f213);
        }
        f9 = this.phase + this.omega;
        this.phase = f9;
        if (f9 > 6.2831855f) {
            this.phase = f9 - 6.2831855f;
        }
        float fSin3 = (float) Math.sin(this.phase);
        f10 = this.far;
        float f214 = (f12 - f10) * fSin3;
        if (f10 > 0.5f) {
            fCos = f12;
        } else {
            fCos = (float) Math.cos(this.phase);
        }
        float f215 = (f12 - fCos) * 0.5f;
        float f216 = (f + f2) * 0.5f;
        float f217 = (f - f2) * 0.5f;
        float f218 = (f12 - (this.far * 0.35f)) * (f12 - ((0.25f * f215) * this.depth)) * 1.35f;
        double d3 = (f214 + f12) * 0.7853982f;
        float fCos3 = ((float) Math.cos(d3)) * f216 * f218;
        float fSin4 = ((float) Math.sin(d3)) * f216 * f218;
        float[] fArr3 = this.f3190dl;
        int i7 = this.f3194w;
        fArr3[i7] = fCos3;
        this.f3191dr[i7] = fSin4;
        float delayed4 = readDelayed(fArr3, i7, Math.max(f214, 0.0f) * this.maxItd);
        float f219 = -f214;
        float delayed5 = readDelayed(this.f3191dr, this.f3194w, Math.max(f219, 0.0f) * this.maxItd);
        i2 = this.f3194w;
        if (i2 + 1 == this.f3190dl.length) {
            i3 = 0;
        } else {
            i3 = i2 + 1;
        }
        this.f3194w = i3;
        float f310 = f12 - ((f215 * 0.5f) * this.depth);
        float fMax3 = (f12 - (Math.max(f214, 0.0f) * 0.7f)) * f310;
        float fMax4 = (f12 - (Math.max(f219, 0.0f) * 0.7f)) * f310;
        float f311 = this.lpl;
        this.lpl = n32.m7625a(delayed4, f311, fMax3, f311);
        float f312 = this.lpr;
        this.lpr = n32.m7625a(delayed5, f312, fMax4, f312);
        float[] fArr4 = this.pre;
        int i8 = this.f3192pw;
        fArr4[i8] = f216;
        float delayed6 = readDelayed(fArr4, i8, this.preDelay * this.f3193sr);
        int i9 = this.f3192pw;
        this.f3192pw = i9 + 1 != this.pre.length ? i9 + 1 : 0;
        float f313 = (this.far * 0.06f) + 0.82f;
        float fRun3 = this.apL.run((this.combL1.run(delayed6, f313) + this.combL2.run(delayed6, f313)) * 0.5f);
        float fRun4 = this.apR.run((this.combR1.run(delayed6, f313) + this.combR2.run(delayed6, f313)) * 0.5f);
        float f314 = this.far;
        float f315 = this.lpd;
        float f316 = this.lpl;
        float f317 = this.lpr;
        float f318 = ((((f316 + f317) * 0.5f) - f315) * (f12 - (0.55f * f314))) + f315;
        this.lpd = f318;
        float fM7625a4 = n32.m7625a(f318, f316, f314, f316);
        float fM7625a5 = n32.m7625a(f318, f317, f314, f317);
        float f319 = this.width;
        float f46 = (f217 * f319) + fM7625a4;
        float f47 = fM7625a5 - (f217 * f319);
        float f48 = this.plain;
        float f49 = this.wet;
        float f410 = fRun3 * f49;
        float fM7625a6 = ((f49 * fRun4) + n32.m7625a(f2, f47, f48, f47)) * 0.9f;
        float f411 = this.amount;
        this.outL = ((((f410 + (((f - f46) * f48) + f46)) * 0.9f) - f) * f411) + f;
        this.outR = n32.m7625a(fM7625a6, f2, f411, f2);
    }

    private final float readDelayed(float[] fArr, int i, float f) {
        int length = fArr.length;
        float fM10940e = w95.m10940e(f, 0.0f, length - 2);
        int i2 = (int) fM10940e;
        float f2 = fM10940e - i2;
        int i3 = i - i2;
        if (i3 < 0) {
            i3 += length;
        }
        int i4 = i3 - 1;
        if (i4 < 0) {
            i4 += length;
        }
        return (fArr[i4] * f2) + ((1.0f - f2) * fArr[i3]);
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public AudioProcessor.AudioFormat onConfigure(AudioProcessor.AudioFormat audioFormat) {
        int i;
        audioFormat.getClass();
        if (audioFormat.channelCount != 2 || ((i = audioFormat.encoding) != 2 && i != 4)) {
            AudioProcessor.AudioFormat audioFormat2 = AudioProcessor.AudioFormat.NOT_SET;
            audioFormat2.getClass();
            return audioFormat2;
        }
        this.encoding = i;
        float f = audioFormat.sampleRate;
        this.f3193sr = f;
        float f2 = f / 44100.0f;
        float f3 = f * 6.0E-4f;
        this.maxItd = f3;
        this.f3190dl = new float[((int) f3) + 4];
        this.f3191dr = new float[((int) f3) + 4];
        this.combL1 = new Comb(new float[(int) (1557.0f * f2)]);
        this.combL2 = new Comb(new float[(int) (1617.0f * f2)]);
        this.combR1 = new Comb(new float[(int) (1491.0f * f2)]);
        this.combR2 = new Comb(new float[(int) (1422.0f * f2)]);
        this.apL = new AllPass(new float[(int) (225.0f * f2)]);
        this.apR = new AllPass(new float[(int) (248.0f * f2)]);
        this.pre = new float[((int) (this.f3193sr * 0.04f)) + 4];
        this.f3192pw = 0;
        this.lpd = 0.0f;
        this.f3194w = 0;
        return audioFormat;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public void onFlush() {
        AbstractC2606oe.m8107w(this.f3190dl);
        AbstractC2606oe.m8107w(this.f3191dr);
        AbstractC2606oe.m8107w(this.pre);
        this.lpd = 0.0f;
        Iterator it = i10.m4763p0(this.combL1, this.combL2, this.combR1, this.combR2).iterator();
        while (it.hasNext()) {
            AbstractC2606oe.m8107w(((Comb) it.next()).getBuf());
        }
        AbstractC2606oe.m8107w(this.apL.getBuf());
        AbstractC2606oe.m8107w(this.apR.getBuf());
        this.lpl = 0.0f;
        this.lpr = 0.0f;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        if (iRemaining == 0) {
            return;
        }
        ByteBuffer byteBufferReplaceOutputBuffer = replaceOutputBuffer(iRemaining);
        byteBufferReplaceOutputBuffer.getClass();
        SpatialAudioState spatialAudioState = SpatialAudioState.INSTANCE;
        int mode = spatialAudioState.getMode();
        if (mode == 0) {
            mode = spatialAudioState.getRoom() > 0.001f ? 200 : 0;
        }
        if (mode == 0 && this.amount < 0.001f) {
            this.amount = 0.0f;
            byteBufferReplaceOutputBuffer.put(byteBuffer);
        } else if (this.encoding == 2) {
            while (byteBuffer.remaining() >= 4) {
                frame(byteBuffer.getShort() / 32768.0f, byteBuffer.getShort() / 32768.0f, mode);
                byteBufferReplaceOutputBuffer.putShort((short) w95.m10940e(this.outL * 32767.0f, -32768.0f, 32767.0f));
                byteBufferReplaceOutputBuffer.putShort((short) w95.m10940e(this.outR * 32767.0f, -32768.0f, 32767.0f));
            }
        } else {
            while (byteBuffer.remaining() >= 8) {
                frame(byteBuffer.getFloat(), byteBuffer.getFloat(), mode);
                byteBufferReplaceOutputBuffer.putFloat(w95.m10940e(this.outL, -1.0f, 1.0f));
                byteBufferReplaceOutputBuffer.putFloat(w95.m10940e(this.outR, -1.0f, 1.0f));
            }
        }
        byteBufferReplaceOutputBuffer.flip();
    }
}
