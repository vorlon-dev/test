package p000;

import com.music.innertube.models.YouTubeDataPage$Contents$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class u05 {
    public static final YouTubeDataPage$Contents$Companion Companion = new YouTubeDataPage$Contents$Companion();

    /* JADX INFO: renamed from: a */
    public final t05 f16657a;

    public /* synthetic */ u05(int i, t05 t05Var) {
        if ((i & 1) == 0) {
            this.f16657a = null;
        } else {
            this.f16657a = t05Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u05) && nz1.m7903b(this.f16657a, ((u05) obj).f16657a);
    }

    public final int hashCode() {
        t05 t05Var = this.f16657a;
        if (t05Var == null) {
            return 0;
        }
        return t05Var.hashCode();
    }

    public final String toString() {
        return "Contents(twoColumnWatchNextResults=" + this.f16657a + ")";
    }
}
