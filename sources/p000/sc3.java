package p000;

import com.music.innertube.models.response.PlayerResponse$PlaybackTracking$AtrUrl$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class sc3 {
    public static final PlayerResponse$PlaybackTracking$AtrUrl$Companion Companion = new PlayerResponse$PlaybackTracking$AtrUrl$Companion();

    /* JADX INFO: renamed from: a */
    public final String f15354a;

    public /* synthetic */ sc3(int i, String str) {
        if (1 == (i & 1)) {
            this.f15354a = str;
        } else {
            u30.m10260U(i, 1, rc3.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sc3) && nz1.m7903b(this.f15354a, ((sc3) obj).f15354a);
    }

    public final int hashCode() {
        String str = this.f15354a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return n32.m7633i("AtrUrl(baseUrl=", this.f15354a, ")");
    }
}
