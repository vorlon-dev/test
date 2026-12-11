package p000;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class b35 extends p35 {

    /* JADX INFO: renamed from: a */
    public final WeakReference f1288a;

    public b35(c35 c35Var) {
        this.f1288a = new WeakReference(c35Var);
    }

    @Override // p000.p35
    /* JADX INFO: renamed from: a */
    public final void mo1323a() {
        c35 c35Var = (c35) this.f1288a.get();
        if (c35Var == null) {
            return;
        }
        c35Var.m1821h();
    }
}
