package p000;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class vv4 extends uv4 {

    /* JADX INFO: renamed from: r */
    public jx1 f17895r;

    public vv4(fw4 fw4Var, WindowInsets windowInsets) {
        super(fw4Var, windowInsets);
        this.f17895r = null;
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: b */
    public fw4 mo2805b() {
        return fw4.m3969c(this.f17283c.consumeStableInsets(), null);
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: c */
    public fw4 mo2806c() {
        return fw4.m3969c(this.f17283c.consumeSystemWindowInsets(), null);
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: j */
    public final jx1 mo2810j() {
        if (this.f17895r == null) {
            WindowInsets windowInsets = this.f17283c;
            this.f17895r = jx1.m6611a(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f17895r;
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: q */
    public boolean mo2815q() {
        return this.f17283c.isConsumed();
    }

    @Override // p000.cw4
    /* JADX INFO: renamed from: w */
    public void mo2820w(jx1 jx1Var) {
        this.f17895r = jx1Var;
    }
}
