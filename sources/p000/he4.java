package p000;

import com.music.innertube.models.ThumbnailRenderer$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class he4 {
    public static final ThumbnailRenderer$Companion Companion = new ThumbnailRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final ge4 f6576a;

    /* JADX INFO: renamed from: b */
    public final ee4 f6577b;

    /* JADX INFO: renamed from: c */
    public final ge4 f6578c;

    public /* synthetic */ he4(int i, ge4 ge4Var, ee4 ee4Var, ge4 ge4Var2) {
        if (7 != (i & 7)) {
            u30.m10260U(i, 7, ce4.INSTANCE.getDescriptor());
            throw null;
        }
        this.f6576a = ge4Var;
        this.f6577b = ee4Var;
        this.f6578c = ge4Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof he4)) {
            return false;
        }
        he4 he4Var = (he4) obj;
        return nz1.m7903b(this.f6576a, he4Var.f6576a) && nz1.m7903b(this.f6577b, he4Var.f6577b) && nz1.m7903b(this.f6578c, he4Var.f6578c);
    }

    public final int hashCode() {
        ge4 ge4Var = this.f6576a;
        int iHashCode = (ge4Var == null ? 0 : ge4Var.hashCode()) * 31;
        ee4 ee4Var = this.f6577b;
        int iHashCode2 = (iHashCode + (ee4Var == null ? 0 : ee4Var.hashCode())) * 31;
        ge4 ge4Var2 = this.f6578c;
        return iHashCode2 + (ge4Var2 != null ? ge4Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ThumbnailRenderer(musicThumbnailRenderer=" + this.f6576a + ", musicAnimatedThumbnailRenderer=" + this.f6577b + ", croppedSquareThumbnailRenderer=" + this.f6578c + ")";
    }
}
