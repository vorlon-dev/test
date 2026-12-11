package p000;

import java.util.List;

/* JADX INFO: renamed from: ik */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1573ik extends hc0 {

    /* JADX INFO: renamed from: a */
    public final String f7267a;

    /* JADX INFO: renamed from: b */
    public final String f7268b;

    /* JADX INFO: renamed from: c */
    public final List f7269c;

    /* JADX INFO: renamed from: d */
    public final hc0 f7270d;

    /* JADX INFO: renamed from: e */
    public final int f7271e;

    public C1573ik(String str, String str2, List list, hc0 hc0Var, int i) {
        this.f7267a = str;
        this.f7268b = str2;
        this.f7269c = list;
        this.f7270d = hc0Var;
        this.f7271e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hc0) {
            C1573ik c1573ik = (C1573ik) ((hc0) obj);
            if (this.f7267a.equals(c1573ik.f7267a)) {
                String str = c1573ik.f7268b;
                String str2 = this.f7268b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.f7269c.equals(c1573ik.f7269c)) {
                        hc0 hc0Var = c1573ik.f7270d;
                        hc0 hc0Var2 = this.f7270d;
                        if (hc0Var2 != null ? hc0Var2.equals(hc0Var) : hc0Var == null) {
                            if (this.f7271e == c1573ik.f7271e) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f7267a.hashCode() ^ 1000003) * 1000003;
        String str = this.f7268b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f7269c.hashCode()) * 1000003;
        hc0 hc0Var = this.f7270d;
        return this.f7271e ^ ((iHashCode2 ^ (hc0Var != null ? hc0Var.hashCode() : 0)) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Exception{type=");
        sb.append(this.f7267a);
        sb.append(", reason=");
        sb.append(this.f7268b);
        sb.append(", frames=");
        sb.append(this.f7269c);
        sb.append(", causedBy=");
        sb.append(this.f7270d);
        sb.append(", overflowCount=");
        return n32.m7630f(this.f7271e, "}", sb);
    }
}
