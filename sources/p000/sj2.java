package p000;

import android.view.ActionProvider;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sj2 implements ActionProvider.VisibilityListener {

    /* JADX INFO: renamed from: a */
    public r55 f15482a;

    /* JADX INFO: renamed from: b */
    public final ActionProvider f15483b;

    public sj2(vj2 vj2Var, ActionProvider actionProvider) {
        this.f15483b = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        r55 r55Var = this.f15482a;
        if (r55Var != null) {
            kj2 kj2Var = ((rj2) r55Var.f14600b).f14812n;
            kj2Var.f9276h = true;
            kj2Var.m6836p(true);
        }
    }
}
