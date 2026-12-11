package p000;

import com.music.innertube.models.MusicResponsiveListItemRenderer$Overlay$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class lq2 {
    public static final MusicResponsiveListItemRenderer$Overlay$Companion Companion = new MusicResponsiveListItemRenderer$Overlay$Companion();

    /* JADX INFO: renamed from: a */
    public final kq2 f10136a;

    public /* synthetic */ lq2(int i, kq2 kq2Var) {
        if (1 == (i & 1)) {
            this.f10136a = kq2Var;
        } else {
            u30.m10260U(i, 1, eq2.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lq2) && nz1.m7903b(this.f10136a, ((lq2) obj).f10136a);
    }

    public final int hashCode() {
        return this.f10136a.hashCode();
    }

    public final String toString() {
        return "Overlay(musicItemThumbnailOverlayRenderer=" + this.f10136a + ")";
    }
}
