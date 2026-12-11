package p000;

import java.util.ArrayList;

/* JADX INFO: renamed from: ol */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2618ol extends jc2 {

    /* JADX INFO: renamed from: a */
    public final long f12753a;

    /* JADX INFO: renamed from: b */
    public final long f12754b;

    /* JADX INFO: renamed from: c */
    public final C2368jj f12755c;

    /* JADX INFO: renamed from: d */
    public final Integer f12756d;

    /* JADX INFO: renamed from: e */
    public final String f12757e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f12758f;

    public C2618ol(long j, long j2, C2368jj c2368jj, Integer num, String str, ArrayList arrayList) {
        kj3 kj3Var = kj3.f9294a;
        this.f12753a = j;
        this.f12754b = j2;
        this.f12755c = c2368jj;
        this.f12756d = num;
        this.f12757e = str;
        this.f12758f = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jc2)) {
            return false;
        }
        C2618ol c2618ol = (C2618ol) ((jc2) obj);
        if (this.f12753a != c2618ol.f12753a || this.f12754b != c2618ol.f12754b || !this.f12755c.equals(c2618ol.f12755c)) {
            return false;
        }
        Integer num = c2618ol.f12756d;
        Integer num2 = this.f12756d;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        String str = c2618ol.f12757e;
        String str2 = this.f12757e;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (!this.f12758f.equals(c2618ol.f12758f)) {
            return false;
        }
        Object obj2 = kj3.f9294a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        long j = this.f12753a;
        long j2 = this.f12754b;
        int iHashCode = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f12755c.hashCode()) * 1000003;
        Integer num = this.f12756d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f12757e;
        return ((this.f12758f.hashCode() ^ ((iHashCode2 ^ (str != null ? str.hashCode() : 0)) * 1000003)) * 1000003) ^ kj3.f9294a.hashCode();
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f12753a + ", requestUptimeMs=" + this.f12754b + ", clientInfo=" + this.f12755c + ", logSource=" + this.f12756d + ", logSourceName=" + this.f12757e + ", logEvents=" + this.f12758f + ", qosTier=" + kj3.f9294a + "}";
    }
}
