package com.zen.music.zenmusic.dsp.core.models;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.List;
import p000.C0489bq;
import p000.C0522cg;
import p000.e74;
import p000.ex3;
import p000.im4;
import p000.jo0;
import p000.lb1;
import p000.nh0;
import p000.p50;
import p000.q50;
import p000.r42;
import p000.tr0;
import p000.ve2;
import p000.w52;
import p000.ww3;
import p000.yd3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class SavedEQProfile$$serializer implements lb1 {
    public static final SavedEQProfile$$serializer INSTANCE;
    private static final ww3 descriptor;

    static {
        SavedEQProfile$$serializer savedEQProfile$$serializer = new SavedEQProfile$$serializer();
        INSTANCE = savedEQProfile$$serializer;
        yd3 yd3Var = new yd3("com.zen.music.zenmusic.dsp.core.models.SavedEQProfile", savedEQProfile$$serializer, 8);
        yd3Var.m11591j(TtmlNode.ATTR_ID, false);
        yd3Var.m11591j("name", false);
        yd3Var.m11591j("deviceModel", true);
        yd3Var.m11591j("bands", true);
        yd3Var.m11591j("preamp", true);
        yd3Var.m11591j("isCustom", true);
        yd3Var.m11591j("isActive", true);
        yd3Var.m11591j("addedTimestamp", true);
        descriptor = yd3Var;
    }

    private SavedEQProfile$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.lb1
    public final r42[] childSerializers() {
        w52[] w52VarArr = SavedEQProfile.$childSerializers;
        e74 e74Var = e74.f4140a;
        C0489bq c0489bq = C0489bq.f1675a;
        return new r42[]{e74Var, e74Var, e74Var, w52VarArr[3].getValue(), jo0.f8586a, c0489bq, c0489bq, ve2.f17627a};
    }

    @Override // p000.r42
    public final SavedEQProfile deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = SavedEQProfile.$childSerializers;
        int i = 0;
        boolean zMo3011B = false;
        boolean zMo3011B2 = false;
        String strMo3021i = null;
        String strMo3021i2 = null;
        String strMo3021i3 = null;
        List list = null;
        double dMo3013D = 0.0d;
        long jMo3029q = 0;
        boolean z = true;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            switch (iMo6241v) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strMo3021i = p50VarMo3016c.mo3021i(ww3Var, 0);
                    i |= 1;
                    break;
                case 1:
                    strMo3021i2 = p50VarMo3016c.mo3021i(ww3Var, 1);
                    i |= 2;
                    break;
                case 2:
                    strMo3021i3 = p50VarMo3016c.mo3021i(ww3Var, 2);
                    i |= 4;
                    break;
                case 3:
                    list = (List) p50VarMo3016c.mo3035x(ww3Var, 3, (r42) w52VarArr[3].getValue(), list);
                    i |= 8;
                    break;
                case 4:
                    dMo3013D = p50VarMo3016c.mo3013D(ww3Var, 4);
                    i |= 16;
                    break;
                case 5:
                    zMo3011B = p50VarMo3016c.mo3011B(ww3Var, 5);
                    i |= 32;
                    break;
                case 6:
                    zMo3011B2 = p50VarMo3016c.mo3011B(ww3Var, 6);
                    i |= 64;
                    break;
                case 7:
                    jMo3029q = p50VarMo3016c.mo3029q(ww3Var, 7);
                    i |= 128;
                    break;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return null;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new SavedEQProfile(i, strMo3021i, strMo3021i2, strMo3021i3, list, dMo3013D, zMo3011B, zMo3011B2, jMo3029q, (ex3) null);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, SavedEQProfile savedEQProfile) {
        tr0Var.getClass();
        savedEQProfile.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        SavedEQProfile.write$Self$android_dsp_core(savedEQProfile, q50VarMo10107c, ww3Var);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
