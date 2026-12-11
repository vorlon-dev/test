package p000;

import com.music.innertube.models.WatchEndpoint$WatchEndpointMusicSupportedConfigs$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class eu4 {
    public static final WatchEndpoint$WatchEndpointMusicSupportedConfigs$Companion Companion = new WatchEndpoint$WatchEndpointMusicSupportedConfigs$Companion();

    /* JADX INFO: renamed from: a */
    public final du4 f4598a;

    public /* synthetic */ eu4(int i, du4 du4Var) {
        if (1 == (i & 1)) {
            this.f4598a = du4Var;
        } else {
            u30.m10260U(i, 1, bu4.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof eu4) && nz1.m7903b(this.f4598a, ((eu4) obj).f4598a);
    }

    public final int hashCode() {
        return this.f4598a.f3916a.hashCode();
    }

    public final String toString() {
        return "WatchEndpointMusicSupportedConfigs(watchEndpointMusicConfig=" + this.f4598a + ")";
    }
}
