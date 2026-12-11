package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class b33 implements InterfaceC2762rv {

    /* JADX INFO: renamed from: a */
    public final u23 f1283a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ c33 f1284b;

    public b33(c33 c33Var, u23 u23Var) {
        u23Var.getClass();
        this.f1284b = c33Var;
        this.f1283a = u23Var;
    }

    @Override // p000.InterfaceC2762rv
    public final void cancel() {
        c33 c33Var = this.f1284b;
        C2869ud c2869ud = c33Var.f1995b;
        u23 u23Var = this.f1283a;
        c2869ud.remove(u23Var);
        if (nz1.m7903b(c33Var.f1996c, u23Var)) {
            u23Var.handleOnBackCancelled();
            c33Var.f1996c = null;
        }
        u23Var.removeCancellable(this);
        l91 enabledChangedCallback$activity_release = u23Var.getEnabledChangedCallback$activity_release();
        if (enabledChangedCallback$activity_release != null) {
            enabledChangedCallback$activity_release.invoke();
        }
        u23Var.setEnabledChangedCallback$activity_release(null);
    }
}
