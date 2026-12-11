package p000;

import com.music.innertube.models.PlaylistPanelVideoRenderer$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class wd3 {
    public static final PlaylistPanelVideoRenderer$Companion Companion = new PlaylistPanelVideoRenderer$Companion();

    /* JADX INFO: renamed from: m */
    public static final w52[] f18243m = {null, null, null, null, tx3.m10190r(i62.f6985a, new dn2(28)), null, null, null, null, null, null, null};

    /* JADX INFO: renamed from: a */
    public final wr3 f18244a;

    /* JADX INFO: renamed from: b */
    public final wr3 f18245b;

    /* JADX INFO: renamed from: c */
    public final wr3 f18246c;

    /* JADX INFO: renamed from: d */
    public final wr3 f18247d;

    /* JADX INFO: renamed from: e */
    public final List f18248e;

    /* JADX INFO: renamed from: f */
    public final String f18249f;

    /* JADX INFO: renamed from: g */
    public final String f18250g;

    /* JADX INFO: renamed from: h */
    public final boolean f18251h;

    /* JADX INFO: renamed from: i */
    public final je4 f18252i;

    /* JADX INFO: renamed from: j */
    public final wr3 f18253j;

    /* JADX INFO: renamed from: k */
    public final gj2 f18254k;

    /* JADX INFO: renamed from: l */
    public final xr2 f18255l;

    public /* synthetic */ wd3(int i, wr3 wr3Var, wr3 wr3Var2, wr3 wr3Var3, wr3 wr3Var4, List list, String str, String str2, boolean z, je4 je4Var, wr3 wr3Var5, gj2 gj2Var, xr2 xr2Var) {
        if (4095 != (i & 4095)) {
            u30.m10260U(i, 4095, vd3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f18244a = wr3Var;
        this.f18245b = wr3Var2;
        this.f18246c = wr3Var3;
        this.f18247d = wr3Var4;
        this.f18248e = list;
        this.f18249f = str;
        this.f18250g = str2;
        this.f18251h = z;
        this.f18252i = je4Var;
        this.f18253j = wr3Var5;
        this.f18254k = gj2Var;
        this.f18255l = xr2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wd3)) {
            return false;
        }
        wd3 wd3Var = (wd3) obj;
        return nz1.m7903b(this.f18244a, wd3Var.f18244a) && nz1.m7903b(this.f18245b, wd3Var.f18245b) && nz1.m7903b(this.f18246c, wd3Var.f18246c) && nz1.m7903b(this.f18247d, wd3Var.f18247d) && nz1.m7903b(this.f18248e, wd3Var.f18248e) && nz1.m7903b(this.f18249f, wd3Var.f18249f) && nz1.m7903b(this.f18250g, wd3Var.f18250g) && this.f18251h == wd3Var.f18251h && nz1.m7903b(this.f18252i, wd3Var.f18252i) && nz1.m7903b(this.f18253j, wd3Var.f18253j) && nz1.m7903b(this.f18254k, wd3Var.f18254k) && nz1.m7903b(this.f18255l, wd3Var.f18255l);
    }

    public final int hashCode() {
        wr3 wr3Var = this.f18244a;
        int iHashCode = (wr3Var == null ? 0 : wr3Var.hashCode()) * 31;
        wr3 wr3Var2 = this.f18245b;
        int iHashCode2 = (iHashCode + (wr3Var2 == null ? 0 : wr3Var2.hashCode())) * 31;
        wr3 wr3Var3 = this.f18246c;
        int iHashCode3 = (iHashCode2 + (wr3Var3 == null ? 0 : wr3Var3.hashCode())) * 31;
        wr3 wr3Var4 = this.f18247d;
        int iHashCode4 = (iHashCode3 + (wr3Var4 == null ? 0 : wr3Var4.hashCode())) * 31;
        List list = this.f18248e;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.f18249f;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f18250g;
        int iM7627c = n32.m7627c(this.f18252i.f8379a, n32.m7626b((iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f18251h), 31);
        wr3 wr3Var5 = this.f18253j;
        int iHashCode7 = (iM7627c + (wr3Var5 == null ? 0 : wr3Var5.hashCode())) * 31;
        gj2 gj2Var = this.f18254k;
        return this.f18255l.hashCode() + ((iHashCode7 + (gj2Var != null ? gj2Var.f5948a.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "PlaylistPanelVideoRenderer(title=" + this.f18244a + ", lengthText=" + this.f18245b + ", longBylineText=" + this.f18246c + ", shortBylineText=" + this.f18247d + ", badges=" + this.f18248e + ", videoId=" + this.f18249f + ", playlistSetVideoId=" + this.f18250g + ", selected=" + this.f18251h + ", thumbnail=" + this.f18252i + ", unplayableText=" + this.f18253j + ", menu=" + this.f18254k + ", navigationEndpoint=" + this.f18255l + ")";
    }
}
