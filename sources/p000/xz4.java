package p000;

import com.music.innertube.models.C1035x5ec477e9;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class xz4 {
    public static final C1035x5ec477e9 Companion = new C1035x5ec477e9();

    /* JADX INFO: renamed from: a */
    public final wz4 f19295a;

    public /* synthetic */ xz4(int i, wz4 wz4Var) {
        if ((i & 1) == 0) {
            this.f19295a = null;
        } else {
            this.f19295a = wz4Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xz4) && nz1.m7903b(this.f19295a, ((xz4) obj).f19295a);
    }

    public final int hashCode() {
        wz4 wz4Var = this.f19295a;
        if (wz4Var == null) {
            return 0;
        }
        return wz4Var.hashCode();
    }

    public final String toString() {
        return "VideoViewCountRenderer(viewCount=" + this.f19295a + ")";
    }
}
