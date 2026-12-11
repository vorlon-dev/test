package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class bu2 extends cu2 {

    /* JADX INFO: renamed from: a */
    public final Class f1757a;

    /* JADX INFO: renamed from: b */
    public final String f1758b;

    public bu2(Class cls, String str) {
        this.f1757a = cls;
        this.f1758b = "::".concat(str);
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: a */
    public final int mo222a() {
        return 1;
    }

    @Override // p000.cu2
    /* JADX INFO: renamed from: g */
    public final boolean mo1237g(yt2 yt2Var) {
        return this.f1757a.isInstance(yt2Var);
    }

    public final String toString() {
        return this.f1758b;
    }
}
