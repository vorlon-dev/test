package p000;

import com.music.innertube.models.C1017xa992377b;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class iq2 {
    public static final C1017xa992377b Companion = new C1017xa992377b();

    /* JADX INFO: renamed from: a */
    public final xr2 f7474a;

    public /* synthetic */ iq2(int i, xr2 xr2Var) {
        if (1 == (i & 1)) {
            this.f7474a = xr2Var;
        } else {
            u30.m10260U(i, 1, hq2.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof iq2) && nz1.m7903b(this.f7474a, ((iq2) obj).f7474a);
    }

    public final int hashCode() {
        xr2 xr2Var = this.f7474a;
        if (xr2Var == null) {
            return 0;
        }
        return xr2Var.hashCode();
    }

    public final String toString() {
        return "MusicPlayButtonRenderer(playNavigationEndpoint=" + this.f7474a + ")";
    }
}
