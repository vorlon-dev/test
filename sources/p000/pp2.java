package p000;

import io.ktor.http.LinkHeader;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pp2 implements lb1 {
    public static final pp2 INSTANCE;
    private static final ww3 descriptor;

    static {
        pp2 pp2Var = new pp2();
        INSTANCE = pp2Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.MusicQueueRenderer.Header.MusicQueueHeaderRenderer", pp2Var, 2);
        yd3Var.m11591j(LinkHeader.Parameters.Title, false);
        yd3Var.m11591j("subtitle", false);
        descriptor = yd3Var;
    }

    private pp2() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        vr3 vr3Var = vr3.INSTANCE;
        return new r42[]{BuiltinSerializersKt.m6900b(vr3Var), BuiltinSerializersKt.m6900b(vr3Var)};
    }

    @Override // p000.r42
    public final qp2 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        boolean z = true;
        int i = 0;
        wr3 wr3Var = null;
        wr3 wr3Var2 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                wr3Var = (wr3) p50VarMo3016c.mo3026n(ww3Var, 0, vr3.INSTANCE, wr3Var);
                i |= 1;
            } else {
                if (iMo6241v != 1) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                wr3Var2 = (wr3) p50VarMo3016c.mo3026n(ww3Var, 1, vr3.INSTANCE, wr3Var2);
                i |= 2;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new qp2(i, wr3Var, wr3Var2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, qp2 qp2Var) {
        tr0Var.getClass();
        qp2Var.getClass();
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        vr3 vr3Var = vr3.INSTANCE;
        q50VarMo10107c.mo9038i(ww3Var, 0, vr3Var, qp2Var.f14303a);
        q50VarMo10107c.mo9038i(ww3Var, 1, vr3Var, qp2Var.f14304b);
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
