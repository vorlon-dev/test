package com.zen.music.zenmusic.dsp.core.models;

import java.util.List;
import java.util.Map;
import p000.C0020ae;
import p000.bg1;
import p000.dn2;
import p000.dx3;
import p000.e74;
import p000.ex3;
import p000.i62;
import p000.n32;
import p000.nr0;
import p000.nz1;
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
public final class ParametricEQ {
    private static final w52[] $childSerializers;
    public static final Companion Companion = new Companion(null);
    public static final int MAX_BANDS = 20;
    private final List<ParametricEQBand> bands;
    private final Map<String, String> metadata;
    private final double preamp;

    static {
        dn2 dn2Var = new dn2(20);
        i62 i62Var = i62.f6985a;
        $childSerializers = new w52[]{null, tx3.m10190r(i62Var, dn2Var), tx3.m10190r(i62Var, new dn2(21))};
    }

    public /* synthetic */ ParametricEQ(int i, double d, List list, Map map, ex3 ex3Var) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, ParametricEQ$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.preamp = d;
        this.bands = list;
        if ((i & 4) == 0) {
            this.metadata = nr0.f11321a;
        } else {
            this.metadata = map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ r42 _childSerializers$_anonymous_() {
        return new C0020ae(ParametricEQBand$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ r42 _childSerializers$_anonymous_$0() {
        e74 e74Var = e74.f4140a;
        return new bg1(e74Var, e74Var, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParametricEQ copy$default(ParametricEQ parametricEQ, double d, List list, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            d = parametricEQ.preamp;
        }
        if ((i & 2) != 0) {
            list = parametricEQ.bands;
        }
        if ((i & 4) != 0) {
            map = parametricEQ.metadata;
        }
        return parametricEQ.copy(d, list, map);
    }

    public static final /* synthetic */ void write$Self$android_dsp_core(ParametricEQ parametricEQ, q50 q50Var, ww3 ww3Var) {
        w52[] w52VarArr = $childSerializers;
        y64 y64Var = (y64) q50Var;
        y64Var.m11496t(ww3Var, 0, parametricEQ.preamp);
        y64Var.m11501y(ww3Var, 1, (r42) w52VarArr[1].getValue(), parametricEQ.bands);
        if (!y64Var.mo9037d(ww3Var) && nz1.m7903b(parametricEQ.metadata, nr0.f11321a)) {
            return;
        }
        y64Var.m11501y(ww3Var, 2, (r42) w52VarArr[2].getValue(), parametricEQ.metadata);
    }

    public final double component1() {
        return this.preamp;
    }

    public final List<ParametricEQBand> component2() {
        return this.bands;
    }

    public final Map<String, String> component3() {
        return this.metadata;
    }

    public final ParametricEQ copy(double d, List<ParametricEQBand> list, Map<String, String> map) {
        list.getClass();
        map.getClass();
        return new ParametricEQ(d, list, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParametricEQ)) {
            return false;
        }
        ParametricEQ parametricEQ = (ParametricEQ) obj;
        return Double.compare(this.preamp, parametricEQ.preamp) == 0 && nz1.m7903b(this.bands, parametricEQ.bands) && nz1.m7903b(this.metadata, parametricEQ.metadata);
    }

    public final List<ParametricEQBand> getBands() {
        return this.bands;
    }

    public final Map<String, String> getMetadata() {
        return this.metadata;
    }

    public final double getPreamp() {
        return this.preamp;
    }

    public int hashCode() {
        return this.metadata.hashCode() + n32.m7627c(this.bands, Double.hashCode(this.preamp) * 31, 31);
    }

    public String toString() {
        return "ParametricEQ(preamp=" + this.preamp + ", bands=" + this.bands + ", metadata=" + this.metadata + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final r42 serializer() {
            return ParametricEQ$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public ParametricEQ(double d, List<ParametricEQBand> list, Map<String, String> map) {
        list.getClass();
        map.getClass();
        this.preamp = d;
        this.bands = list;
        this.metadata = map;
    }

    public /* synthetic */ ParametricEQ(double d, List list, Map map, int i, si0 si0Var) {
        this(d, list, (i & 4) != 0 ? nr0.f11321a : map);
    }
}
