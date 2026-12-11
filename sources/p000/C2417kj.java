package p000;

/* JADX INFO: renamed from: kj */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2417kj extends l40 {

    /* JADX INFO: renamed from: a */
    public final C1485gl f9261a;

    public C2417kj(C1485gl c1485gl) {
        k40 k40Var = k40.f8938a;
        this.f9261a = c1485gl;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l40)) {
            return false;
        }
        if (!this.f9261a.equals(((C2417kj) ((l40) obj)).f9261a)) {
            return false;
        }
        Object obj2 = k40.f8938a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.f9261a.hashCode() ^ 1000003) * 1000003) ^ k40.f8938a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.f9261a + ", productIdOrigin=" + k40.f8938a + "}";
    }
}
