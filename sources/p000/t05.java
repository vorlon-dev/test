package p000;

import com.music.innertube.models.YouTubeDataPage$Contents$TwoColumnWatchNextResults$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class t05 {
    public static final YouTubeDataPage$Contents$TwoColumnWatchNextResults$Companion Companion = new YouTubeDataPage$Contents$TwoColumnWatchNextResults$Companion();

    /* JADX INFO: renamed from: a */
    public final s05 f15789a;

    public /* synthetic */ t05(int i, s05 s05Var) {
        if ((i & 1) == 0) {
            this.f15789a = null;
        } else {
            this.f15789a = s05Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t05) && nz1.m7903b(this.f15789a, ((t05) obj).f15789a);
    }

    public final int hashCode() {
        s05 s05Var = this.f15789a;
        if (s05Var == null) {
            return 0;
        }
        return s05Var.hashCode();
    }

    public final String toString() {
        return "TwoColumnWatchNextResults(results=" + this.f15789a + ")";
    }
}
