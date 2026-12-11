package p000;

import com.music.innertube.models.response.BrowseResponse$Header$MusicVisualHeaderRenderer$Companion;

/* JADX INFO: renamed from: zr */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C3104zr {
    public static final BrowseResponse$Header$MusicVisualHeaderRenderer$Companion Companion = new BrowseResponse$Header$MusicVisualHeaderRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final wr3 f20708a;

    /* JADX INFO: renamed from: b */
    public final he4 f20709b;

    /* JADX INFO: renamed from: c */
    public final he4 f20710c;

    public /* synthetic */ C3104zr(int i, wr3 wr3Var, he4 he4Var, he4 he4Var2) {
        if (7 != (i & 7)) {
            u30.m10260U(i, 7, C3057yr.INSTANCE.getDescriptor());
            throw null;
        }
        this.f20708a = wr3Var;
        this.f20709b = he4Var;
        this.f20710c = he4Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3104zr)) {
            return false;
        }
        C3104zr c3104zr = (C3104zr) obj;
        return nz1.m7903b(this.f20708a, c3104zr.f20708a) && nz1.m7903b(this.f20709b, c3104zr.f20709b) && nz1.m7903b(this.f20710c, c3104zr.f20710c);
    }

    public final int hashCode() {
        int iHashCode = (this.f20709b.hashCode() + (this.f20708a.hashCode() * 31)) * 31;
        he4 he4Var = this.f20710c;
        return iHashCode + (he4Var == null ? 0 : he4Var.hashCode());
    }

    public final String toString() {
        return "MusicVisualHeaderRenderer(title=" + this.f20708a + ", foregroundThumbnail=" + this.f20709b + ", thumbnail=" + this.f20710c + ")";
    }
}
