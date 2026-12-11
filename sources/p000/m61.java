package p000;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class m61 extends r61 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ t61 f10371a;

    public m61(t61 t61Var) {
        this.f10371a = t61Var;
    }

    @Override // p000.r61
    /* JADX INFO: renamed from: a */
    public final void mo7390a() {
        t61 t61Var = this.f10371a;
        t61Var.mSavedStateRegistryController.f10794a.m8650a();
        gk5.m4210i(t61Var);
        Bundle bundle = t61Var.mSavedFragmentState;
        t61Var.mSavedStateRegistryController.m7559a(bundle != null ? bundle.getBundle("registryState") : null);
    }
}
