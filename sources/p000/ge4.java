package p000;

import com.music.innertube.models.ThumbnailRenderer$MusicThumbnailRenderer$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class ge4 {
    public static final ThumbnailRenderer$MusicThumbnailRenderer$Companion Companion = new ThumbnailRenderer$MusicThumbnailRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final je4 f5831a;

    /* JADX INFO: renamed from: b */
    public final String f5832b;

    /* JADX INFO: renamed from: c */
    public final String f5833c;

    public /* synthetic */ ge4(int i, je4 je4Var, String str, String str2) {
        if (7 != (i & 7)) {
            u30.m10260U(i, 7, fe4.INSTANCE.getDescriptor());
            throw null;
        }
        this.f5831a = je4Var;
        this.f5832b = str;
        this.f5833c = str2;
    }

    /* JADX INFO: renamed from: a */
    public final String m4146a() {
        be4 be4Var = (be4) h10.m4369K0(this.f5831a.f8379a);
        if (be4Var != null) {
            return be4Var.f1488a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ge4)) {
            return false;
        }
        ge4 ge4Var = (ge4) obj;
        return nz1.m7903b(this.f5831a, ge4Var.f5831a) && nz1.m7903b(this.f5832b, ge4Var.f5832b) && nz1.m7903b(this.f5833c, ge4Var.f5833c);
    }

    public final int hashCode() {
        int iHashCode = this.f5831a.f8379a.hashCode() * 31;
        String str = this.f5832b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f5833c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MusicThumbnailRenderer(thumbnail=");
        sb.append(this.f5831a);
        sb.append(", thumbnailCrop=");
        sb.append(this.f5832b);
        sb.append(", thumbnailScale=");
        return vc4.m10665r(sb, this.f5833c, ")");
    }
}
