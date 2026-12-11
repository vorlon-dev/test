package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class cx0 {

    /* JADX INFO: renamed from: a */
    public final int f3303a;

    /* JADX INFO: renamed from: b */
    public final String f3304b;

    public cx0(int i, String str) {
        this.f3303a = i;
        this.f3304b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cx0)) {
            return false;
        }
        cx0 cx0Var = (cx0) obj;
        return this.f3303a == cx0Var.f3303a && nz1.m7903b(this.f3304b, cx0Var.f3304b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f3303a) * 31;
        String str = this.f3304b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FeatureFlagsHttpResponse(statusCode=");
        sb.append(this.f3303a);
        sb.append(", body=");
        return ba0.m1379r(sb, this.f3304b, ')');
    }
}
