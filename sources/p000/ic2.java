package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ic2 {

    /* JADX INFO: renamed from: a */
    public final kc2 f7123a;

    /* JADX INFO: renamed from: b */
    public final String f7124b;

    /* JADX INFO: renamed from: c */
    public final Map f7125c;

    /* JADX INFO: renamed from: d */
    public final Map f7126d;

    /* JADX INFO: renamed from: e */
    public final Long f7127e;

    public ic2(kc2 kc2Var, String str, Map<String, String> map, Map<String, Boolean> map2, Long l) {
        kc2Var.getClass();
        str.getClass();
        map.getClass();
        map2.getClass();
        this.f7123a = kc2Var;
        this.f7124b = str;
        this.f7125c = map;
        this.f7126d = map2;
        this.f7127e = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ic2)) {
            return false;
        }
        ic2 ic2Var = (ic2) obj;
        return this.f7123a == ic2Var.f7123a && nz1.m7903b(this.f7124b, ic2Var.f7124b) && nz1.m7903b(this.f7125c, ic2Var.f7125c) && nz1.m7903b(this.f7126d, ic2Var.f7126d) && nz1.m7903b(this.f7127e, ic2Var.f7127e);
    }

    public final int hashCode() {
        int iHashCode = (this.f7126d.hashCode() + ((this.f7125c.hashCode() + ba0.m1367f(this.f7123a.hashCode() * 31, 31, this.f7124b)) * 31)) * 31;
        Long l = this.f7127e;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "LogRecord(severity=" + this.f7123a + ", body=" + this.f7124b + ", attributes=" + this.f7125c + ", boolAttributes=" + this.f7126d + ", timestampNanos=" + this.f7127e + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ic2(kc2 kc2Var, String str, Map map, Map map2, Long l, int i, si0 si0Var) {
        int i2 = i & 4;
        nr0 nr0Var = nr0.f11321a;
        this(kc2Var, str, i2 != 0 ? nr0Var : map, (i & 8) != 0 ? nr0Var : map2, (i & 16) != 0 ? null : l);
    }
}
