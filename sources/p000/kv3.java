package p000;

import com.music.innertube.models.SectionListRenderer$Content$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class kv3 {
    public static final SectionListRenderer$Content$Companion Companion = new SectionListRenderer$Content$Companion();

    /* JADX INFO: renamed from: a */
    public final oo2 f9483a;

    /* JADX INFO: renamed from: b */
    public final sq2 f9484b;

    /* JADX INFO: renamed from: c */
    public final go2 f9485c;

    /* JADX INFO: renamed from: d */
    public final kp2 f9486d;

    /* JADX INFO: renamed from: e */
    public final qo2 f9487e;

    /* JADX INFO: renamed from: f */
    public final yp2 f9488f;

    /* JADX INFO: renamed from: g */
    public final yo2 f9489g;

    /* JADX INFO: renamed from: h */
    public final ef1 f9490h;

    /* JADX INFO: renamed from: i */
    public final m02 f9491i;

    public /* synthetic */ kv3(int i, oo2 oo2Var, sq2 sq2Var, go2 go2Var, kp2 kp2Var, qo2 qo2Var, yp2 yp2Var, yo2 yo2Var, ef1 ef1Var, m02 m02Var) {
        if (511 != (i & 511)) {
            u30.m10260U(i, 511, jv3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f9483a = oo2Var;
        this.f9484b = sq2Var;
        this.f9485c = go2Var;
        this.f9486d = kp2Var;
        this.f9487e = qo2Var;
        this.f9488f = yp2Var;
        this.f9489g = yo2Var;
        this.f9490h = ef1Var;
        this.f9491i = m02Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kv3)) {
            return false;
        }
        kv3 kv3Var = (kv3) obj;
        return nz1.m7903b(this.f9483a, kv3Var.f9483a) && nz1.m7903b(this.f9484b, kv3Var.f9484b) && nz1.m7903b(this.f9485c, kv3Var.f9485c) && nz1.m7903b(this.f9486d, kv3Var.f9486d) && nz1.m7903b(this.f9487e, kv3Var.f9487e) && nz1.m7903b(this.f9488f, kv3Var.f9488f) && nz1.m7903b(this.f9489g, kv3Var.f9489g) && nz1.m7903b(this.f9490h, kv3Var.f9490h) && nz1.m7903b(this.f9491i, kv3Var.f9491i);
    }

    public final int hashCode() {
        oo2 oo2Var = this.f9483a;
        int iHashCode = (oo2Var == null ? 0 : oo2Var.hashCode()) * 31;
        sq2 sq2Var = this.f9484b;
        int iHashCode2 = (iHashCode + (sq2Var == null ? 0 : sq2Var.hashCode())) * 31;
        go2 go2Var = this.f9485c;
        int iHashCode3 = (iHashCode2 + (go2Var == null ? 0 : go2Var.hashCode())) * 31;
        kp2 kp2Var = this.f9486d;
        int iHashCode4 = (iHashCode3 + (kp2Var == null ? 0 : kp2Var.hashCode())) * 31;
        qo2 qo2Var = this.f9487e;
        int iHashCode5 = (iHashCode4 + (qo2Var == null ? 0 : qo2Var.hashCode())) * 31;
        yp2 yp2Var = this.f9488f;
        int iHashCode6 = (iHashCode5 + (yp2Var == null ? 0 : yp2Var.hashCode())) * 31;
        yo2 yo2Var = this.f9489g;
        int iHashCode7 = (iHashCode6 + (yo2Var == null ? 0 : yo2Var.hashCode())) * 31;
        ef1 ef1Var = this.f9490h;
        int iHashCode8 = (iHashCode7 + (ef1Var == null ? 0 : ef1Var.hashCode())) * 31;
        m02 m02Var = this.f9491i;
        return iHashCode8 + (m02Var != null ? m02Var.hashCode() : 0);
    }

    public final String toString() {
        return "Content(musicCarouselShelfRenderer=" + this.f9483a + ", musicShelfRenderer=" + this.f9484b + ", musicCardShelfRenderer=" + this.f9485c + ", musicPlaylistShelfRenderer=" + this.f9486d + ", musicDescriptionShelfRenderer=" + this.f9487e + ", musicResponsiveHeaderRenderer=" + this.f9488f + ", musicEditablePlaylistDetailHeaderRenderer=" + this.f9489g + ", gridRenderer=" + this.f9490h + ", itemSectionRenderer=" + this.f9491i + ")";
    }
}
