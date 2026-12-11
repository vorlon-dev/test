package com.zen.music.zenmusic.dsp.core.models;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.List;
import java.util.Map;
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
public final /* synthetic */ class ParametricEQ$$serializer implements lb1 {
    public static final ParametricEQ$$serializer INSTANCE;
    private static final ww3 descriptor;

    static {
        ParametricEQ$$serializer parametricEQ$$serializer = new ParametricEQ$$serializer();
        INSTANCE = parametricEQ$$serializer;
        yd3 yd3Var = new yd3("com.zen.music.zenmusic.dsp.core.models.ParametricEQ", parametricEQ$$serializer, 3);
        yd3Var.m11591j("preamp", false);
        yd3Var.m11591j("bands", false);
        yd3Var.m11591j(TtmlNode.TAG_METADATA, true);
        descriptor = yd3Var;
    }

    private ParametricEQ$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        w52[] w52VarArr = ParametricEQ.$childSerializers;
        return new r42[]{jo0.f8586a, w52VarArr[1].getValue(), w52VarArr[2].getValue()};
    }

    @Override // p000.r42
    public final ParametricEQ deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = ParametricEQ.$childSerializers;
        int i = 0;
        double dMo3013D = 0.0d;
        List list = null;
        Map map = null;
        boolean z = true;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                dMo3013D = p50VarMo3016c.mo3013D(ww3Var, 0);
                i |= 1;
            } else if (iMo6241v == 1) {
                list = (List) p50VarMo3016c.mo3035x(ww3Var, 1, (r42) w52VarArr[1].getValue(), list);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                map = (Map) p50VarMo3016c.mo3035x(ww3Var, 2, (r42) w52VarArr[2].getValue(), map);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new ParametricEQ(i, dMo3013D, list, map, (ex3) null);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, ParametricEQ parametricEQ) {
        tr0Var.getClass();
        parametricEQ.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        ParametricEQ.write$Self$android_dsp_core(parametricEQ, q50VarMo10107c, ww3Var);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
