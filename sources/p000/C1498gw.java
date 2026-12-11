package p000;

import android.view.ViewGroup;

/* JADX INFO: renamed from: gw */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1498gw extends ok4 {

    /* JADX INFO: renamed from: a */
    public boolean f6208a = false;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewGroup f6209b;

    public C1498gw(ViewGroup viewGroup) {
        this.f6209b = viewGroup;
    }

    @Override // p000.ok4, p000.mk4
    /* JADX INFO: renamed from: b */
    public final void mo4339b() {
        AbstractC3041yc.m11581j(this.f6209b, false);
    }

    @Override // p000.mk4
    /* JADX INFO: renamed from: c */
    public final void mo4340c(nk4 nk4Var) {
        if (!this.f6208a) {
            AbstractC3041yc.m11581j(this.f6209b, false);
        }
        nk4Var.m7786w(this);
    }

    @Override // p000.ok4, p000.mk4
    /* JADX INFO: renamed from: d */
    public final void mo4341d() {
        AbstractC3041yc.m11581j(this.f6209b, false);
        this.f6208a = true;
    }

    @Override // p000.ok4, p000.mk4
    /* JADX INFO: renamed from: e */
    public final void mo4342e() {
        AbstractC3041yc.m11581j(this.f6209b, true);
    }
}
