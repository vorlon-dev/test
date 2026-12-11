package p000;

/* JADX INFO: renamed from: vl */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2923vl extends yq3 {

    /* JADX INFO: renamed from: b */
    public final String f17740b;

    /* JADX INFO: renamed from: c */
    public final String f17741c;

    /* JADX INFO: renamed from: d */
    public final String f17742d;

    /* JADX INFO: renamed from: e */
    public final String f17743e;

    /* JADX INFO: renamed from: f */
    public final long f17744f;

    public C2923vl(String str, String str2, String str3, String str4, long j) {
        if (str == null) {
            C0522cg.m1954n("Null rolloutId");
            throw null;
        }
        this.f17740b = str;
        if (str2 == null) {
            C0522cg.m1954n("Null parameterKey");
            throw null;
        }
        this.f17741c = str2;
        this.f17742d = str3;
        if (str4 == null) {
            C0522cg.m1954n("Null variantId");
            throw null;
        }
        this.f17743e = str4;
        this.f17744f = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yq3)) {
            return false;
        }
        C2923vl c2923vl = (C2923vl) ((yq3) obj);
        return this.f17740b.equals(c2923vl.f17740b) && this.f17741c.equals(c2923vl.f17741c) && this.f17742d.equals(c2923vl.f17742d) && this.f17743e.equals(c2923vl.f17743e) && this.f17744f == c2923vl.f17744f;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f17740b.hashCode() ^ 1000003) * 1000003) ^ this.f17741c.hashCode()) * 1000003) ^ this.f17742d.hashCode()) * 1000003) ^ this.f17743e.hashCode()) * 1000003;
        long j = this.f17744f;
        return ((int) ((j >>> 32) ^ j)) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutAssignment{rolloutId=");
        sb.append(this.f17740b);
        sb.append(", parameterKey=");
        sb.append(this.f17741c);
        sb.append(", parameterValue=");
        sb.append(this.f17742d);
        sb.append(", variantId=");
        sb.append(this.f17743e);
        sb.append(", templateVersion=");
        return n32.m7635k(sb, this.f17744f, "}");
    }
}
