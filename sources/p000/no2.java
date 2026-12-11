package p000;

import com.music.innertube.models.MusicCarouselShelfRenderer$Header$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class no2 {
    public static final MusicCarouselShelfRenderer$Header$Companion Companion = new MusicCarouselShelfRenderer$Header$Companion();

    /* JADX INFO: renamed from: a */
    public final mo2 f11287a;

    public /* synthetic */ no2(int i, mo2 mo2Var) {
        if (1 == (i & 1)) {
            this.f11287a = mo2Var;
        } else {
            u30.m10260U(i, 1, ko2.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof no2) && nz1.m7903b(this.f11287a, ((no2) obj).f11287a);
    }

    public final int hashCode() {
        return this.f11287a.hashCode();
    }

    public final String toString() {
        return "Header(musicCarouselShelfBasicHeaderRenderer=" + this.f11287a + ")";
    }
}
