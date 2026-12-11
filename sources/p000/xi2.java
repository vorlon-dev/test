package p000;

import com.music.innertube.models.Menu$MenuRenderer$Item$MenuServiceItemRenderer$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class xi2 {
    public static final Menu$MenuRenderer$Item$MenuServiceItemRenderer$Companion Companion = new Menu$MenuRenderer$Item$MenuServiceItemRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final wr3 f19003a;

    /* JADX INFO: renamed from: b */
    public final dq1 f19004b;

    /* JADX INFO: renamed from: c */
    public final xr2 f19005c;

    public /* synthetic */ xi2(int i, wr3 wr3Var, dq1 dq1Var, xr2 xr2Var) {
        if (7 != (i & 7)) {
            u30.m10260U(i, 7, wi2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f19003a = wr3Var;
        this.f19004b = dq1Var;
        this.f19005c = xr2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xi2)) {
            return false;
        }
        xi2 xi2Var = (xi2) obj;
        return nz1.m7903b(this.f19003a, xi2Var.f19003a) && nz1.m7903b(this.f19004b, xi2Var.f19004b) && nz1.m7903b(this.f19005c, xi2Var.f19005c);
    }

    public final int hashCode() {
        return this.f19005c.hashCode() + ba0.m1367f(this.f19003a.hashCode() * 31, 31, this.f19004b.f3861a);
    }

    public final String toString() {
        return "MenuServiceItemRenderer(text=" + this.f19003a + ", icon=" + this.f19004b + ", serviceEndpoint=" + this.f19005c + ")";
    }
}
