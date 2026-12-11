package p000;

import com.music.innertube.models.ThumbnailRenderer$MusicAnimatedThumbnailRenderer$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class ee4 {
    public static final ThumbnailRenderer$MusicAnimatedThumbnailRenderer$Companion Companion = new ThumbnailRenderer$MusicAnimatedThumbnailRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final je4 f4280a;

    /* JADX INFO: renamed from: b */
    public final ge4 f4281b;

    public /* synthetic */ ee4(int i, je4 je4Var, ge4 ge4Var) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, de4.INSTANCE.getDescriptor());
            throw null;
        }
        this.f4280a = je4Var;
        this.f4281b = ge4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ee4)) {
            return false;
        }
        ee4 ee4Var = (ee4) obj;
        return nz1.m7903b(this.f4280a, ee4Var.f4280a) && nz1.m7903b(this.f4281b, ee4Var.f4281b);
    }

    public final int hashCode() {
        return this.f4281b.hashCode() + (this.f4280a.f8379a.hashCode() * 31);
    }

    public final String toString() {
        return "MusicAnimatedThumbnailRenderer(animatedThumbnail=" + this.f4280a + ", backupRenderer=" + this.f4281b + ")";
    }
}
