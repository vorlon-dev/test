package p000;

import com.music.innertube.models.MusicEditablePlaylistDetailHeaderRenderer$Header$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class xo2 {
    public static final MusicEditablePlaylistDetailHeaderRenderer$Header$Companion Companion = new MusicEditablePlaylistDetailHeaderRenderer$Header$Companion();

    /* JADX INFO: renamed from: a */
    public final so2 f19095a;

    /* JADX INFO: renamed from: b */
    public final yp2 f19096b;

    public /* synthetic */ xo2(int i, so2 so2Var, yp2 yp2Var) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, wo2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f19095a = so2Var;
        this.f19096b = yp2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xo2)) {
            return false;
        }
        xo2 xo2Var = (xo2) obj;
        return nz1.m7903b(this.f19095a, xo2Var.f19095a) && nz1.m7903b(this.f19096b, xo2Var.f19096b);
    }

    public final int hashCode() {
        so2 so2Var = this.f19095a;
        int iHashCode = (so2Var == null ? 0 : so2Var.hashCode()) * 31;
        yp2 yp2Var = this.f19096b;
        return iHashCode + (yp2Var != null ? yp2Var.hashCode() : 0);
    }

    public final String toString() {
        return "Header(musicDetailHeaderRenderer=" + this.f19095a + ", musicResponsiveHeaderRenderer=" + this.f19096b + ")";
    }
}
