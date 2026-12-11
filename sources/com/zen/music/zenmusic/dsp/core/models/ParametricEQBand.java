package com.zen.music.zenmusic.dsp.core.models;

import p000.dn2;
import p000.dx3;
import p000.ex3;
import p000.i62;
import p000.q50;
import p000.r42;
import p000.si0;
import p000.tx3;
import p000.u30;
import p000.w52;
import p000.ww3;
import p000.y64;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class ParametricEQBand {
    private final boolean enabled;
    private final FilterType filterType;
    private final double frequency;
    private final double gain;

    /* JADX INFO: renamed from: q */
    private final double f3182q;
    public static final Companion Companion = new Companion(null);
    private static final w52[] $childSerializers = {null, null, null, tx3.m10190r(i62.f6985a, new dn2(22)), null};

    public /* synthetic */ ParametricEQBand(int i, double d, double d2, double d3, FilterType filterType, boolean z, ex3 ex3Var) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, ParametricEQBand$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.frequency = d;
        this.gain = d2;
        if ((i & 4) == 0) {
            this.f3182q = 1.41d;
        } else {
            this.f3182q = d3;
        }
        if ((i & 8) == 0) {
            this.filterType = FilterType.PK;
        } else {
            this.filterType = filterType;
        }
        if ((i & 16) == 0) {
            this.enabled = true;
        } else {
            this.enabled = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ r42 _childSerializers$_anonymous_() {
        return FilterType.Companion.serializer();
    }

    public static /* synthetic */ ParametricEQBand copy$default(ParametricEQBand parametricEQBand, double d, double d2, double d3, FilterType filterType, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            d = parametricEQBand.frequency;
        }
        double d4 = d;
        if ((i & 2) != 0) {
            d2 = parametricEQBand.gain;
        }
        double d5 = d2;
        if ((i & 4) != 0) {
            d3 = parametricEQBand.f3182q;
        }
        return parametricEQBand.copy(d4, d5, d3, (i & 8) != 0 ? parametricEQBand.filterType : filterType, (i & 16) != 0 ? parametricEQBand.enabled : z);
    }

    public static final /* synthetic */ void write$Self$android_dsp_core(ParametricEQBand parametricEQBand, q50 q50Var, ww3 ww3Var) {
        w52[] w52VarArr = $childSerializers;
        y64 y64Var = (y64) q50Var;
        y64Var.m11496t(ww3Var, 0, parametricEQBand.frequency);
        y64Var.m11496t(ww3Var, 1, parametricEQBand.gain);
        if (y64Var.mo9037d(ww3Var) || Double.compare(parametricEQBand.f3182q, 1.41d) != 0) {
            y64Var.m11496t(ww3Var, 2, parametricEQBand.f3182q);
        }
        if (y64Var.mo9037d(ww3Var) || parametricEQBand.filterType != FilterType.PK) {
            y64Var.m11501y(ww3Var, 3, (r42) w52VarArr[3].getValue(), parametricEQBand.filterType);
        }
        if (!y64Var.mo9037d(ww3Var) && parametricEQBand.enabled) {
            return;
        }
        y64Var.m11495s(ww3Var, 4, parametricEQBand.enabled);
    }

    public final double component1() {
        return this.frequency;
    }

    public final double component2() {
        return this.gain;
    }

    public final double component3() {
        return this.f3182q;
    }

    public final FilterType component4() {
        return this.filterType;
    }

    public final boolean component5() {
        return this.enabled;
    }

    public final ParametricEQBand copy(double d, double d2, double d3, FilterType filterType, boolean z) {
        filterType.getClass();
        return new ParametricEQBand(d, d2, d3, filterType, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParametricEQBand)) {
            return false;
        }
        ParametricEQBand parametricEQBand = (ParametricEQBand) obj;
        return Double.compare(this.frequency, parametricEQBand.frequency) == 0 && Double.compare(this.gain, parametricEQBand.gain) == 0 && Double.compare(this.f3182q, parametricEQBand.f3182q) == 0 && this.filterType == parametricEQBand.filterType && this.enabled == parametricEQBand.enabled;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final FilterType getFilterType() {
        return this.filterType;
    }

    public final double getFrequency() {
        return this.frequency;
    }

    public final double getGain() {
        return this.gain;
    }

    public final double getQ() {
        return this.f3182q;
    }

    public int hashCode() {
        return Boolean.hashCode(this.enabled) + ((this.filterType.hashCode() + ((Double.hashCode(this.f3182q) + ((Double.hashCode(this.gain) + (Double.hashCode(this.frequency) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "ParametricEQBand(frequency=" + this.frequency + ", gain=" + this.gain + ", q=" + this.f3182q + ", filterType=" + this.filterType + ", enabled=" + this.enabled + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final r42 serializer() {
            return ParametricEQBand$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public ParametricEQBand(double d, double d2, double d3, FilterType filterType, boolean z) {
        filterType.getClass();
        this.frequency = d;
        this.gain = d2;
        this.f3182q = d3;
        this.filterType = filterType;
        this.enabled = z;
    }

    public /* synthetic */ ParametricEQBand(double d, double d2, double d3, FilterType filterType, boolean z, int i, si0 si0Var) {
        this(d, d2, (i & 4) != 0 ? 1.41d : d3, (i & 8) != 0 ? FilterType.PK : filterType, (i & 16) != 0 ? true : z);
    }
}
