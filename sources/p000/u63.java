package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class u63 {

    /* JADX INFO: renamed from: a */
    public final String f16790a;

    /* JADX INFO: renamed from: b */
    public final String f16791b;

    /* JADX INFO: renamed from: c */
    public final Integer f16792c;

    /* JADX INFO: renamed from: d */
    public final Long f16793d;

    /* JADX INFO: renamed from: e */
    public final String f16794e;

    public /* synthetic */ u63(String str, String str2, Integer num, Long l, String str3, int i, si0 si0Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : l, (i & 16) != 0 ? null : str3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u63)) {
            return false;
        }
        u63 u63Var = (u63) obj;
        return nz1.m7903b(this.f16790a, u63Var.f16790a) && nz1.m7903b(this.f16791b, u63Var.f16791b) && nz1.m7903b(this.f16792c, u63Var.f16792c) && nz1.m7903b(this.f16793d, u63Var.f16793d) && nz1.m7903b(this.f16794e, u63Var.f16794e);
    }

    public final int hashCode() {
        String str = this.f16790a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f16791b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f16792c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.f16793d;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.f16794e;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OptionalHeaders(cacheKey=");
        sb.append(this.f16790a);
        sb.append(", rywToken=");
        sb.append(this.f16791b);
        sb.append(", retryCount=");
        sb.append(this.f16792c);
        sb.append(", sessionDuration=");
        sb.append(this.f16793d);
        sb.append(", jwt=");
        return ba0.m1379r(sb, this.f16794e, ')');
    }

    public u63(String str, String str2, Integer num, Long l, String str3) {
        this.f16790a = str;
        this.f16791b = str2;
        this.f16792c = num;
        this.f16793d = l;
        this.f16794e = str3;
    }

    public u63() {
        this(null, null, null, null, null, 31, null);
    }
}
