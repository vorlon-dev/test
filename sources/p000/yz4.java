package p000;

import com.music.innertube.models.C1034x3dfcfddd;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class yz4 {
    public static final C1034x3dfcfddd Companion = new C1034x3dfcfddd();

    /* JADX INFO: renamed from: a */
    public final xz4 f20162a;

    public /* synthetic */ yz4(int i, xz4 xz4Var) {
        if ((i & 1) == 0) {
            this.f20162a = null;
        } else {
            this.f20162a = xz4Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yz4) && nz1.m7903b(this.f20162a, ((yz4) obj).f20162a);
    }

    public final int hashCode() {
        xz4 xz4Var = this.f20162a;
        if (xz4Var == null) {
            return 0;
        }
        return xz4Var.hashCode();
    }

    public final String toString() {
        return "ViewCount(videoViewCountRenderer=" + this.f20162a + ")";
    }
}
