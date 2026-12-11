package p000;

/* JADX INFO: renamed from: q7 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2692q7 {

    /* JADX INFO: renamed from: a */
    public final String f13910a;

    /* JADX INFO: renamed from: b */
    public final String f13911b;

    public C2692q7(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f13910a = str;
        this.f13911b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2692q7)) {
            return false;
        }
        C2692q7 c2692q7 = (C2692q7) obj;
        return nz1.m7903b(this.f13910a, c2692q7.f13910a) && nz1.m7903b(this.f13911b, c2692q7.f13911b);
    }

    public final int hashCode() {
        return this.f13911b.hashCode() + (this.f13910a.hashCode() * 31);
    }

    public final String toString() {
        return vc4.m10664q("Album(name=", this.f13910a, ", id=", this.f13911b, ")");
    }
}
