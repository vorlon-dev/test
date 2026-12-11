package p000;

import com.music.innertube.models.MusicResponsiveListItemRenderer$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class oq2 {
    public static final MusicResponsiveListItemRenderer$Companion Companion = new MusicResponsiveListItemRenderer$Companion();

    /* JADX INFO: renamed from: i */
    public static final w52[] f12840i;

    /* JADX INFO: renamed from: a */
    public final List f12841a;

    /* JADX INFO: renamed from: b */
    public final List f12842b;

    /* JADX INFO: renamed from: c */
    public final List f12843c;

    /* JADX INFO: renamed from: d */
    public final he4 f12844d;

    /* JADX INFO: renamed from: e */
    public final gj2 f12845e;

    /* JADX INFO: renamed from: f */
    public final nq2 f12846f;

    /* JADX INFO: renamed from: g */
    public final lq2 f12847g;

    /* JADX INFO: renamed from: h */
    public final xr2 f12848h;

    static {
        dn2 dn2Var = new dn2(9);
        i62 i62Var = i62.f6985a;
        f12840i = new w52[]{tx3.m10190r(i62Var, dn2Var), tx3.m10190r(i62Var, new dn2(10)), tx3.m10190r(i62Var, new dn2(11)), null, null, null, null, null};
    }

    public /* synthetic */ oq2(int i, List list, List list2, List list3, he4 he4Var, gj2 gj2Var, nq2 nq2Var, lq2 lq2Var, xr2 xr2Var) {
        if (255 != (i & 255)) {
            u30.m10260U(i, 255, zp2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f12841a = list;
        this.f12842b = list2;
        this.f12843c = list3;
        this.f12844d = he4Var;
        this.f12845e = gj2Var;
        this.f12846f = nq2Var;
        this.f12847g = lq2Var;
        this.f12848h = xr2Var;
    }

    /* JADX INFO: renamed from: a */
    public final String m8556a() {
        kq2 kq2Var;
        jq2 jq2Var;
        iq2 iq2Var;
        xr2 xr2Var;
        String strM11377a;
        lq2 lq2Var = this.f12847g;
        if (lq2Var != null && (kq2Var = lq2Var.f10136a) != null && (jq2Var = kq2Var.f9407a) != null && (iq2Var = jq2Var.f8621a) != null && (xr2Var = iq2Var.f7474a) != null && (strM11377a = xr2Var.m11377a()) != null) {
            return strM11377a;
        }
        xr2 xr2Var2 = this.f12848h;
        if (xr2Var2 != null) {
            return xr2Var2.m11377a();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8557b() {
        C3012xq c3012xq;
        C2970wq c2970wq;
        C2928vq c2928vq;
        C3012xq c3012xq2;
        C2970wq c2970wq2;
        C2928vq c2928vq2;
        String str = null;
        xr2 xr2Var = this.f12848h;
        if (nz1.m7903b((xr2Var == null || (c3012xq2 = xr2Var.f19137c) == null || (c2970wq2 = c3012xq2.f19117d) == null || (c2928vq2 = c2970wq2.f18503a) == null) ? null : c2928vq2.f17817a, "MUSIC_PAGE_TYPE_ALBUM")) {
            return true;
        }
        if (xr2Var != null && (c3012xq = xr2Var.f19137c) != null && (c2970wq = c3012xq.f19117d) != null && (c2928vq = c2970wq.f18503a) != null) {
            str = c2928vq.f17817a;
        }
        return nz1.m7903b(str, "MUSIC_PAGE_TYPE_AUDIOBOOK");
    }

    /* JADX INFO: renamed from: c */
    public final boolean m8558c() {
        C3012xq c3012xq;
        C2970wq c2970wq;
        C2928vq c2928vq;
        C3012xq c3012xq2;
        C2970wq c2970wq2;
        C2928vq c2928vq2;
        String str = null;
        xr2 xr2Var = this.f12848h;
        if (nz1.m7903b((xr2Var == null || (c3012xq2 = xr2Var.f19137c) == null || (c2970wq2 = c3012xq2.f19117d) == null || (c2928vq2 = c2970wq2.f18503a) == null) ? null : c2928vq2.f17817a, "MUSIC_PAGE_TYPE_ARTIST")) {
            return true;
        }
        if (xr2Var != null && (c3012xq = xr2Var.f19137c) != null && (c2970wq = c3012xq.f19117d) != null && (c2928vq = c2970wq.f18503a) != null) {
            str = c2928vq.f17817a;
        }
        return nz1.m7903b(str, "MUSIC_PAGE_TYPE_LIBRARY_ARTIST");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oq2)) {
            return false;
        }
        oq2 oq2Var = (oq2) obj;
        return nz1.m7903b(this.f12841a, oq2Var.f12841a) && nz1.m7903b(this.f12842b, oq2Var.f12842b) && nz1.m7903b(this.f12843c, oq2Var.f12843c) && nz1.m7903b(this.f12844d, oq2Var.f12844d) && nz1.m7903b(this.f12845e, oq2Var.f12845e) && nz1.m7903b(this.f12846f, oq2Var.f12846f) && nz1.m7903b(this.f12847g, oq2Var.f12847g) && nz1.m7903b(this.f12848h, oq2Var.f12848h);
    }

    public final int hashCode() {
        List list = this.f12841a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.f12842b;
        int iM7627c = n32.m7627c(this.f12843c, (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31, 31);
        he4 he4Var = this.f12844d;
        int iHashCode2 = (iM7627c + (he4Var == null ? 0 : he4Var.hashCode())) * 31;
        gj2 gj2Var = this.f12845e;
        int iHashCode3 = (iHashCode2 + (gj2Var == null ? 0 : gj2Var.f5948a.hashCode())) * 31;
        nq2 nq2Var = this.f12846f;
        int iHashCode4 = (iHashCode3 + (nq2Var == null ? 0 : nq2Var.hashCode())) * 31;
        lq2 lq2Var = this.f12847g;
        int iHashCode5 = (iHashCode4 + (lq2Var == null ? 0 : lq2Var.f10136a.hashCode())) * 31;
        xr2 xr2Var = this.f12848h;
        return iHashCode5 + (xr2Var != null ? xr2Var.hashCode() : 0);
    }

    public final String toString() {
        return "MusicResponsiveListItemRenderer(badges=" + this.f12841a + ", fixedColumns=" + this.f12842b + ", flexColumns=" + this.f12843c + ", thumbnail=" + this.f12844d + ", menu=" + this.f12845e + ", playlistItemData=" + this.f12846f + ", overlay=" + this.f12847g + ", navigationEndpoint=" + this.f12848h + ")";
    }
}
