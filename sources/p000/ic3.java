package p000;

import com.music.innertube.models.body.PlayerBody$PlaybackContext$ContentPlaybackContext$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class ic3 {
    public static final PlayerBody$PlaybackContext$ContentPlaybackContext$Companion Companion = new PlayerBody$PlaybackContext$ContentPlaybackContext$Companion();

    /* JADX INFO: renamed from: a */
    public final int f7128a;

    public /* synthetic */ ic3(int i, int i2) {
        if (1 == (i & 1)) {
            this.f7128a = i2;
        } else {
            u30.m10260U(i, 1, hc3.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ic3) && this.f7128a == ((ic3) obj).f7128a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7128a);
    }

    public final String toString() {
        return vc4.m10662o(this.f7128a, "ContentPlaybackContext(signatureTimestamp=", ")");
    }

    public ic3(int i) {
        this.f7128a = i;
    }
}
