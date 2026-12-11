package p000;

import com.music.innertube.models.response.AddItemYouTubePlaylistResponse$PlaylistEditResult$Companion;

/* JADX INFO: renamed from: c7 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C0511c7 {
    public static final AddItemYouTubePlaylistResponse$PlaylistEditResult$Companion Companion = new AddItemYouTubePlaylistResponse$PlaylistEditResult$Companion();

    /* JADX INFO: renamed from: a */
    public final C0461b7 f2075a;

    public /* synthetic */ C0511c7(int i, C0461b7 c0461b7) {
        if (1 == (i & 1)) {
            this.f2075a = c0461b7;
        } else {
            u30.m10260U(i, 1, C3080z6.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0511c7) && nz1.m7903b(this.f2075a, ((C0511c7) obj).f2075a);
    }

    public final int hashCode() {
        return this.f2075a.hashCode();
    }

    public final String toString() {
        return "PlaylistEditResult(playlistEditVideoAddedResultData=" + this.f2075a + ")";
    }
}
