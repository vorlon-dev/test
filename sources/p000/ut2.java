package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ut2 {

    /* JADX INFO: renamed from: a */
    public final String f17190a;

    /* JADX INFO: renamed from: b */
    public final List f17191b;

    /* JADX INFO: renamed from: c */
    public final Integer f17192c;

    /* JADX INFO: renamed from: d */
    public final C3012xq f17193d;

    /* JADX INFO: renamed from: e */
    public final C3012xq f17194e;

    /* JADX INFO: renamed from: f */
    public final String f17195f;

    /* JADX INFO: renamed from: g */
    public final fu4 f17196g;

    public ut2(String str, List list, Integer num, C3012xq c3012xq, C3012xq c3012xq2, String str2, fu4 fu4Var) {
        fu4Var.getClass();
        this.f17190a = str;
        this.f17191b = list;
        this.f17192c = num;
        this.f17193d = c3012xq;
        this.f17194e = c3012xq2;
        this.f17195f = str2;
        this.f17196g = fu4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ut2)) {
            return false;
        }
        ut2 ut2Var = (ut2) obj;
        return nz1.m7903b(this.f17190a, ut2Var.f17190a) && this.f17191b.equals(ut2Var.f17191b) && nz1.m7903b(this.f17192c, ut2Var.f17192c) && nz1.m7903b(this.f17193d, ut2Var.f17193d) && nz1.m7903b(this.f17194e, ut2Var.f17194e) && nz1.m7903b(this.f17195f, ut2Var.f17195f) && nz1.m7903b(this.f17196g, ut2Var.f17196g);
    }

    public final int hashCode() {
        String str = this.f17190a;
        int iM7627c = n32.m7627c(this.f17191b, (str == null ? 0 : str.hashCode()) * 31, 31);
        Integer num = this.f17192c;
        int iHashCode = (iM7627c + (num == null ? 0 : num.hashCode())) * 31;
        C3012xq c3012xq = this.f17193d;
        int iHashCode2 = (iHashCode + (c3012xq == null ? 0 : c3012xq.hashCode())) * 31;
        C3012xq c3012xq2 = this.f17194e;
        int iHashCode3 = (iHashCode2 + (c3012xq2 == null ? 0 : c3012xq2.hashCode())) * 31;
        String str2 = this.f17195f;
        return this.f17196g.hashCode() + ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "NextResult(title=" + this.f17190a + ", items=" + this.f17191b + ", currentIndex=" + this.f17192c + ", lyricsEndpoint=" + this.f17193d + ", relatedEndpoint=" + this.f17194e + ", continuation=" + this.f17195f + ", endpoint=" + this.f17196g + ")";
    }
}
