package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class s02 {
    public static final C2773a Companion = new C2773a(null);

    /* JADX INFO: renamed from: a */
    public final String f15104a;

    /* JADX INFO: renamed from: b */
    public final String f15105b;

    /* JADX INFO: renamed from: c */
    public final String f15106c;

    public s02(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.f15104a = str;
        this.f15105b = str2;
        this.f15106c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s02)) {
            return false;
        }
        s02 s02Var = (s02) obj;
        return this.f15104a.equals(s02Var.f15104a) && this.f15105b.equals(s02Var.f15105b) && nz1.m7903b(this.f15106c, s02Var.f15106c);
    }

    public final int hashCode() {
        int iM1367f = ba0.m1367f(this.f15104a.hashCode() * 31, 31, this.f15105b);
        String str = this.f15106c;
        return iM1367f + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IvBackendParams(aliasLabel=");
        sb.append(this.f15104a);
        sb.append(", aliasValue=");
        sb.append(this.f15105b);
        sb.append(", jwt=");
        return ba0.m1379r(sb, this.f15106c, ')');
    }

    /* JADX INFO: renamed from: s02$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2773a {
        public /* synthetic */ C2773a(si0 si0Var) {
            this();
        }

        private C2773a() {
        }
    }
}
