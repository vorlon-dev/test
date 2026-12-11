package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qd3 {
    public static final pd3 Companion = new pd3();

    /* JADX INFO: renamed from: a */
    public final od3 f14094a;

    /* JADX INFO: renamed from: b */
    public final List f14095b;

    /* JADX INFO: renamed from: c */
    public final String f14096c;

    /* JADX INFO: renamed from: d */
    public final String f14097d;

    /* JADX INFO: renamed from: e */
    public final List f14098e;

    public qd3(od3 od3Var, List list, String str, String str2, List list2) {
        this.f14094a = od3Var;
        this.f14095b = list;
        this.f14096c = str;
        this.f14097d = str2;
        this.f14098e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qd3)) {
            return false;
        }
        qd3 qd3Var = (qd3) obj;
        return this.f14094a.equals(qd3Var.f14094a) && this.f14095b.equals(qd3Var.f14095b) && nz1.m7903b(this.f14096c, qd3Var.f14096c) && nz1.m7903b(this.f14097d, qd3Var.f14097d) && nz1.m7903b(this.f14098e, qd3Var.f14098e);
    }

    public final int hashCode() {
        int iM7627c = n32.m7627c(this.f14095b, this.f14094a.hashCode() * 31, 31);
        String str = this.f14096c;
        int iHashCode = (iM7627c + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f14097d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.f14098e;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaylistPage(playlist=");
        sb.append(this.f14094a);
        sb.append(", songs=");
        sb.append(this.f14095b);
        sb.append(", songsContinuation=");
        ba0.m1356B(sb, this.f14096c, ", continuation=", this.f14097d, ", related=");
        sb.append(this.f14098e);
        sb.append(")");
        return sb.toString();
    }
}
