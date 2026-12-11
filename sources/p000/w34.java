package p000;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class w34 implements ep1, ik1, Closeable {

    /* JADX INFO: renamed from: a */
    public final dp1 f18048a;

    /* JADX INFO: renamed from: b */
    public final co1 f18049b;

    public w34(dp1 dp1Var, co1 co1Var) {
        dp1Var.getClass();
        co1Var.getClass();
        this.f18048a = dp1Var;
        this.f18049b = co1Var;
    }

    @Override // p000.ep1
    /* JADX INFO: renamed from: b */
    public final void mo3433b(gm2 gm2Var, String str) {
        v53 v53VarMo7813z;
        gm2Var.getClass();
        str.getClass();
        if (str.equals("NORMAL") && (v53VarMo7813z = mo7813z(gm2Var.f6021a, gm2Var.f6022b, gm2Var.f6023c, gm2Var.f6025e)) != null) {
            ((z53) this.f18049b).m11886d(v53VarMo7813z, false);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((v34) this.f18048a).f17448b.m9400e(this);
    }

    @Override // p000.ik1
    /* JADX INFO: renamed from: i */
    public final void mo4952i() {
        ((v34) this.f18048a).f17448b.mo237d(this);
    }

    /* JADX INFO: renamed from: o */
    public abstract void mo7812o(fm2 fm2Var);

    @Override // p000.ep1
    /* JADX INFO: renamed from: p */
    public final void mo3434p(fm2 fm2Var, String str) {
        fm2Var.getClass();
        str.getClass();
        if (str.equals("NORMAL")) {
            mo7812o(fm2Var);
        }
    }

    /* JADX INFO: renamed from: z */
    public abstract v53 mo7813z(fm2 fm2Var, String str, String str2, Object obj);
}
