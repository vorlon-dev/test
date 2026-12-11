package p000;

import com.music.innertube.models.response.BrowseResponse$Header$MusicImmersiveHeaderRenderer$Companion;

/* JADX INFO: renamed from: tr */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2844tr {
    public static final BrowseResponse$Header$MusicImmersiveHeaderRenderer$Companion Companion = new BrowseResponse$Header$MusicImmersiveHeaderRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final wr3 f16451a;

    /* JADX INFO: renamed from: b */
    public final wr3 f16452b;

    /* JADX INFO: renamed from: c */
    public final he4 f16453c;

    /* JADX INFO: renamed from: d */
    public final C2672pt f16454d;

    /* JADX INFO: renamed from: e */
    public final C2672pt f16455e;

    /* JADX INFO: renamed from: f */
    public final t84 f16456f;

    /* JADX INFO: renamed from: g */
    public final gj2 f16457g;

    /* JADX INFO: renamed from: h */
    public final C2804sr f16458h;

    /* JADX INFO: renamed from: i */
    public final wr3 f16459i;

    public /* synthetic */ C2844tr(int i, wr3 wr3Var, wr3 wr3Var2, he4 he4Var, C2672pt c2672pt, C2672pt c2672pt2, t84 t84Var, gj2 gj2Var, C2804sr c2804sr, wr3 wr3Var3) {
        if (255 != (i & 255)) {
            u30.m10260U(i, 255, C2625or.INSTANCE.getDescriptor());
            throw null;
        }
        this.f16451a = wr3Var;
        this.f16452b = wr3Var2;
        this.f16453c = he4Var;
        this.f16454d = c2672pt;
        this.f16455e = c2672pt2;
        this.f16456f = t84Var;
        this.f16457g = gj2Var;
        this.f16458h = c2804sr;
        if ((i & 256) == 0) {
            this.f16459i = null;
        } else {
            this.f16459i = wr3Var3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2844tr)) {
            return false;
        }
        C2844tr c2844tr = (C2844tr) obj;
        return nz1.m7903b(this.f16451a, c2844tr.f16451a) && nz1.m7903b(this.f16452b, c2844tr.f16452b) && nz1.m7903b(this.f16453c, c2844tr.f16453c) && nz1.m7903b(this.f16454d, c2844tr.f16454d) && nz1.m7903b(this.f16455e, c2844tr.f16455e) && nz1.m7903b(this.f16456f, c2844tr.f16456f) && nz1.m7903b(this.f16457g, c2844tr.f16457g) && nz1.m7903b(this.f16458h, c2844tr.f16458h) && nz1.m7903b(this.f16459i, c2844tr.f16459i);
    }

    public final int hashCode() {
        int iHashCode = this.f16451a.hashCode() * 31;
        wr3 wr3Var = this.f16452b;
        int iHashCode2 = (iHashCode + (wr3Var == null ? 0 : wr3Var.hashCode())) * 31;
        he4 he4Var = this.f16453c;
        int iHashCode3 = (iHashCode2 + (he4Var == null ? 0 : he4Var.hashCode())) * 31;
        C2672pt c2672pt = this.f16454d;
        int iHashCode4 = (iHashCode3 + (c2672pt == null ? 0 : c2672pt.f13659a.hashCode())) * 31;
        C2672pt c2672pt2 = this.f16455e;
        int iHashCode5 = (iHashCode4 + (c2672pt2 == null ? 0 : c2672pt2.f13659a.hashCode())) * 31;
        t84 t84Var = this.f16456f;
        int iHashCode6 = (this.f16457g.f5948a.hashCode() + ((iHashCode5 + (t84Var == null ? 0 : t84Var.f15947a.hashCode())) * 31)) * 31;
        C2804sr c2804sr = this.f16458h;
        int iHashCode7 = (iHashCode6 + (c2804sr == null ? 0 : c2804sr.hashCode())) * 31;
        wr3 wr3Var2 = this.f16459i;
        return iHashCode7 + (wr3Var2 != null ? wr3Var2.hashCode() : 0);
    }

    public final String toString() {
        return "MusicImmersiveHeaderRenderer(title=" + this.f16451a + ", description=" + this.f16452b + ", thumbnail=" + this.f16453c + ", playButton=" + this.f16454d + ", startRadioButton=" + this.f16455e + ", subscriptionButton=" + this.f16456f + ", menu=" + this.f16457g + ", subscriptionButton2=" + this.f16458h + ", monthlyListenerCount=" + this.f16459i + ")";
    }
}
