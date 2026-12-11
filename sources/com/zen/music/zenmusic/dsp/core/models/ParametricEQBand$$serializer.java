package com.zen.music.zenmusic.dsp.core.models;

import p000.C0489bq;
import p000.C0522cg;
import p000.ex3;
import p000.im4;
import p000.jo0;
import p000.lb1;
import p000.nh0;
import p000.p50;
import p000.q50;
import p000.r42;
import p000.tr0;
import p000.w52;
import p000.ww3;
import p000.yd3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ParametricEQBand$$serializer implements lb1 {
    public static final ParametricEQBand$$serializer INSTANCE;
    private static final ww3 descriptor;

    static {
        ParametricEQBand$$serializer parametricEQBand$$serializer = new ParametricEQBand$$serializer();
        INSTANCE = parametricEQBand$$serializer;
        yd3 yd3Var = new yd3("com.zen.music.zenmusic.dsp.core.models.ParametricEQBand", parametricEQBand$$serializer, 5);
        yd3Var.m11591j("frequency", false);
        yd3Var.m11591j("gain", false);
        yd3Var.m11591j("q", true);
        yd3Var.m11591j("filterType", true);
        yd3Var.m11591j("enabled", true);
        descriptor = yd3Var;
    }

    private ParametricEQBand$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        w52[] w52VarArr = ParametricEQBand.$childSerializers;
        jo0 jo0Var = jo0.f8586a;
        return new r42[]{jo0Var, jo0Var, jo0Var, w52VarArr[3].getValue(), C0489bq.f1675a};
    }

    @Override // p000.r42
    public final ParametricEQBand deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = ParametricEQBand.$childSerializers;
        int i = 0;
        boolean zMo3011B = false;
        double dMo3013D = 0.0d;
        double dMo3013D2 = 0.0d;
        double dMo3013D3 = 0.0d;
        FilterType filterType = null;
        boolean z = true;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                dMo3013D = p50VarMo3016c.mo3013D(ww3Var, 0);
                i |= 1;
            } else if (iMo6241v == 1) {
                dMo3013D2 = p50VarMo3016c.mo3013D(ww3Var, 1);
                i |= 2;
            } else if (iMo6241v == 2) {
                dMo3013D3 = p50VarMo3016c.mo3013D(ww3Var, 2);
                i |= 4;
            } else if (iMo6241v == 3) {
                filterType = (FilterType) p50VarMo3016c.mo3035x(ww3Var, 3, (r42) w52VarArr[3].getValue(), filterType);
                i |= 8;
            } else {
                if (iMo6241v != 4) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                zMo3011B = p50VarMo3016c.mo3011B(ww3Var, 4);
                i |= 16;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new ParametricEQBand(i, dMo3013D, dMo3013D2, dMo3013D3, filterType, zMo3011B, (ex3) null);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, ParametricEQBand parametricEQBand) {
        tr0Var.getClass();
        parametricEQBand.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        ParametricEQBand.write$Self$android_dsp_core(parametricEQBand, q50VarMo10107c, ww3Var);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
