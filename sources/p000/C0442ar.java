package p000;

import com.music.innertube.models.response.BrowseResponse$Contents$Companion;

/* JADX INFO: renamed from: ar */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C0442ar {
    public static final BrowseResponse$Contents$Companion Companion = new BrowseResponse$Contents$Companion();

    /* JADX INFO: renamed from: a */
    public final hc4 f1061a;

    /* JADX INFO: renamed from: b */
    public final tv3 f1062b;

    /* JADX INFO: renamed from: c */
    public final C2536ms f1063c;

    public /* synthetic */ C0442ar(int i, hc4 hc4Var, tv3 tv3Var, C2536ms c2536ms) {
        if (7 != (i & 7)) {
            u30.m10260U(i, 7, C3103zq.INSTANCE.getDescriptor());
            throw null;
        }
        this.f1061a = hc4Var;
        this.f1062b = tv3Var;
        this.f1063c = c2536ms;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0442ar)) {
            return false;
        }
        C0442ar c0442ar = (C0442ar) obj;
        return nz1.m7903b(this.f1061a, c0442ar.f1061a) && nz1.m7903b(this.f1062b, c0442ar.f1062b) && nz1.m7903b(this.f1063c, c0442ar.f1063c);
    }

    public final int hashCode() {
        hc4 hc4Var = this.f1061a;
        int iHashCode = (hc4Var == null ? 0 : hc4Var.f6501a.hashCode()) * 31;
        tv3 tv3Var = this.f1062b;
        int iHashCode2 = (iHashCode + (tv3Var == null ? 0 : tv3Var.hashCode())) * 31;
        C2536ms c2536ms = this.f1063c;
        return iHashCode2 + (c2536ms != null ? c2536ms.hashCode() : 0);
    }

    public final String toString() {
        return "Contents(singleColumnBrowseResultsRenderer=" + this.f1061a + ", sectionListRenderer=" + this.f1062b + ", twoColumnBrowseResultsRenderer=" + this.f1063c + ")";
    }
}
