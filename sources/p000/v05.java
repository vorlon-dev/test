package p000;

import com.music.innertube.models.YouTubeDataPage$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class v05 {
    public static final YouTubeDataPage$Companion Companion = new YouTubeDataPage$Companion();

    /* JADX INFO: renamed from: a */
    public final u05 f17395a;

    public /* synthetic */ v05(int i, u05 u05Var) {
        if ((i & 1) == 0) {
            this.f17395a = null;
        } else {
            this.f17395a = u05Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v05) && nz1.m7903b(this.f17395a, ((v05) obj).f17395a);
    }

    public final int hashCode() {
        u05 u05Var = this.f17395a;
        if (u05Var == null) {
            return 0;
        }
        return u05Var.hashCode();
    }

    public final String toString() {
        return "YouTubeDataPage(contents=" + this.f17395a + ")";
    }
}
