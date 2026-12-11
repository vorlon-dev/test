package p000;

import com.music.innertube.models.BrowseEndpoint$BrowseEndpointContextSupportedConfigs$Companion;

/* JADX INFO: renamed from: wq */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2970wq {
    public static final BrowseEndpoint$BrowseEndpointContextSupportedConfigs$Companion Companion = new BrowseEndpoint$BrowseEndpointContextSupportedConfigs$Companion();

    /* JADX INFO: renamed from: a */
    public final C2928vq f18503a;

    public /* synthetic */ C2970wq(int i, C2928vq c2928vq) {
        if (1 == (i & 1)) {
            this.f18503a = c2928vq;
        } else {
            u30.m10260U(i, 1, C2843tq.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2970wq) && nz1.m7903b(this.f18503a, ((C2970wq) obj).f18503a);
    }

    public final int hashCode() {
        return this.f18503a.f17817a.hashCode();
    }

    public final String toString() {
        return "BrowseEndpointContextSupportedConfigs(browseEndpointContextMusicConfig=" + this.f18503a + ")";
    }
}
