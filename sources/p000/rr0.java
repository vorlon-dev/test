package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rr0 {

    /* JADX INFO: renamed from: a */
    public final kc2 f14955a;

    /* JADX INFO: renamed from: b */
    public final String f14956b;

    /* JADX INFO: renamed from: c */
    public final Map f14957c;

    /* JADX INFO: renamed from: d */
    public final long f14958d;

    /* JADX INFO: renamed from: e */
    public final Map f14959e;

    public rr0(kc2 kc2Var, String str, Map<String, String> map, long j, Map<String, Boolean> map2) {
        kc2Var.getClass();
        str.getClass();
        map.getClass();
        map2.getClass();
        this.f14955a = kc2Var;
        this.f14956b = str;
        this.f14957c = map;
        this.f14958d = j;
        this.f14959e = map2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rr0)) {
            return false;
        }
        rr0 rr0Var = (rr0) obj;
        return this.f14955a == rr0Var.f14955a && nz1.m7903b(this.f14956b, rr0Var.f14956b) && nz1.m7903b(this.f14957c, rr0Var.f14957c) && this.f14958d == rr0Var.f14958d && nz1.m7903b(this.f14959e, rr0Var.f14959e);
    }

    public final int hashCode() {
        return this.f14959e.hashCode() + ((Long.hashCode(this.f14958d) + ((this.f14957c.hashCode() + ba0.m1367f(this.f14955a.hashCode() * 31, 31, this.f14956b)) * 31)) * 31);
    }

    public final String toString() {
        return "EncodableRecord(severity=" + this.f14955a + ", body=" + this.f14956b + ", attributes=" + this.f14957c + ", timeUnixNanos=" + this.f14958d + ", boolAttributes=" + this.f14959e + ')';
    }

    public /* synthetic */ rr0(kc2 kc2Var, String str, Map map, long j, Map map2, int i, si0 si0Var) {
        this(kc2Var, str, map, j, (i & 16) != 0 ? nr0.f11321a : map2);
    }
}
