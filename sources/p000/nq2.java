package p000;

import com.music.innertube.models.MusicResponsiveListItemRenderer$PlaylistItemData$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class nq2 {
    public static final MusicResponsiveListItemRenderer$PlaylistItemData$Companion Companion = new MusicResponsiveListItemRenderer$PlaylistItemData$Companion();

    /* JADX INFO: renamed from: a */
    public final String f11304a;

    /* JADX INFO: renamed from: b */
    public final String f11305b;

    public /* synthetic */ nq2(int i, String str, String str2) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, mq2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f11304a = str;
        this.f11305b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nq2)) {
            return false;
        }
        nq2 nq2Var = (nq2) obj;
        return nz1.m7903b(this.f11304a, nq2Var.f11304a) && nz1.m7903b(this.f11305b, nq2Var.f11305b);
    }

    public final int hashCode() {
        String str = this.f11304a;
        return this.f11305b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return vc4.m10664q("PlaylistItemData(playlistSetVideoId=", this.f11304a, ", videoId=", this.f11305b, ")");
    }
}
