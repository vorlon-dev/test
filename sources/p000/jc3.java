package p000;

import com.music.innertube.models.body.PlayerBody$PlaybackContext$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class jc3 {
    public static final PlayerBody$PlaybackContext$Companion Companion = new PlayerBody$PlaybackContext$Companion();

    /* JADX INFO: renamed from: a */
    public final ic3 f8331a;

    public /* synthetic */ jc3(int i, ic3 ic3Var) {
        if (1 == (i & 1)) {
            this.f8331a = ic3Var;
        } else {
            u30.m10260U(i, 1, gc3.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jc3) && nz1.m7903b(this.f8331a, ((jc3) obj).f8331a);
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8331a.f7128a);
    }

    public final String toString() {
        return "PlaybackContext(contentPlaybackContext=" + this.f8331a + ")";
    }

    public jc3(ic3 ic3Var) {
        this.f8331a = ic3Var;
    }
}
