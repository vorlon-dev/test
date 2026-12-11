package p000;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class h56 {

    /* JADX INFO: renamed from: a */
    public final boolean f6373a;

    /* JADX INFO: renamed from: b */
    public final List f6374b;

    /* JADX INFO: renamed from: c */
    public final v85 f6375c;

    /* JADX INFO: renamed from: d */
    public final String f6376d;

    /* JADX INFO: renamed from: e */
    public final String f6377e;

    /* JADX INFO: renamed from: f */
    public final List f6378f;

    /* JADX INFO: renamed from: g */
    public final List f6379g;

    /* JADX INFO: renamed from: h */
    public final boolean f6380h;

    /* JADX INFO: renamed from: i */
    public final boolean f6381i;

    /* JADX INFO: renamed from: j */
    public final boolean f6382j;

    /* JADX INFO: renamed from: k */
    public final q06 f6383k;

    public h56(boolean z, ir1 ir1Var, v85 v85Var, String str, String str2, ir1 ir1Var2, ir1 ir1Var3, boolean z2, boolean z3, boolean z4, q06 q06Var) {
        ir1Var.getClass();
        v85Var.getClass();
        str.getClass();
        str2.getClass();
        ir1Var2.getClass();
        ir1Var3.getClass();
        q06Var.getClass();
        this.f6373a = z;
        this.f6374b = ir1Var;
        this.f6375c = v85Var;
        this.f6376d = str;
        this.f6377e = str2;
        this.f6378f = ir1Var2;
        this.f6379g = ir1Var3;
        this.f6380h = z2;
        this.f6381i = z3;
        this.f6382j = z4;
        this.f6383k = q06Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h56)) {
            return false;
        }
        h56 h56Var = (h56) obj;
        return this.f6373a == h56Var.f6373a && nz1.m7903b(this.f6374b, h56Var.f6374b) && nz1.m7903b(this.f6375c, h56Var.f6375c) && nz1.m7903b(this.f6376d, h56Var.f6376d) && nz1.m7903b(this.f6377e, h56Var.f6377e) && nz1.m7903b(this.f6378f, h56Var.f6378f) && nz1.m7903b(this.f6379g, h56Var.f6379g) && this.f6380h == h56Var.f6380h && this.f6381i == h56Var.f6381i && this.f6382j == h56Var.f6382j && nz1.m7903b(this.f6383k, h56Var.f6383k);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f6373a), this.f6374b, this.f6375c, this.f6376d, this.f6377e, this.f6378f, this.f6379g, Boolean.valueOf(this.f6380h), Boolean.valueOf(this.f6381i), Boolean.valueOf(this.f6382j));
    }

    public final String toString() {
        boolean z = this.f6373a;
        int length = String.valueOf(z).length();
        List list = this.f6374b;
        int length2 = String.valueOf(list).length();
        v85 v85Var = this.f6375c;
        int length3 = String.valueOf(v85Var).length();
        String str = this.f6376d;
        int length4 = String.valueOf(str).length();
        String str2 = this.f6377e;
        int length5 = String.valueOf(str2).length();
        List list2 = this.f6378f;
        int length6 = String.valueOf(list2).length();
        List list3 = this.f6379g;
        int length7 = String.valueOf(list3).length();
        boolean z2 = this.f6380h;
        int length8 = String.valueOf(z2).length();
        boolean z3 = this.f6381i;
        int length9 = String.valueOf(z3).length();
        boolean z4 = this.f6382j;
        int length10 = String.valueOf(z4).length();
        q06 q06Var = this.f6383k;
        StringBuilder sb = new StringBuilder(length + 59 + length2 + 9 + length3 + 10 + length4 + 17 + length5 + 30 + length6 + 30 + length7 + 24 + length8 + 26 + length9 + 20 + length10 + 14 + String.valueOf(q06Var).length() + 1);
        sb.append("SharedStorageInfo(shouldUseSharedStorage=");
        sb.append(z);
        sb.append(", enabledBackings=");
        sb.append(list);
        sb.append(", secret=");
        sb.append(v85Var);
        sb.append(", dirPath=");
        sb.append(str);
        sb.append(", gmsCoreDirPath=");
        sb.append(str2);
        sb.append(", includeStaticConfigPackages=");
        sb.append(list2);
        sb.append(", excludeStaticConfigPackages=");
        sb.append(list3);
        sb.append(", hasStorageInfoFromGms=");
        sb.append(z2);
        sb.append(", allowEmptySnapshotToken=");
        sb.append(z3);
        sb.append(", enableCommitV2Api=");
        sb.append(z4);
        sb.append(", clientFlags=");
        sb.append(q06Var);
        sb.append(")");
        return sb.toString();
    }
}
