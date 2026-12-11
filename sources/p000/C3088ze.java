package p000;

/* JADX INFO: renamed from: ze */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3088ze extends AbstractRunnableC0521cf {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f20455c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1313df f20456d;

    /* JADX WARN: Illegal instructions before constructor call */
    public C3088ze(C1313df c1313df, int i) {
        this.f20455c = i;
        int i2 = 0;
        switch (i) {
            case 1:
                this.f20456d = c1313df;
                super(c1313df, i2);
                ha3.m4459b();
                break;
            default:
                this.f20456d = c1313df;
                super(c1313df, i2);
                ha3.m4459b();
                break;
        }
    }

    @Override // p000.AbstractRunnableC0521cf
    /* JADX INFO: renamed from: b */
    public final void mo1938b() {
        C1313df c1313df;
        int i;
        C1313df c1313df2;
        switch (this.f20455c) {
            case 0:
                C2714qs c2714qs = new C2714qs();
                ha3.m4460c();
                try {
                    ds1 ds1Var = ha3.f6472a;
                    ds1Var.getClass();
                    synchronized (this.f20456d.f3618a) {
                        C2714qs c2714qs2 = this.f20456d.f3619b;
                        c2714qs.mo3071v(c2714qs2.m9345o(), c2714qs2);
                        c1313df = this.f20456d;
                        c1313df.f3623f = false;
                        i = c1313df.f3617B;
                        break;
                    }
                    c1313df.f3626x.mo3071v(c2714qs.f14365b, c2714qs);
                    synchronized (this.f20456d.f3618a) {
                        this.f20456d.f3617B -= i;
                        break;
                    }
                    ds1Var.getClass();
                    return;
                } catch (Throwable th) {
                    try {
                        ha3.f6472a.getClass();
                        break;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            default:
                C2714qs c2714qs3 = new C2714qs();
                ha3.m4460c();
                try {
                    ds1 ds1Var2 = ha3.f6472a;
                    ds1Var2.getClass();
                    synchronized (this.f20456d.f3618a) {
                        C2714qs c2714qs4 = this.f20456d.f3619b;
                        c2714qs3.mo3071v(c2714qs4.f14365b, c2714qs4);
                        c1313df2 = this.f20456d;
                        c1313df2.f3624v = false;
                        break;
                    }
                    c1313df2.f3626x.mo3071v(c2714qs3.f14365b, c2714qs3);
                    this.f20456d.f3626x.flush();
                    ds1Var2.getClass();
                    return;
                } catch (Throwable th3) {
                    try {
                        ha3.f6472a.getClass();
                        break;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
        }
    }
}
