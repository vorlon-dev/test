package p000;

import java.util.List;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m30 implements lb1 {
    public static final m30 INSTANCE;
    private static final ww3 descriptor;

    static {
        m30 m30Var = new m30();
        INSTANCE = m30Var;
        yd3 yd3Var = new yd3("com.music.innertube.models.comment.CommentThreadRenderer.Replies.CommentRepliesRenderer", m30Var, 3);
        yd3Var.m11591j("contents", true);
        yd3Var.m11591j("viewReplies", true);
        yd3Var.m11591j("hideReplies", true);
        descriptor = yd3Var;
    }

    private m30() {
    }

    @Override // p000.lb1
    public final r42[] childSerializers() {
        r42 r42VarM6900b = BuiltinSerializersKt.m6900b((r42) p30.f13100d[0].getValue());
        C2537mt c2537mt = C2537mt.INSTANCE;
        return new r42[]{r42VarM6900b, BuiltinSerializersKt.m6900b(c2537mt), BuiltinSerializersKt.m6900b(c2537mt)};
    }

    @Override // p000.r42
    public final p30 deserialize(nh0 nh0Var) {
        nh0Var.getClass();
        ww3 ww3Var = descriptor;
        p50 p50VarMo3016c = nh0Var.mo3016c(ww3Var);
        w52[] w52VarArr = p30.f13100d;
        boolean z = true;
        int i = 0;
        List list = null;
        C2672pt c2672pt = null;
        C2672pt c2672pt2 = null;
        while (z) {
            int iMo6241v = p50VarMo3016c.mo6241v(ww3Var);
            if (iMo6241v == -1) {
                z = false;
            } else if (iMo6241v == 0) {
                list = (List) p50VarMo3016c.mo3026n(ww3Var, 0, (r42) w52VarArr[0].getValue(), list);
                i |= 1;
            } else if (iMo6241v == 1) {
                c2672pt = (C2672pt) p50VarMo3016c.mo3026n(ww3Var, 1, C2537mt.INSTANCE, c2672pt);
                i |= 2;
            } else {
                if (iMo6241v != 2) {
                    C0522cg.m1946f(iMo6241v);
                    return null;
                }
                c2672pt2 = (C2672pt) p50VarMo3016c.mo3026n(ww3Var, 2, C2537mt.INSTANCE, c2672pt2);
                i |= 4;
            }
        }
        p50VarMo3016c.mo3015b(ww3Var);
        return new p30(i, list, c2672pt, c2672pt2);
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return descriptor;
    }

    @Override // p000.r42
    public final void serialize(tr0 tr0Var, p30 p30Var) {
        tr0Var.getClass();
        p30Var.getClass();
        C2672pt c2672pt = p30Var.f13103c;
        C2672pt c2672pt2 = p30Var.f13102b;
        List list = p30Var.f13101a;
        ww3 ww3Var = descriptor;
        q50 q50VarMo10107c = tr0Var.mo10107c(ww3Var);
        w52[] w52VarArr = p30.f13100d;
        if (q50VarMo10107c.mo9037d(ww3Var) || list != null) {
            q50VarMo10107c.mo9038i(ww3Var, 0, (r42) w52VarArr[0].getValue(), list);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || c2672pt2 != null) {
            q50VarMo10107c.mo9038i(ww3Var, 1, C2537mt.INSTANCE, c2672pt2);
        }
        if (q50VarMo10107c.mo9037d(ww3Var) || c2672pt != null) {
            q50VarMo10107c.mo9038i(ww3Var, 2, C2537mt.INSTANCE, c2672pt);
        }
        q50VarMo10107c.mo9036b(ww3Var);
    }

    @Override // p000.lb1
    public /* bridge */ r42[] typeParametersSerializers() {
        return im4.f7312c;
    }
}
