package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w10 implements lb1 {
    public static final w10 INSTANCE;
    private static final ww3 descriptor;

    static {
        w10 w10Var = new w10();
        INSTANCE = w10Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.comment.CommentRenderer", w10Var, 9);
        yd3Var.m11591j("authorText", true);
        yd3Var.m11591j("authorThumbnail", true);
        yd3Var.m11591j("contentText", true);
        yd3Var.m11591j("publishedTimeText", true);
        yd3Var.m11591j("authorEndpoint", true);
        yd3Var.m11591j("commentId", true);
        yd3Var.m11591j("voteCount", true);
        yd3Var.m11591j("voteStatus", true);
        yd3Var.m11591j("replyCount", true);
        descriptor = yd3Var;
    }

    private w10() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        vr3 vr3Var = vr3.INSTANCE;
        r42 r42VarM6900b = BuiltinSerializersKt.m6900b(vr3Var);
        r42 r42VarM6900b2 = BuiltinSerializersKt.m6900b(ie4.INSTANCE);
        r42 r42VarM6900b3 = BuiltinSerializersKt.m6900b(vr3Var);
        r42 r42VarM6900b4 = BuiltinSerializersKt.m6900b(vr3Var);
        r42 r42VarM6900b5 = BuiltinSerializersKt.m6900b(ur2.INSTANCE);
        e74 e74Var = e74.f4140a;
        return new r42[]{r42VarM6900b, r42VarM6900b2, r42VarM6900b3, r42VarM6900b4, r42VarM6900b5, BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(vr3Var), BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(fy1.f5452a)};
    }

    @Override // p000.r42
    public final x10 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        x10 x10Var = null;
        boolean z = true;
        Integer num = null;
        wr3 wr3Var = null;
        je4 je4Var = null;
        wr3 wr3Var2 = null;
        wr3 wr3Var3 = null;
        xr2 xr2Var = null;
        String str = null;
        wr3 wr3Var4 = null;
        String str2 = null;
        int i = 0;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            switch (iMo6241v) {
                case -1:
                    z = false;
                    break;
                case 0:
                    wr3Var = (wr3) p50VarMo3016c.mo3026n(ww3Var, 0, vr3.INSTANCE, wr3Var);
                    i |= 1;
                    break;
                case 1:
                    je4Var = (je4) p50VarMo3016c.mo3026n(ww3Var, 1, ie4.INSTANCE, je4Var);
                    i |= 2;
                    break;
                case 2:
                    wr3Var2 = (wr3) p50VarMo3016c.mo3026n(ww3Var, 2, vr3.INSTANCE, wr3Var2);
                    i |= 4;
                    break;
                case 3:
                    wr3Var3 = (wr3) p50VarMo3016c.mo3026n(ww3Var, 3, vr3.INSTANCE, wr3Var3);
                    i |= 8;
                    break;
                case 4:
                    xr2Var = (xr2) p50VarMo3016c.mo3026n(ww3Var, 4, ur2.INSTANCE, xr2Var);
                    i |= 16;
                    break;
                case 5:
                    str = (String) p50VarMo3016c.mo3026n(ww3Var, 5, e74.f4140a, str);
                    i |= 32;
                    break;
                case 6:
                    wr3Var4 = (wr3) p50VarMo3016c.mo3026n(ww3Var, 6, vr3.INSTANCE, wr3Var4);
                    i |= 64;
                    break;
                case 7:
                    str2 = (String) p50VarMo3016c.mo3026n(ww3Var, 7, e74.f4140a, str2);
                    i |= 128;
                    break;
                case 8:
                    num = (Integer) p50VarMo3016c.mo3026n(ww3Var, 8, fy1.f5452a, num);
                    i |= 256;
                    break;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return x10Var;
            }
            x10Var = null;
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new x10(i, wr3Var, je4Var, wr3Var2, wr3Var3, xr2Var, str, wr3Var4, str2, num);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, x10 x10Var) {
        tr0Var.getClass();
        x10Var.getClass();
        Integer num = x10Var.f18659i;
        String str = x10Var.f18658h;
        wr3 wr3Var = x10Var.f18657g;
        String str2 = x10Var.f18656f;
        xr2 xr2Var = x10Var.f18655e;
        wr3 wr3Var2 = x10Var.f18654d;
        wr3 wr3Var3 = x10Var.f18653c;
        je4 je4Var = x10Var.f18652b;
        wr3 wr3Var4 = x10Var.f18651a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        if (q50VarMo10107c.mo9037d(ww3Var) || wr3Var4 != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, vr3.INSTANCE, wr3Var4);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || je4Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 1, ie4.INSTANCE, je4Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || wr3Var3 != null) {
            q50VarMo10107c.mo9038i(ww3Var, 2, vr3.INSTANCE, wr3Var3);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || wr3Var2 != null) {
            q50VarMo10107c.mo9038i(ww3Var, 3, vr3.INSTANCE, wr3Var2);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || xr2Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 4, ur2.INSTANCE, xr2Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || str2 != null) {
            q50VarMo10107c.mo9038i(ww3Var, 5, e74.f4140a, str2);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || wr3Var != null) {
            q50VarMo10107c.mo9038i(ww3Var, 6, vr3.INSTANCE, wr3Var);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || str != null) {
            q50VarMo10107c.mo9038i(ww3Var, 7, e74.f4140a, str);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || num != null) {
            q50VarMo10107c.mo9038i(ww3Var, 8, fy1.f5452a, num);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
