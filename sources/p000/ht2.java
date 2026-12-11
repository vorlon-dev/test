package p000;

import com.music.innertube.models.response.C1080x7081bfac;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class ht2 {
    public static final C1080x7081bfac Companion = new C1080x7081bfac();

    /* JADX INFO: renamed from: a */
    public final gt2 f6785a;

    public /* synthetic */ ht2(int i, gt2 gt2Var) {
        if (1 == (i & 1)) {
            this.f6785a = gt2Var;
        } else {
            u30.m10260U(i, 1, ct2.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ht2) && nz1.m7903b(this.f6785a, ((ht2) obj).f6785a);
    }

    public final int hashCode() {
        gt2 gt2Var = this.f6785a;
        if (gt2Var == null) {
            return 0;
        }
        return gt2Var.hashCode();
    }

    public final String toString() {
        return "SingleColumnMusicWatchNextResultsRenderer(tabbedRenderer=" + this.f6785a + ")";
    }
}
