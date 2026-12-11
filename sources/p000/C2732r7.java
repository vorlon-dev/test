package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: r7 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2732r7 extends hy4 {

    /* JADX INFO: renamed from: a */
    public final String f14623a;

    /* JADX INFO: renamed from: b */
    public final String f14624b;

    /* JADX INFO: renamed from: c */
    public final String f14625c;

    /* JADX INFO: renamed from: d */
    public final String f14626d;

    /* JADX INFO: renamed from: e */
    public final List f14627e;

    /* JADX INFO: renamed from: f */
    public final Integer f14628f;

    /* JADX INFO: renamed from: g */
    public final String f14629g;

    /* JADX INFO: renamed from: h */
    public final boolean f14630h;

    public C2732r7(String str, String str2, String str3, ArrayList arrayList, Integer num, String str4, boolean z) {
        str.getClass();
        str2.getClass();
        str.getClass();
        str3.getClass();
        this.f14623a = str;
        this.f14624b = str2;
        this.f14625c = str;
        this.f14626d = str3;
        this.f14627e = arrayList;
        this.f14628f = num;
        this.f14629g = str4;
        this.f14630h = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2732r7)) {
            return false;
        }
        C2732r7 c2732r7 = (C2732r7) obj;
        return nz1.m7903b(this.f14623a, c2732r7.f14623a) && nz1.m7903b(this.f14624b, c2732r7.f14624b) && this.f14625c.equals(c2732r7.f14625c) && nz1.m7903b(this.f14626d, c2732r7.f14626d) && nz1.m7903b(this.f14627e, c2732r7.f14627e) && nz1.m7903b(this.f14628f, c2732r7.f14628f) && this.f14629g.equals(c2732r7.f14629g) && this.f14630h == c2732r7.f14630h;
    }

    public final int hashCode() {
        int iM1367f = ba0.m1367f(ba0.m1367f(ba0.m1367f(this.f14623a.hashCode() * 31, 31, this.f14624b), 31, this.f14625c), 31, this.f14626d);
        List list = this.f14627e;
        int iHashCode = (iM1367f + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.f14628f;
        return n32.m7626b(ba0.m1367f((iHashCode + (num != null ? num.hashCode() : 0)) * 31, 31, this.f14629g), 31, this.f14630h);
    }

    public final String toString() {
        StringBuilder sbM10666s = vc4.m10666s("AlbumItem(browseId=", this.f14623a, ", playlistId=", this.f14624b, ", id=");
        ba0.m1356B(sbM10666s, this.f14625c, ", title=", this.f14626d, ", artists=");
        sbM10666s.append(this.f14627e);
        sbM10666s.append(", year=");
        sbM10666s.append(this.f14628f);
        sbM10666s.append(", thumbnail=");
        sbM10666s.append(this.f14629g);
        sbM10666s.append(", explicit=");
        sbM10666s.append(this.f14630h);
        sbM10666s.append(", description=null)");
        return sbM10666s.toString();
    }
}
