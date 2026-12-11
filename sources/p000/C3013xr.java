package p000;

import com.music.innertube.models.response.BrowseResponse$Header$MusicThumbnailRenderer$Companion;
import java.util.List;

/* JADX INFO: renamed from: xr */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C3013xr {
    public static final BrowseResponse$Header$MusicThumbnailRenderer$Companion Companion = new BrowseResponse$Header$MusicThumbnailRenderer$Companion();

    /* JADX INFO: renamed from: c */
    public static final w52[] f19130c = {null, tx3.m10190r(i62.f6985a, new C2686q2(15))};

    /* JADX INFO: renamed from: a */
    public final C3013xr f19131a;

    /* JADX INFO: renamed from: b */
    public final List f19132b;

    public /* synthetic */ C3013xr(int i, C3013xr c3013xr, List list) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, C2971wr.INSTANCE.getDescriptor());
            throw null;
        }
        this.f19131a = c3013xr;
        this.f19132b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3013xr)) {
            return false;
        }
        C3013xr c3013xr = (C3013xr) obj;
        return nz1.m7903b(this.f19131a, c3013xr.f19131a) && nz1.m7903b(this.f19132b, c3013xr.f19132b);
    }

    public final int hashCode() {
        int iHashCode = this.f19131a.hashCode() * 31;
        List list = this.f19132b;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        return "MusicThumbnailRenderer(musicThumbnailRenderer=" + this.f19131a + ", thumbnails=" + this.f19132b + ")";
    }
}
