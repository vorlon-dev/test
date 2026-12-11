package p000;

import com.music.innertube.models.MusicTwoRowItemRenderer$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class uq2 {
    public static final MusicTwoRowItemRenderer$Companion Companion = new MusicTwoRowItemRenderer$Companion();

    /* JADX INFO: renamed from: h */
    public static final w52[] f17120h = {null, null, tx3.m10190r(i62.f6985a, new dn2(14)), null, null, null, null};

    /* JADX INFO: renamed from: a */
    public final wr3 f17121a;

    /* JADX INFO: renamed from: b */
    public final wr3 f17122b;

    /* JADX INFO: renamed from: c */
    public final List f17123c;

    /* JADX INFO: renamed from: d */
    public final gj2 f17124d;

    /* JADX INFO: renamed from: e */
    public final he4 f17125e;

    /* JADX INFO: renamed from: f */
    public final xr2 f17126f;

    /* JADX INFO: renamed from: g */
    public final lq2 f17127g;

    public /* synthetic */ uq2(int i, wr3 wr3Var, wr3 wr3Var2, List list, gj2 gj2Var, he4 he4Var, xr2 xr2Var, lq2 lq2Var) {
        if (127 != (i & 127)) {
            u30.m10260U(i, 127, tq2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f17121a = wr3Var;
        this.f17122b = wr3Var2;
        this.f17123c = list;
        this.f17124d = gj2Var;
        this.f17125e = he4Var;
        this.f17126f = xr2Var;
        this.f17127g = lq2Var;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m10418a() {
        C2970wq c2970wq;
        C2928vq c2928vq;
        C2970wq c2970wq2;
        C2928vq c2928vq2;
        xr2 xr2Var = this.f17126f;
        C3012xq c3012xq = xr2Var.f19137c;
        String str = null;
        if (nz1.m7903b((c3012xq == null || (c2970wq2 = c3012xq.f19117d) == null || (c2928vq2 = c2970wq2.f18503a) == null) ? null : c2928vq2.f17817a, "MUSIC_PAGE_TYPE_ALBUM")) {
            return true;
        }
        C3012xq c3012xq2 = xr2Var.f19137c;
        if (c3012xq2 != null && (c2970wq = c3012xq2.f19117d) != null && (c2928vq = c2970wq.f18503a) != null) {
            str = c2928vq.f17817a;
        }
        return nz1.m7903b(str, "MUSIC_PAGE_TYPE_AUDIOBOOK");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uq2)) {
            return false;
        }
        uq2 uq2Var = (uq2) obj;
        return nz1.m7903b(this.f17121a, uq2Var.f17121a) && nz1.m7903b(this.f17122b, uq2Var.f17122b) && nz1.m7903b(this.f17123c, uq2Var.f17123c) && nz1.m7903b(this.f17124d, uq2Var.f17124d) && nz1.m7903b(this.f17125e, uq2Var.f17125e) && nz1.m7903b(this.f17126f, uq2Var.f17126f) && nz1.m7903b(this.f17127g, uq2Var.f17127g);
    }

    public final int hashCode() {
        int iHashCode = this.f17121a.hashCode() * 31;
        wr3 wr3Var = this.f17122b;
        int iHashCode2 = (iHashCode + (wr3Var == null ? 0 : wr3Var.hashCode())) * 31;
        List list = this.f17123c;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        gj2 gj2Var = this.f17124d;
        int iHashCode4 = (this.f17126f.hashCode() + ((this.f17125e.hashCode() + ((iHashCode3 + (gj2Var == null ? 0 : gj2Var.f5948a.hashCode())) * 31)) * 31)) * 31;
        lq2 lq2Var = this.f17127g;
        return iHashCode4 + (lq2Var != null ? lq2Var.f10136a.hashCode() : 0);
    }

    public final String toString() {
        return "MusicTwoRowItemRenderer(title=" + this.f17121a + ", subtitle=" + this.f17122b + ", subtitleBadges=" + this.f17123c + ", menu=" + this.f17124d + ", thumbnailRenderer=" + this.f17125e + ", navigationEndpoint=" + this.f17126f + ", thumbnailOverlay=" + this.f17127g + ")";
    }
}
