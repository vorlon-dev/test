package p000;

/* JADX INFO: renamed from: qz */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2723qz extends AbstractRunnableC0521cf {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ j64 f14466c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ fl2 f14467d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ lx4 f14468e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2723qz(lx4 lx4Var, j64 j64Var, fl2 fl2Var) {
        super(((C2854tz) lx4Var.f10257d).f16617e, 2);
        this.f14468e = lx4Var;
        this.f14466c = j64Var;
        this.f14467d = fl2Var;
    }

    @Override // p000.AbstractRunnableC0521cf
    /* JADX INFO: renamed from: c */
    public final void mo1939c() {
        ha3.m4460c();
        try {
            ha3.m4458a();
            ds1 ds1Var = ha3.f6472a;
            ds1Var.getClass();
            m9420f();
            ds1Var.getClass();
        } catch (Throwable th) {
            try {
                ha3.f6472a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m9420f() {
        j64 j64Var = this.f14466c;
        fl2 fl2Var = this.f14467d;
        j64 j64Var2 = (j64) this.f14468e.f10256c;
        if (j64Var2 != null) {
            fl2Var = new fl2();
            j64Var = j64Var2;
        }
        ((C2854tz) this.f14468e.f10257d).f16622j = true;
        try {
            ((AbstractC2583nz) this.f14468e.f10255b).onClose(j64Var, fl2Var);
            ((C2854tz) this.f14468e.f10257d).m10211b();
            by3 by3Var = ((C2854tz) this.f14468e.f10257d).f16616d;
            if (j64Var.m6332f()) {
                ((me2) by3Var.f1865c).mo4527b();
            } else {
                ((me2) by3Var.f1866d).mo4527b();
            }
        } catch (Throwable th) {
            ((C2854tz) this.f14468e.f10257d).m10211b();
            by3 by3Var2 = ((C2854tz) this.f14468e.f10257d).f16616d;
            if (j64Var.m6332f()) {
                ((me2) by3Var2.f1865c).mo4527b();
            } else {
                ((me2) by3Var2.f1866d).mo4527b();
            }
            throw th;
        }
    }
}
