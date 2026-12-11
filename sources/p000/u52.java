package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class u52 implements zl1 {

    /* JADX INFO: renamed from: a */
    public final xg3 f16782a;

    /* JADX INFO: renamed from: b */
    public final v52 f16783b;

    /* JADX WARN: Multi-variable type inference failed */
    public u52(xg3 xg3Var) {
        xg3Var.getClass();
        this.f16782a = xg3Var;
        this.f16783b = new v52(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a */
    public final String m10320a() {
        String language = ((wg3) this.f16782a.m10556a()).getLanguage();
        return language == null ? this.f16783b.m10582a() : language;
    }
}
