package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class p13 {
    public static final C2638a Companion = new C2638a(null);

    /* JADX INFO: renamed from: a */
    public final boolean f13065a;

    /* JADX INFO: renamed from: b */
    public final gc2 f13066b;

    static {
        new p13(false, null);
    }

    public p13(boolean z, gc2 gc2Var) {
        this.f13065a = z;
        this.f13066b = gc2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p13)) {
            return false;
        }
        p13 p13Var = (p13) obj;
        return this.f13065a == p13Var.f13065a && this.f13066b == p13Var.f13066b;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f13065a) * 31;
        gc2 gc2Var = this.f13066b;
        return iHashCode + (gc2Var == null ? 0 : gc2Var.hashCode());
    }

    public final String toString() {
        return "ObservabilityConfig(isEnabled=" + this.f13065a + ", logLevel=" + this.f13066b + ')';
    }

    /* JADX INFO: renamed from: p13$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2638a {
        public /* synthetic */ C2638a(si0 si0Var) {
            this();
        }

        private C2638a() {
        }
    }
}
