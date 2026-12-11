package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class fc2 {

    /* JADX INFO: renamed from: a */
    public final boolean f4943a;

    /* JADX INFO: renamed from: b */
    public final int f4944b;

    /* JADX INFO: renamed from: c */
    public final String f4945c;

    public fc2(boolean z, int i, String str) {
        this.f4943a = z;
        this.f4944b = i;
        this.f4945c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fc2)) {
            return false;
        }
        fc2 fc2Var = (fc2) obj;
        return this.f4943a == fc2Var.f4943a && this.f4944b == fc2Var.f4944b && nz1.m7903b(this.f4945c, fc2Var.f4945c);
    }

    public final int hashCode() {
        int iHashCode = (Integer.hashCode(this.f4944b) + (Boolean.hashCode(this.f4943a) * 31)) * 31;
        String str = this.f4945c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LogHttpResponse(success=");
        sb.append(this.f4943a);
        sb.append(", statusCode=");
        sb.append(this.f4944b);
        sb.append(", message=");
        return ba0.m1379r(sb, this.f4945c, ')');
    }

    public /* synthetic */ fc2(boolean z, int i, String str, int i2, si0 si0Var) {
        this(z, i, (i2 & 4) != 0 ? null : str);
    }
}
