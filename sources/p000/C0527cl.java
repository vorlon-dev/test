package p000;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: cl */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0527cl {

    /* JADX INFO: renamed from: a */
    public final String f2328a;

    /* JADX INFO: renamed from: b */
    public final Integer f2329b;

    /* JADX INFO: renamed from: c */
    public final sr0 f2330c;

    /* JADX INFO: renamed from: d */
    public final long f2331d;

    /* JADX INFO: renamed from: e */
    public final long f2332e;

    /* JADX INFO: renamed from: f */
    public final Map f2333f;

    /* JADX INFO: renamed from: g */
    public final Integer f2334g;

    /* JADX INFO: renamed from: h */
    public final String f2335h;

    /* JADX INFO: renamed from: i */
    public final byte[] f2336i;

    /* JADX INFO: renamed from: j */
    public final byte[] f2337j;

    public C0527cl(String str, Integer num, sr0 sr0Var, long j, long j2, HashMap map, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.f2328a = str;
        this.f2329b = num;
        this.f2330c = sr0Var;
        this.f2331d = j;
        this.f2332e = j2;
        this.f2333f = map;
        this.f2334g = num2;
        this.f2335h = str2;
        this.f2336i = bArr;
        this.f2337j = bArr2;
    }

    /* JADX INFO: renamed from: a */
    public final String m1991a(String str) {
        String str2 = (String) this.f2333f.get(str);
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: renamed from: b */
    public final int m1992b(String str) {
        String str2 = (String) this.f2333f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    /* JADX INFO: renamed from: c */
    public final C0483bl m1993c() {
        C0483bl c0483bl = new C0483bl();
        String str = this.f2328a;
        if (str == null) {
            C0522cg.m1954n("Null transportName");
            return null;
        }
        c0483bl.f1607a = str;
        c0483bl.f1609c = this.f2329b;
        c0483bl.f1610d = this.f2334g;
        c0483bl.f1608b = this.f2335h;
        c0483bl.f1615i = this.f2336i;
        c0483bl.f1616j = this.f2337j;
        sr0 sr0Var = this.f2330c;
        if (sr0Var == null) {
            C0522cg.m1954n("Null encodedPayload");
            return null;
        }
        c0483bl.f1611e = sr0Var;
        c0483bl.f1612f = Long.valueOf(this.f2331d);
        c0483bl.f1613g = Long.valueOf(this.f2332e);
        c0483bl.f1614h = new HashMap(this.f2333f);
        return c0483bl;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0527cl) {
            C0527cl c0527cl = (C0527cl) obj;
            if (this.f2328a.equals(c0527cl.f2328a)) {
                Integer num = c0527cl.f2329b;
                Integer num2 = this.f2329b;
                if (num2 != null ? num2.equals(num) : num == null) {
                    if (this.f2330c.equals(c0527cl.f2330c) && this.f2331d == c0527cl.f2331d && this.f2332e == c0527cl.f2332e && this.f2333f.equals(c0527cl.f2333f)) {
                        Integer num3 = c0527cl.f2334g;
                        Integer num4 = this.f2334g;
                        if (num4 != null ? num4.equals(num3) : num3 == null) {
                            String str = c0527cl.f2335h;
                            String str2 = this.f2335h;
                            if (str2 != null ? str2.equals(str) : str == null) {
                                if (Arrays.equals(this.f2336i, c0527cl.f2336i) && Arrays.equals(this.f2337j, c0527cl.f2337j)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f2328a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f2329b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f2330c.hashCode()) * 1000003;
        long j = this.f2331d;
        int i = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f2332e;
        int iHashCode3 = (((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f2333f.hashCode()) * 1000003;
        Integer num2 = this.f2334g;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f2335h;
        return Arrays.hashCode(this.f2337j) ^ ((((iHashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.f2336i)) * 1000003);
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f2328a + ", code=" + this.f2329b + ", encodedPayload=" + this.f2330c + ", eventMillis=" + this.f2331d + ", uptimeMillis=" + this.f2332e + ", autoMetadata=" + this.f2333f + ", productId=" + this.f2334g + ", pseudonymousId=" + this.f2335h + ", experimentIdsClear=" + Arrays.toString(this.f2336i) + ", experimentIdsEncrypted=" + Arrays.toString(this.f2337j) + "}";
    }
}
