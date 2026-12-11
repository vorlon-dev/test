package p000;

/* JADX INFO: renamed from: mm */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2529mm implements InterfaceC2674pv {

    /* JADX INFO: renamed from: a */
    public final C2476lm[] f10692a;

    public C2529mm(C2476lm[] c2476lmArr) {
        this.f10692a = c2476lmArr;
    }

    @Override // p000.InterfaceC2674pv
    /* JADX INFO: renamed from: a */
    public final void mo7531a(Throwable th) {
        m7532b();
    }

    /* JADX INFO: renamed from: b */
    public final void m7532b() {
        for (C2476lm c2476lm : this.f10692a) {
            on0 on0Var = c2476lm.f10068f;
            if (on0Var == null) {
                nz1.m7896L("handle");
                throw null;
            }
            on0Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.f10692a + ']';
    }
}
