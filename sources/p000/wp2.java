package p000;

import com.music.innertube.models.C1013x2516e01f;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class wp2 {
    public static final C1013x2516e01f Companion = new C1013x2516e01f();

    /* JADX INFO: renamed from: a */
    public final xr2 f18492a;

    public /* synthetic */ wp2(int i, xr2 xr2Var) {
        if (1 == (i & 1)) {
            this.f18492a = xr2Var;
        } else {
            u30.m10260U(i, 1, vp2.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wp2) && nz1.m7903b(this.f18492a, ((wp2) obj).f18492a);
    }

    public final int hashCode() {
        xr2 xr2Var = this.f18492a;
        if (xr2Var == null) {
            return 0;
        }
        return xr2Var.hashCode();
    }

    public final String toString() {
        return "MusicPlayButtonRenderer(playNavigationEndpoint=" + this.f18492a + ")";
    }
}
