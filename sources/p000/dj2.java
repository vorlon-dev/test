package p000;

import com.music.innertube.models.Menu$MenuRenderer$TopLevelButton$ButtonRenderer$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class dj2 {
    public static final Menu$MenuRenderer$TopLevelButton$ButtonRenderer$Companion Companion = new Menu$MenuRenderer$TopLevelButton$ButtonRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final dq1 f3738a;

    /* JADX INFO: renamed from: b */
    public final xr2 f3739b;

    public /* synthetic */ dj2(int i, dq1 dq1Var, xr2 xr2Var) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, cj2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f3738a = dq1Var;
        this.f3739b = xr2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dj2)) {
            return false;
        }
        dj2 dj2Var = (dj2) obj;
        return nz1.m7903b(this.f3738a, dj2Var.f3738a) && nz1.m7903b(this.f3739b, dj2Var.f3739b);
    }

    public final int hashCode() {
        return this.f3739b.hashCode() + (this.f3738a.f3861a.hashCode() * 31);
    }

    public final String toString() {
        return "ButtonRenderer(icon=" + this.f3738a + ", navigationEndpoint=" + this.f3739b + ")";
    }
}
