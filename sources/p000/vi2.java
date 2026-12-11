package p000;

import com.music.innertube.models.Menu$MenuRenderer$Item$MenuNavigationItemRenderer$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class vi2 {
    public static final Menu$MenuRenderer$Item$MenuNavigationItemRenderer$Companion Companion = new Menu$MenuRenderer$Item$MenuNavigationItemRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final wr3 f17718a;

    /* JADX INFO: renamed from: b */
    public final dq1 f17719b;

    /* JADX INFO: renamed from: c */
    public final xr2 f17720c;

    public /* synthetic */ vi2(int i, wr3 wr3Var, dq1 dq1Var, xr2 xr2Var) {
        if (7 != (i & 7)) {
            u30.m10260U(i, 7, ui2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f17718a = wr3Var;
        this.f17719b = dq1Var;
        this.f17720c = xr2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vi2)) {
            return false;
        }
        vi2 vi2Var = (vi2) obj;
        return nz1.m7903b(this.f17718a, vi2Var.f17718a) && nz1.m7903b(this.f17719b, vi2Var.f17719b) && nz1.m7903b(this.f17720c, vi2Var.f17720c);
    }

    public final int hashCode() {
        return this.f17720c.hashCode() + ba0.m1367f(this.f17718a.hashCode() * 31, 31, this.f17719b.f3861a);
    }

    public final String toString() {
        return "MenuNavigationItemRenderer(text=" + this.f17718a + ", icon=" + this.f17719b + ", navigationEndpoint=" + this.f17720c + ")";
    }
}
