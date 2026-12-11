package p000;

import com.music.innertube.models.C1008x893e1633;

/* JADX INFO: renamed from: im */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C1575im {
    public static final C1008x893e1633 Companion = new C1008x893e1633();

    /* JADX INFO: renamed from: a */
    public final xr2 f7300a;

    public /* synthetic */ C1575im(int i, xr2 xr2Var) {
        if (1 == (i & 1)) {
            this.f7300a = xr2Var;
        } else {
            u30.m10260U(i, 1, C1535hm.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1575im) && nz1.m7903b(this.f7300a, ((C1575im) obj).f7300a);
    }

    public final int hashCode() {
        return this.f7300a.hashCode();
    }

    public final String toString() {
        return "AutomixPlaylistVideoRenderer(navigationEndpoint=" + this.f7300a + ")";
    }
}
