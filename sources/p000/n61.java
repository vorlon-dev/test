package p000;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class n61 extends a71 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ t61 f10992a;

    public n61(t61 t61Var) {
        this.f10992a = t61Var;
    }

    @Override // p000.a71
    /* JADX INFO: renamed from: b */
    public final View mo189b(int i) {
        t61 t61Var = this.f10992a;
        View view = t61Var.mView;
        if (view != null) {
            return view.findViewById(i);
        }
        C0522cg.m1953m(ba0.m1373l("Fragment ", t61Var, " does not have a view"));
        return null;
    }

    @Override // p000.a71
    /* JADX INFO: renamed from: c */
    public final boolean mo190c() {
        return this.f10992a.mView != null;
    }
}
