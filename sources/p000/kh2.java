package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kh2 {

    /* JADX INFO: renamed from: a */
    public final String f9238a;

    /* JADX INFO: renamed from: b */
    public final ey1 f9239b;

    public kh2(String str, ey1 ey1Var) {
        this.f9238a = str;
        this.f9239b = ey1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kh2)) {
            return false;
        }
        kh2 kh2Var = (kh2) obj;
        return this.f9238a.equals(kh2Var.f9238a) && this.f9239b.equals(kh2Var.f9239b);
    }

    public final int hashCode() {
        return this.f9239b.hashCode() + (this.f9238a.hashCode() * 31);
    }

    public final String toString() {
        return "MatchGroup(value=" + this.f9238a + ", range=" + this.f9239b + ')';
    }
}
