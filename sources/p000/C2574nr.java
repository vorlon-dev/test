package p000;

import com.music.innertube.models.response.BrowseResponse$Header$MusicHeaderRenderer$Companion;
import java.util.List;

/* JADX INFO: renamed from: nr */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2574nr {
    public static final BrowseResponse$Header$MusicHeaderRenderer$Companion Companion = new BrowseResponse$Header$MusicHeaderRenderer$Companion();

    /* JADX INFO: renamed from: h */
    public static final w52[] f11313h = {tx3.m10190r(i62.f6985a, new C2686q2(14)), null, null, null, null, null, null};

    /* JADX INFO: renamed from: a */
    public final List f11314a;

    /* JADX INFO: renamed from: b */
    public final wr3 f11315b;

    /* JADX INFO: renamed from: c */
    public final C3013xr f11316c;

    /* JADX INFO: renamed from: d */
    public final wr3 f11317d;

    /* JADX INFO: renamed from: e */
    public final wr3 f11318e;

    /* JADX INFO: renamed from: f */
    public final wr3 f11319f;

    /* JADX INFO: renamed from: g */
    public final C3013xr f11320g;

    public /* synthetic */ C2574nr(int i, List list, wr3 wr3Var, C3013xr c3013xr, wr3 wr3Var2, wr3 wr3Var3, wr3 wr3Var4, C3013xr c3013xr2) {
        if (127 != (i & 127)) {
            u30.m10260U(i, 127, C2535mr.INSTANCE.getDescriptor());
            throw null;
        }
        this.f11314a = list;
        this.f11315b = wr3Var;
        this.f11316c = c3013xr;
        this.f11317d = wr3Var2;
        this.f11318e = wr3Var3;
        this.f11319f = wr3Var4;
        this.f11320g = c3013xr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2574nr)) {
            return false;
        }
        C2574nr c2574nr = (C2574nr) obj;
        return nz1.m7903b(this.f11314a, c2574nr.f11314a) && nz1.m7903b(this.f11315b, c2574nr.f11315b) && nz1.m7903b(this.f11316c, c2574nr.f11316c) && nz1.m7903b(this.f11317d, c2574nr.f11317d) && nz1.m7903b(this.f11318e, c2574nr.f11318e) && nz1.m7903b(this.f11319f, c2574nr.f11319f) && nz1.m7903b(this.f11320g, c2574nr.f11320g);
    }

    public final int hashCode() {
        List list = this.f11314a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        wr3 wr3Var = this.f11315b;
        int iHashCode2 = (iHashCode + (wr3Var == null ? 0 : wr3Var.hashCode())) * 31;
        C3013xr c3013xr = this.f11316c;
        int iHashCode3 = (iHashCode2 + (c3013xr == null ? 0 : c3013xr.hashCode())) * 31;
        wr3 wr3Var2 = this.f11317d;
        int iHashCode4 = (iHashCode3 + (wr3Var2 == null ? 0 : wr3Var2.hashCode())) * 31;
        wr3 wr3Var3 = this.f11318e;
        int iHashCode5 = (iHashCode4 + (wr3Var3 == null ? 0 : wr3Var3.hashCode())) * 31;
        wr3 wr3Var4 = this.f11319f;
        int iHashCode6 = (iHashCode5 + (wr3Var4 == null ? 0 : wr3Var4.hashCode())) * 31;
        C3013xr c3013xr2 = this.f11320g;
        return iHashCode6 + (c3013xr2 != null ? c3013xr2.hashCode() : 0);
    }

    public final String toString() {
        return "MusicHeaderRenderer(buttons=" + this.f11314a + ", title=" + this.f11315b + ", thumbnail=" + this.f11316c + ", subtitle=" + this.f11317d + ", secondSubtitle=" + this.f11318e + ", straplineTextOne=" + this.f11319f + ", straplineThumbnail=" + this.f11320g + ")";
    }
}
