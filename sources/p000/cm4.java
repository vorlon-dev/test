package p000;

import com.music.innertube.models.TwoColumnBrowseResultsRenderer$SecondaryContents$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class cm4 {
    public static final TwoColumnBrowseResultsRenderer$SecondaryContents$Companion Companion = new TwoColumnBrowseResultsRenderer$SecondaryContents$Companion();

    /* JADX INFO: renamed from: a */
    public final gm4 f2358a;

    public /* synthetic */ cm4(int i, gm4 gm4Var) {
        if (1 == (i & 1)) {
            this.f2358a = gm4Var;
        } else {
            u30.m10260U(i, 1, bm4.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cm4) && nz1.m7903b(this.f2358a, ((cm4) obj).f2358a);
    }

    public final int hashCode() {
        gm4 gm4Var = this.f2358a;
        if (gm4Var == null) {
            return 0;
        }
        return gm4Var.hashCode();
    }

    public final String toString() {
        return "SecondaryContents(sectionListRenderer=" + this.f2358a + ")";
    }
}
