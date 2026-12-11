package com.zen.music.zenmusic.dsp.core;

import com.zen.music.zenmusic.dsp.core.models.FilterType;
import p000.c93;
import p000.si0;
import p000.w95;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class BiquadFilter {

    /* JADX INFO: renamed from: a0 */
    private double f3174a0;

    /* JADX INFO: renamed from: a1 */
    private double f3175a1;

    /* JADX INFO: renamed from: a2 */
    private double f3176a2;

    /* JADX INFO: renamed from: b0 */
    private double f3177b0;

    /* JADX INFO: renamed from: b1 */
    private double f3178b1;

    /* JADX INFO: renamed from: b2 */
    private double f3179b2;
    private final FilterType filterType;
    private final double frequency;
    private final double gain;

    /* JADX INFO: renamed from: q */
    private final double f3180q;
    private final int sampleRate;
    private double x1L;
    private double x1R;
    private double x2L;
    private double x2R;
    private double y1L;
    private double y1R;
    private double y2L;
    private double y2R;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FilterType.values().length];
            try {
                iArr[FilterType.PK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FilterType.LSC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FilterType.HSC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ BiquadFilter(int i, double d, double d2, double d3, FilterType filterType, int i2, si0 si0Var) {
        this(i, d, d2, (i2 & 8) != 0 ? 1.41d : d3, (i2 & 16) != 0 ? FilterType.PK : filterType);
    }

    private final void calculateCoefficients() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.filterType.ordinal()];
        if (i == 1) {
            calculatePeakingCoefficients();
            return;
        }
        if (i == 2) {
            calculateLowShelfCoefficients();
        } else if (i != 3) {
            calculatePeakingCoefficients();
        } else {
            calculateHighShelfCoefficients();
        }
    }

    private final void calculateHighShelfCoefficients() {
        int i = this.sampleRate;
        if (i < 22) {
            i = 44100;
        }
        double d = i;
        double dM10938d = w95.m10938d(this.frequency, 10.0d, (d / 2.0d) - 1.0d);
        double dSqrt = Math.sqrt(Math.pow(10.0d, this.gain / 20.0d));
        double d2 = (dM10938d * 6.283185307179586d) / d;
        double dSin = Math.sin(d2);
        double dCos = Math.cos(d2);
        double d3 = dSqrt + 1.0d;
        double d4 = dSqrt - 1.0d;
        double dSqrt2 = Math.sqrt(dSqrt) * 2.0d * Math.sqrt((((1.0d / dSqrt) + dSqrt) * 0.0d) + 2.0d) * (dSin / 2.0d);
        double d5 = d4 * dCos;
        double d6 = d3 + d5;
        double d7 = (d6 + dSqrt2) * dSqrt;
        this.f3177b0 = d7;
        double d8 = dCos * d3;
        double d9 = (d4 + d8) * (-2.0d) * dSqrt;
        this.f3178b1 = d9;
        double d10 = dSqrt * (d6 - dSqrt2);
        this.f3179b2 = d10;
        double d11 = d3 - d5;
        double d12 = d11 + dSqrt2;
        this.f3174a0 = d12;
        double d13 = (d4 - d8) * 2.0d;
        this.f3175a1 = d13;
        double d14 = d11 - dSqrt2;
        this.f3176a2 = d14;
        if (d12 == 0.0d) {
            return;
        }
        this.f3177b0 = d7 / d12;
        this.f3178b1 = d9 / d12;
        this.f3179b2 = d10 / d12;
        this.f3175a1 = d13 / d12;
        this.f3176a2 = d14 / d12;
        this.f3174a0 = 1.0d;
    }

    private final void calculateLowShelfCoefficients() {
        int i = this.sampleRate;
        if (i < 22) {
            i = 44100;
        }
        double d = i;
        double dM10938d = w95.m10938d(this.frequency, 10.0d, (d / 2.0d) - 1.0d);
        double dSqrt = Math.sqrt(Math.pow(10.0d, this.gain / 20.0d));
        double d2 = (dM10938d * 6.283185307179586d) / d;
        double dSin = Math.sin(d2);
        double dCos = Math.cos(d2);
        double d3 = dSqrt + 1.0d;
        double d4 = dSqrt - 1.0d;
        double dSqrt2 = Math.sqrt(dSqrt) * 2.0d * Math.sqrt((((1.0d / dSqrt) + dSqrt) * 0.0d) + 2.0d) * (dSin / 2.0d);
        double d5 = d4 * dCos;
        double d6 = d3 - d5;
        double d7 = (d6 + dSqrt2) * dSqrt;
        this.f3177b0 = d7;
        double d8 = dCos * d3;
        double d9 = (d4 - d8) * dSqrt * 2.0d;
        this.f3178b1 = d9;
        double d10 = dSqrt * (d6 - dSqrt2);
        this.f3179b2 = d10;
        double d11 = d3 + d5;
        double d12 = d11 + dSqrt2;
        this.f3174a0 = d12;
        double d13 = (d4 + d8) * (-2.0d);
        this.f3175a1 = d13;
        double d14 = d11 - dSqrt2;
        this.f3176a2 = d14;
        if (d12 == 0.0d) {
            return;
        }
        this.f3177b0 = d7 / d12;
        this.f3178b1 = d9 / d12;
        this.f3179b2 = d10 / d12;
        this.f3175a1 = d13 / d12;
        this.f3176a2 = d14 / d12;
        this.f3174a0 = 1.0d;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0035  */
    private final void calculatePeakingCoefficients() {
        double d;
        int i = this.sampleRate;
        if (i < 22) {
            i = 44100;
        }
        double d2 = i;
        double dM10938d = w95.m10938d(this.frequency, 10.0d, (d2 / 2.0d) - 1.0d);
        if (Math.abs(this.f3180q) <= Double.MAX_VALUE) {
            d = this.f3180q;
            if (d <= 0.0d) {
                d = 1.41d;
            }
        } else {
            d = 1.41d;
        }
        double dPow = Math.pow(10.0d, this.gain / 40.0d);
        double d3 = (dM10938d * 6.283185307179586d) / d2;
        double dSin = Math.sin(d3);
        double dCos = Math.cos(d3);
        double d4 = dSin / (d * 2.0d);
        double d5 = d4 * dPow;
        double d6 = d5 + 1.0d;
        this.f3177b0 = d6;
        double d7 = dCos * (-2.0d);
        this.f3178b1 = d7;
        double d8 = 1.0d - d5;
        this.f3179b2 = d8;
        double d9 = d4 / dPow;
        double d10 = d9 + 1.0d;
        this.f3174a0 = d10;
        this.f3175a1 = d7;
        double d11 = 1.0d - d9;
        this.f3176a2 = d11;
        if (d10 == 0.0d) {
            return;
        }
        this.f3177b0 = d6 / d10;
        this.f3178b1 = d7 / d10;
        this.f3179b2 = d8 / d10;
        this.f3175a1 = d7 / d10;
        this.f3176a2 = d11 / d10;
        this.f3174a0 = 1.0d;
    }

    public final double magnitudeAt(double d) {
        double dM10938d = (w95.m10938d(d, 1.0d, (((double) this.sampleRate) / 2.0d) - 1.0d) * 6.283185307179586d) / ((double) this.sampleRate);
        double dCos = Math.cos(dM10938d);
        double dSin = Math.sin(dM10938d);
        double d2 = dM10938d * 2.0d;
        double dCos2 = Math.cos(d2);
        double dSin2 = Math.sin(d2);
        double d3 = this.f3177b0;
        double d4 = this.f3178b1;
        double d5 = (d4 * dCos) + d3;
        double d6 = this.f3179b2;
        double d7 = (d6 * dCos2) + d5;
        double d8 = -((d6 * dSin2) + (d4 * dSin));
        double d9 = this.f3175a1;
        double d10 = this.f3176a2;
        double d11 = (dCos2 * d10) + (dCos * d9) + 1.0d;
        double d12 = -((d10 * dSin2) + (d9 * dSin));
        double dSqrt = Math.sqrt((d8 * d8) + (d7 * d7));
        double dSqrt2 = Math.sqrt((d12 * d12) + (d11 * d11));
        if (dSqrt2 == 0.0d) {
            return 1.0d;
        }
        return dSqrt / dSqrt2;
    }

    public final double processSample(double d) {
        double d2 = this.f3177b0 * d;
        double d3 = this.f3178b1;
        double d4 = this.x1L;
        double d5 = (this.f3179b2 * this.x2L) + (d3 * d4) + d2;
        double d6 = this.f3175a1;
        double d7 = this.y1L;
        double d8 = (d5 - (d6 * d7)) - (this.f3176a2 * this.y2L);
        this.x2L = d4;
        this.x1L = d;
        this.y2L = d7;
        this.y1L = d8;
        return d8;
    }

    public final c93 processStereo(double d, double d2) {
        double d3 = this.f3177b0;
        double d4 = this.f3178b1;
        double d5 = this.x1L;
        double d6 = this.f3179b2;
        double d7 = (this.x2L * d6) + (d4 * d5) + (d3 * d);
        double d8 = this.f3175a1;
        double d9 = this.y1L;
        double d10 = this.f3176a2;
        double d11 = (d7 - (d8 * d9)) - (this.y2L * d10);
        this.x2L = d5;
        this.x1L = d;
        this.y2L = d9;
        this.y1L = d11;
        double d12 = this.x1R;
        double d13 = (this.x2R * d6) + (d4 * d12) + (d3 * d2);
        double d14 = this.y1R;
        double d15 = (d13 - (d8 * d14)) - (this.y2R * d10);
        this.x2R = d12;
        this.x1R = d2;
        this.y2R = d14;
        this.y1R = d15;
        return new c93(Double.valueOf(d11), Double.valueOf(d15));
    }

    public final void reset() {
        this.x1L = 0.0d;
        this.x2L = 0.0d;
        this.y1L = 0.0d;
        this.y2L = 0.0d;
        this.x1R = 0.0d;
        this.x2R = 0.0d;
        this.y1R = 0.0d;
        this.y2R = 0.0d;
    }

    public BiquadFilter(int i, double d, double d2, double d3, FilterType filterType) {
        filterType.getClass();
        this.sampleRate = i;
        this.frequency = d;
        this.gain = d2;
        this.f3180q = d3;
        this.filterType = filterType;
        calculateCoefficients();
    }
}
