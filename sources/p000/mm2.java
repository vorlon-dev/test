package p000;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class mm2 implements pm1, ik1, Closeable {

    /* JADX INFO: renamed from: a */
    public final om1 f10694a;

    /* JADX INFO: renamed from: b */
    public final co1 f10695b;

    public mm2(om1 om1Var, co1 co1Var) {
        om1Var.getClass();
        co1Var.getClass();
        this.f10694a = om1Var;
        this.f10695b = co1Var;
    }

    /* JADX INFO: renamed from: L */
    public abstract tl0 mo2929L(fm2 fm2Var);

    /* JADX INFO: renamed from: Q */
    public abstract v53 mo2930Q(fm2 fm2Var, String str, String str2, Object obj);

    @Override // p000.pm1
    /* JADX INFO: renamed from: b */
    public final void mo236b(gm2 gm2Var, String str) {
        gm2Var.getClass();
        str.getClass();
        if (str.equals("NORMAL")) {
            ((z53) this.f10695b).m11886d(mo2930Q(gm2Var.f6021a, gm2Var.f6022b, gm2Var.f6023c, gm2Var.f6025e), false);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((lm2) this.f10694a).f10081c.m9400e(this);
    }

    @Override // p000.ik1
    /* JADX INFO: renamed from: i */
    public final void mo4952i() {
        ((lm2) this.f10694a).f10081c.mo237d(this);
    }

    @Override // p000.pm1
    /* JADX INFO: renamed from: o */
    public final void mo244o(fm2 fm2Var, String str) {
        fm2Var.getClass();
        str.getClass();
        if (str.equals("NORMAL")) {
            ((z53) this.f10695b).m11886d(mo2931z(fm2Var), false);
        }
    }

    @Override // p000.pm1
    /* JADX INFO: renamed from: p */
    public final void mo245p(fm2 fm2Var, String str) {
        fm2Var.getClass();
        str.getClass();
        if (str.equals("NORMAL")) {
            ((z53) this.f10695b).m11886d(mo2929L(fm2Var), false);
        }
    }

    /* JADX INFO: renamed from: z */
    public abstract ld0 mo2931z(fm2 fm2Var);
}
