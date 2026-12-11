package p000;

/* JADX INFO: renamed from: pe */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2657pe {

    /* JADX INFO: renamed from: a */
    public final String f13374a;

    /* JADX INFO: renamed from: b */
    public final String f13375b;

    public C2657pe(String str, String str2) {
        str.getClass();
        this.f13374a = str;
        this.f13375b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2657pe)) {
            return false;
        }
        C2657pe c2657pe = (C2657pe) obj;
        return nz1.m7903b(this.f13374a, c2657pe.f13374a) && nz1.m7903b(this.f13375b, c2657pe.f13375b);
    }

    public final int hashCode() {
        int iHashCode = this.f13374a.hashCode() * 31;
        String str = this.f13375b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return vc4.m10664q("Artist(name=", this.f13374a, ", id=", this.f13375b, ")");
    }
}
