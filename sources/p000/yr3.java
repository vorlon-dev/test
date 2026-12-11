package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yr3 {

    /* JADX INFO: renamed from: a */
    public final String f19954a;

    /* JADX INFO: renamed from: b */
    public final Long f19955b;

    public yr3(String str, Long l) {
        str.getClass();
        this.f19954a = str;
        this.f19955b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yr3)) {
            return false;
        }
        yr3 yr3Var = (yr3) obj;
        return this.f19954a.equals(yr3Var.f19954a) && nz1.m7903b(this.f19955b, yr3Var.f19955b);
    }

    public final int hashCode() {
        int iHashCode = this.f19954a.hashCode() * 31;
        Long l = this.f19955b;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "RywData(rywToken=" + this.f19954a + ", rywDelay=" + this.f19955b + ')';
    }
}
