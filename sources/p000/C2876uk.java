package p000;

/* JADX INFO: renamed from: uk */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2876uk extends qc0 {

    /* JADX INFO: renamed from: a */
    public final String f17050a;

    /* JADX INFO: renamed from: b */
    public final String f17051b;

    public C2876uk(String str, String str2) {
        this.f17050a = str;
        this.f17051b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qc0) {
            C2876uk c2876uk = (C2876uk) ((qc0) obj);
            if (this.f17050a.equals(c2876uk.f17050a) && this.f17051b.equals(c2876uk.f17051b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f17051b.hashCode() ^ ((this.f17050a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutVariant{rolloutId=");
        sb.append(this.f17050a);
        sb.append(", variantId=");
        return vc4.m10665r(sb, this.f17051b, "}");
    }
}
