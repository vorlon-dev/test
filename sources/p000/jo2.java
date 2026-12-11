package p000;

import com.music.innertube.models.MusicCarouselShelfRenderer$Content$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class jo2 {
    public static final MusicCarouselShelfRenderer$Content$Companion Companion = new MusicCarouselShelfRenderer$Content$Companion();

    /* JADX INFO: renamed from: a */
    public final uq2 f8588a;

    /* JADX INFO: renamed from: b */
    public final oq2 f8589b;

    /* JADX INFO: renamed from: c */
    public final gp2 f8590c;

    public /* synthetic */ jo2(int i, uq2 uq2Var, oq2 oq2Var, gp2 gp2Var) {
        if (7 != (i & 7)) {
            u30.m10260U(i, 7, io2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f8588a = uq2Var;
        this.f8589b = oq2Var;
        this.f8590c = gp2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jo2)) {
            return false;
        }
        jo2 jo2Var = (jo2) obj;
        return nz1.m7903b(this.f8588a, jo2Var.f8588a) && nz1.m7903b(this.f8589b, jo2Var.f8589b) && nz1.m7903b(this.f8590c, jo2Var.f8590c);
    }

    public final int hashCode() {
        uq2 uq2Var = this.f8588a;
        int iHashCode = (uq2Var == null ? 0 : uq2Var.hashCode()) * 31;
        oq2 oq2Var = this.f8589b;
        int iHashCode2 = (iHashCode + (oq2Var == null ? 0 : oq2Var.hashCode())) * 31;
        gp2 gp2Var = this.f8590c;
        return iHashCode2 + (gp2Var != null ? gp2Var.hashCode() : 0);
    }

    public final String toString() {
        return "Content(musicTwoRowItemRenderer=" + this.f8588a + ", musicResponsiveListItemRenderer=" + this.f8589b + ", musicNavigationButtonRenderer=" + this.f8590c + ")";
    }
}
