package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class he2 implements x53 {

    /* JADX INFO: renamed from: a */
    public final String f6569a;

    /* JADX INFO: renamed from: b */
    public final String f6570b;

    /* JADX INFO: renamed from: c */
    public final String f6571c;

    public /* synthetic */ he2(String str, String str2, String str3, int i, si0 si0Var) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof he2)) {
            return false;
        }
        he2 he2Var = (he2) obj;
        return nz1.m7903b(this.f6569a, he2Var.f6569a) && nz1.m7903b(this.f6570b, he2Var.f6570b) && nz1.m7903b(this.f6571c, he2Var.f6571c);
    }

    public final int hashCode() {
        int iHashCode = this.f6569a.hashCode() * 31;
        String str = this.f6570b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f6571c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LoginWaitMetadata(onesignalId=");
        sb.append(this.f6569a);
        sb.append(", emailSubscriptionId=");
        sb.append(this.f6570b);
        sb.append(", smsSubscriptionId=");
        return ba0.m1379r(sb, this.f6571c, ')');
    }

    public he2(String str, String str2, String str3) {
        str.getClass();
        this.f6569a = str;
        this.f6570b = str2;
        this.f6571c = str3;
    }
}
