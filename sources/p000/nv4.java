package p000;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class nv4 extends tv4 {

    /* JADX INFO: renamed from: c */
    public final WindowInsets.Builder f11420c;

    public nv4(fw4 fw4Var) {
        super(fw4Var);
        WindowInsets windowInsetsM3970b = fw4Var.m3970b();
        this.f11420c = windowInsetsM3970b != null ? ni2.m7740d(windowInsetsM3970b) : ni2.m7739c();
    }

    @Override // p000.tv4
    /* JADX INFO: renamed from: b */
    public fw4 mo7583b() {
        m10158a();
        fw4 fw4VarM3969c = fw4.m3969c(this.f11420c.build(), null);
        cw4 cw4Var = fw4VarM3969c.f5432a;
        cw4Var.mo2818u(null);
        cw4Var.mo2817t(null);
        cw4Var.mo2822y(this.f16527a);
        cw4Var.mo2823z(this.f16528b);
        return fw4VarM3969c;
    }

    @Override // p000.tv4
    /* JADX INFO: renamed from: d */
    public void mo7584d(jx1 jx1Var) {
        this.f11420c.setStableInsets(jx1Var.m6613c());
    }

    @Override // p000.tv4
    /* JADX INFO: renamed from: e */
    public void mo7585e(jx1 jx1Var) {
        this.f11420c.setSystemWindowInsets(jx1Var.m6613c());
    }

    public nv4() {
        this.f11420c = ni2.m7739c();
    }
}
