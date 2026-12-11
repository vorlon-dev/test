package p000;

import com.music.innertube.models.body.LikeBody$Target$PlaylistTarget$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class n72 extends q72 {
    public static final LikeBody$Target$PlaylistTarget$Companion Companion = new LikeBody$Target$PlaylistTarget$Companion();

    /* JADX INFO: renamed from: b */
    public final String f11007b;

    public /* synthetic */ n72(int i, String str) {
        if (1 == (i & 1)) {
            this.f11007b = str;
        } else {
            u30.m10260U(i, 1, m72.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n72) && nz1.m7903b(this.f11007b, ((n72) obj).f11007b);
    }

    public final int hashCode() {
        return this.f11007b.hashCode();
    }

    public final String toString() {
        return n32.m7633i("PlaylistTarget(playlistId=", this.f11007b, ")");
    }
}
