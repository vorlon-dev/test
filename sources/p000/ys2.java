package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ys2 implements lb1 {
    public static final ys2 INSTANCE;
    private static final ww3 descriptor;

    static {
        ys2 ys2Var = new ys2();
        INSTANCE = ys2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.body.NextBody", ys2Var, 7);
        yd3Var.m11591j("context", false);
        yd3Var.m11591j("videoId", false);
        yd3Var.m11591j("playlistId", false);
        yd3Var.m11591j("playlistSetVideoId", false);
        yd3Var.m11591j("index", false);
        yd3Var.m11591j("params", false);
        yd3Var.m11591j("continuation", false);
        descriptor = yd3Var;
    }

    private ys2() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        e74 e74Var = e74.f4140a;
        return new r42[]{a80.INSTANCE, BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(fy1.f5452a), BuiltinSerializersKt.m6900b(e74Var), BuiltinSerializersKt.m6900b(e74Var)};
    }

    @Override // p000.r42
    public final zs2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        n80 n80Var = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        Integer num = null;
        String str4 = null;
        String str5 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            switch (iMo6241v) {
                case -1:
                    z = false;
                    break;
                case 0:
                    n80Var = (n80) p50VarMo3016c.mo3035x(ww3Var, 0, a80.INSTANCE, n80Var);
                    i |= 1;
                    break;
                case 1:
                    str = (String) p50VarMo3016c.mo3026n(ww3Var, 1, e74.f4140a, str);
                    i |= 2;
                    break;
                case 2:
                    str2 = (String) p50VarMo3016c.mo3026n(ww3Var, 2, e74.f4140a, str2);
                    i |= 4;
                    break;
                case 3:
                    str3 = (String) p50VarMo3016c.mo3026n(ww3Var, 3, e74.f4140a, str3);
                    i |= 8;
                    break;
                case 4:
                    num = (Integer) p50VarMo3016c.mo3026n(ww3Var, 4, fy1.f5452a, num);
                    i |= 16;
                    break;
                case 5:
                    str4 = (String) p50VarMo3016c.mo3026n(ww3Var, 5, e74.f4140a, str4);
                    i |= 32;
                    break;
                case 6:
                    str5 = (String) p50VarMo3016c.mo3026n(ww3Var, 6, e74.f4140a, str5);
                    i |= 64;
                    break;
                default:
                    C0522cg.m1946f(iMo6241v);
                    return null;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new zs2(i, n80Var, str, str2, str3, num, str4, str5);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, zs2 zs2Var) {
        tr0Var.getClass();
        zs2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        y64 y64Var = (y64) q50VarMo10107c;
        y64Var.m11501y(ww3Var, 0, a80.INSTANCE, zs2Var.f20720a);
        e74 e74Var = e74.f4140a;
        y64Var.mo9038i(ww3Var, 1, e74Var, zs2Var.f20721b);
        y64Var.mo9038i(ww3Var, 2, e74Var, zs2Var.f20722c);
        y64Var.mo9038i(ww3Var, 3, e74Var, zs2Var.f20723d);
        y64Var.mo9038i(ww3Var, 4, fy1.f5452a, zs2Var.f20724e);
        y64Var.mo9038i(ww3Var, 5, e74Var, zs2Var.f20725f);
        y64Var.mo9038i(ww3Var, 6, e74Var, zs2Var.f20726g);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
