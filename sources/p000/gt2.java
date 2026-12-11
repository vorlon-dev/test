package p000;

import com.music.innertube.models.response.C1081xfc5f5d97;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class gt2 {
    public static final C1081xfc5f5d97 Companion = new C1081xfc5f5d97();

    /* JADX INFO: renamed from: a */
    public final ft2 f6126a;

    public /* synthetic */ gt2(int i, ft2 ft2Var) {
        if (1 == (i & 1)) {
            this.f6126a = ft2Var;
        } else {
            u30.m10260U(i, 1, dt2.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gt2) && nz1.m7903b(this.f6126a, ((gt2) obj).f6126a);
    }

    public final int hashCode() {
        ft2 ft2Var = this.f6126a;
        if (ft2Var == null) {
            return 0;
        }
        return ft2Var.f5396a.hashCode();
    }

    public final String toString() {
        return "TabbedRenderer(watchNextTabbedResultsRenderer=" + this.f6126a + ")";
    }
}
