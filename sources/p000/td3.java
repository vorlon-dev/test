package p000;

import com.music.innertube.models.PlaylistPanelRenderer$Content$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class td3 {
    public static final PlaylistPanelRenderer$Content$Companion Companion = new PlaylistPanelRenderer$Content$Companion();

    /* JADX INFO: renamed from: a */
    public final wd3 f16044a;

    /* JADX INFO: renamed from: b */
    public final C2420km f16045b;

    public /* synthetic */ td3(int i, wd3 wd3Var, C2420km c2420km) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, sd3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f16044a = wd3Var;
        this.f16045b = c2420km;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof td3)) {
            return false;
        }
        td3 td3Var = (td3) obj;
        return nz1.m7903b(this.f16044a, td3Var.f16044a) && nz1.m7903b(this.f16045b, td3Var.f16045b);
    }

    public final int hashCode() {
        wd3 wd3Var = this.f16044a;
        int iHashCode = (wd3Var == null ? 0 : wd3Var.hashCode()) * 31;
        C2420km c2420km = this.f16045b;
        return iHashCode + (c2420km != null ? c2420km.f9340a.hashCode() : 0);
    }

    public final String toString() {
        return "Content(playlistPanelVideoRenderer=" + this.f16044a + ", automixPreviewVideoRenderer=" + this.f16045b + ")";
    }
}
