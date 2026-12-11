package p000;

import java.util.List;

/* JADX INFO: renamed from: pj */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2662pj extends xb0 {

    /* JADX INFO: renamed from: a */
    public final int f13478a;

    /* JADX INFO: renamed from: b */
    public final String f13479b;

    /* JADX INFO: renamed from: c */
    public final int f13480c;

    /* JADX INFO: renamed from: d */
    public final int f13481d;

    /* JADX INFO: renamed from: e */
    public final long f13482e;

    /* JADX INFO: renamed from: f */
    public final long f13483f;

    /* JADX INFO: renamed from: g */
    public final long f13484g;

    /* JADX INFO: renamed from: h */
    public final String f13485h;

    /* JADX INFO: renamed from: i */
    public final List f13486i;

    public C2662pj(int i, String str, int i2, int i3, long j, long j2, long j3, String str2, List list) {
        this.f13478a = i;
        this.f13479b = str;
        this.f13480c = i2;
        this.f13481d = i3;
        this.f13482e = j;
        this.f13483f = j2;
        this.f13484g = j3;
        this.f13485h = str2;
        this.f13486i = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xb0) {
            C2662pj c2662pj = (C2662pj) ((xb0) obj);
            if (this.f13478a == c2662pj.f13478a && this.f13479b.equals(c2662pj.f13479b) && this.f13480c == c2662pj.f13480c && this.f13481d == c2662pj.f13481d && this.f13482e == c2662pj.f13482e && this.f13483f == c2662pj.f13483f && this.f13484g == c2662pj.f13484g) {
                String str = c2662pj.f13485h;
                String str2 = this.f13485h;
                if (str2 != null ? str2.equals(str) : str == null) {
                    List list = c2662pj.f13486i;
                    List list2 = this.f13486i;
                    if (list2 != null ? list2.equals(list) : list == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f13478a ^ 1000003) * 1000003) ^ this.f13479b.hashCode()) * 1000003) ^ this.f13480c) * 1000003) ^ this.f13481d) * 1000003;
        long j = this.f13482e;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f13483f;
        int i2 = (i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        long j3 = this.f13484g;
        int i3 = (i2 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        String str = this.f13485h;
        int iHashCode2 = (i3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f13486i;
        return iHashCode2 ^ (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "ApplicationExitInfo{pid=" + this.f13478a + ", processName=" + this.f13479b + ", reasonCode=" + this.f13480c + ", importance=" + this.f13481d + ", pss=" + this.f13482e + ", rss=" + this.f13483f + ", timestamp=" + this.f13484g + ", traceFile=" + this.f13485h + ", buildIdMappingForArch=" + this.f13486i + "}";
    }
}
