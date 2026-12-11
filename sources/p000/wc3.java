package p000;

import com.music.innertube.models.response.PlayerResponse$PlaybackTracking$VideostatsWatchtimeUrl$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class wc3 {
    public static final PlayerResponse$PlaybackTracking$VideostatsWatchtimeUrl$Companion Companion = new PlayerResponse$PlaybackTracking$VideostatsWatchtimeUrl$Companion();

    /* JADX INFO: renamed from: a */
    public final String f18226a;

    public /* synthetic */ wc3(int i, String str) {
        if (1 == (i & 1)) {
            this.f18226a = str;
        } else {
            u30.m10260U(i, 1, vc3.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wc3) && nz1.m7903b(this.f18226a, ((wc3) obj).f18226a);
    }

    public final int hashCode() {
        String str = this.f18226a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return n32.m7633i("VideostatsWatchtimeUrl(baseUrl=", this.f18226a, ")");
    }
}
