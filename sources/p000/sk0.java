package p000;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sk0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15498a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ tk0 f15499b;

    public /* synthetic */ sk0(tk0 tk0Var, int i) {
        this.f15498a = i;
        this.f15499b = tk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f15498a;
        tk0 tk0Var = this.f15499b;
        switch (i) {
            case 0:
                tk0.m10062a(tk0Var);
                return;
            default:
                if (tk0Var.f16161v != 0) {
                    xc2.m11246h().m11249c(tk0.f16153B, "Already started work for " + tk0Var.f16157c);
                    return;
                }
                tk0Var.f16161v = 1;
                xc2.m11246h().m11249c(tk0.f16153B, "onAllConstraintsMet for " + tk0Var.f16157c);
                if (!tk0Var.f16158d.f4224d.m7198f(tk0Var.f16154A, null)) {
                    tk0Var.m10063c();
                    return;
                }
                yx4 yx4Var = tk0Var.f16158d.f4223c;
                gx4 gx4Var = tk0Var.f16157c;
                synchronized (yx4Var.f20113d) {
                    xc2.m11246h().m11249c(yx4.f20109e, "Starting timer for " + gx4Var);
                    yx4Var.m11805a(gx4Var);
                    xx4 xx4Var = new xx4(yx4Var, gx4Var);
                    yx4Var.f20111b.put(gx4Var, xx4Var);
                    yx4Var.f20112c.put(gx4Var, tk0Var);
                    ((Handler) yx4Var.f20110a.f6099b).postDelayed(xx4Var, 600000L);
                    break;
                }
                return;
        }
    }
}
