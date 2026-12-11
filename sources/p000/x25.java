package p000;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class x25 extends w35 {

    /* JADX INFO: renamed from: b */
    public final WeakReference f18680b;

    public x25(z25 z25Var) {
        this.f18680b = new WeakReference(z25Var);
    }

    @Override // p000.w35
    /* JADX INFO: renamed from: Q */
    public final void mo10838Q(p45 p45Var) {
        z25 z25Var = (z25) this.f18680b.get();
        if (z25Var == null) {
            return;
        }
        v25 v25Var = new v25(this, z25Var, z25Var, p45Var);
        a35 a35Var = z25Var.f20247a.f6326e;
        a35Var.sendMessage(a35Var.obtainMessage(1, v25Var));
    }
}
