package p000;

import io.ktor.http.LinkHeader;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cc4 implements lb1 {
    public static final cc4 INSTANCE;
    private static final ww3 descriptor;

    static {
        cc4 cc4Var = new cc4();
        INSTANCE = cc4Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.Tabs.Tab.TabRenderer", cc4Var, 3);
        yd3Var.m11591j(LinkHeader.Parameters.Title, false);
        yd3Var.m11591j("content", false);
        yd3Var.m11591j("endpoint", false);
        descriptor = yd3Var;
    }

    private cc4() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        return new r42[]{BuiltinSerializersKt.m6900b(e74.f4140a), BuiltinSerializersKt.m6900b(dc4.INSTANCE), BuiltinSerializersKt.m6900b(ur2.INSTANCE)};
    }

    @Override // p000.r42
    public final fc4 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        String str = null;
        ec4 ec4Var = null;
        xr2 xr2Var = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                str = (String) p50VarMo3016c.mo3026n(ww3Var, 0, e74.f4140a, str);
                i |= 1;
            } else if (iMo6241v == 1) {
                ec4Var = (ec4) p50VarMo3016c.mo3026n(ww3Var, 1, dc4.INSTANCE, ec4Var);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                xr2Var = (xr2) p50VarMo3016c.mo3026n(ww3Var, 2, ur2.INSTANCE, xr2Var);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new fc4(i, str, ec4Var, xr2Var);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, fc4 fc4Var) {
        tr0Var.getClass();
        fc4Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        q50VarMo10107c.mo9038i(ww3Var, 0, e74.f4140a, fc4Var.f4946a);
        q50VarMo10107c.mo9038i(ww3Var, 1, dc4.INSTANCE, fc4Var.f4947b);
        q50VarMo10107c.mo9038i(ww3Var, 2, ur2.INSTANCE, fc4Var.f4948c);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
