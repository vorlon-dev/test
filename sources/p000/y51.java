package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class y51 implements l60 {
    @Override // p000.ng2
    /* JADX INFO: renamed from: b */
    public void mo1995b(j64 j64Var) {
        mo3485f().mo1995b(j64Var);
    }

    @Override // p000.ry1
    /* JADX INFO: renamed from: c */
    public final vy1 mo1996c() {
        return mo3485f().mo1996c();
    }

    @Override // p000.ng2
    /* JADX INFO: renamed from: d */
    public void mo1997d(j64 j64Var) {
        mo3485f().mo1997d(j64Var);
    }

    @Override // p000.ng2
    /* JADX INFO: renamed from: e */
    public final Runnable mo1998e(mg2 mg2Var) {
        return mo3485f().mo1998e(mg2Var);
    }

    /* JADX INFO: renamed from: f */
    public abstract l60 mo3485f();

    @Override // p000.l60
    public final C3045yf getAttributes() {
        return mo3485f().getAttributes();
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(mo3485f(), "delegate");
        return u11VarM9565A.toString();
    }
}
