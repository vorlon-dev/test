package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class or2 extends ha0 implements rk0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ rk0 f12864b;

    /* JADX INFO: renamed from: c */
    public final ha0 f12865c;

    /* JADX INFO: renamed from: d */
    public final String f12866d;

    /* JADX WARN: Multi-variable type inference failed */
    public or2(ha0 ha0Var, String str) {
        rk0 rk0Var = ha0Var instanceof rk0 ? (rk0) ha0Var : null;
        this.f12864b = rk0Var == null ? vi0.f17710a : rk0Var;
        this.f12865c = ha0Var;
        this.f12866d = str;
    }

    @Override // p000.rk0
    /* JADX INFO: renamed from: b */
    public final void mo2794b(long j, C2891uv c2891uv) {
        this.f12864b.mo2794b(j, c2891uv);
    }

    @Override // p000.rk0
    /* JADX INFO: renamed from: i */
    public final on0 mo2795i(long j, bf4 bf4Var, fa0 fa0Var) {
        return this.f12864b.mo2795i(j, bf4Var, fa0Var);
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: o */
    public final void mo1396o(fa0 fa0Var, Runnable runnable) {
        this.f12865c.mo1396o(fa0Var, runnable);
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: p */
    public final void mo1984p(fa0 fa0Var, Runnable runnable) {
        this.f12865c.mo1984p(fa0Var, runnable);
    }

    @Override // p000.ha0
    public final String toString() {
        return this.f12866d;
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: z */
    public final boolean mo4456z(fa0 fa0Var) {
        return this.f12865c.mo4456z(fa0Var);
    }
}
