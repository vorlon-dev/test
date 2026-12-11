package p000;

import com.music.innertube.models.C1018x62725c45;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class bv3 {
    public static final C1018x62725c45 Companion = new C1018x62725c45();

    /* JADX INFO: renamed from: a */
    public final wr3 f1793a;

    /* JADX INFO: renamed from: b */
    public final xr2 f1794b;

    public /* synthetic */ bv3(int i, wr3 wr3Var, xr2 xr2Var) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, av3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f1793a = wr3Var;
        this.f1794b = xr2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bv3)) {
            return false;
        }
        bv3 bv3Var = (bv3) obj;
        return nz1.m7903b(this.f1793a, bv3Var.f1793a) && nz1.m7903b(this.f1794b, bv3Var.f1794b);
    }

    public final int hashCode() {
        return this.f1794b.hashCode() + (this.f1793a.hashCode() * 31);
    }

    public final String toString() {
        return "SearchSuggestionRenderer(suggestion=" + this.f1793a + ", navigationEndpoint=" + this.f1794b + ")";
    }
}
