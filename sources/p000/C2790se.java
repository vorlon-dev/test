package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: se */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2790se {
    public static final C2742re Companion = new C2742re();

    /* JADX INFO: renamed from: a */
    public final C2700qe f15387a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f15388b;

    /* JADX INFO: renamed from: c */
    public final String f15389c;

    /* JADX INFO: renamed from: d */
    public final String f15390d;

    /* JADX INFO: renamed from: e */
    public final String f15391e;

    /* JADX INFO: renamed from: f */
    public final List f15392f;

    public C2790se(C2700qe c2700qe, ArrayList arrayList, String str, String str2, String str3, ArrayList arrayList2) {
        this.f15387a = c2700qe;
        this.f15388b = arrayList;
        this.f15389c = str;
        this.f15390d = str2;
        this.f15391e = str3;
        this.f15392f = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2790se)) {
            return false;
        }
        C2790se c2790se = (C2790se) obj;
        return this.f15387a.equals(c2790se.f15387a) && this.f15388b.equals(c2790se.f15388b) && nz1.m7903b(this.f15389c, c2790se.f15389c) && nz1.m7903b(this.f15390d, c2790se.f15390d) && nz1.m7903b(this.f15391e, c2790se.f15391e) && nz1.m7903b(this.f15392f, c2790se.f15392f);
    }

    public final int hashCode() {
        int iHashCode = (this.f15388b.hashCode() + (this.f15387a.hashCode() * 31)) * 31;
        String str = this.f15389c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f15390d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f15391e;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List list = this.f15392f;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArtistPage(artist=");
        sb.append(this.f15387a);
        sb.append(", sections=");
        sb.append(this.f15388b);
        sb.append(", description=");
        ba0.m1356B(sb, this.f15389c, ", subscriberCountText=", this.f15390d, ", monthlyListenerCount=");
        sb.append(this.f15391e);
        sb.append(", descriptionRuns=");
        sb.append(this.f15392f);
        sb.append(")");
        return sb.toString();
    }
}
