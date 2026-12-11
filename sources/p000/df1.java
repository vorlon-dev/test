package p000;

import com.music.innertube.models.GridRenderer$Item$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class df1 {
    public static final GridRenderer$Item$Companion Companion = new GridRenderer$Item$Companion();

    /* JADX INFO: renamed from: a */
    public final gp2 f3634a;

    /* JADX INFO: renamed from: b */
    public final uq2 f3635b;

    public /* synthetic */ df1(int i, gp2 gp2Var, uq2 uq2Var) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, cf1.INSTANCE.getDescriptor());
            throw null;
        }
        this.f3634a = gp2Var;
        this.f3635b = uq2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof df1)) {
            return false;
        }
        df1 df1Var = (df1) obj;
        return nz1.m7903b(this.f3634a, df1Var.f3634a) && nz1.m7903b(this.f3635b, df1Var.f3635b);
    }

    public final int hashCode() {
        gp2 gp2Var = this.f3634a;
        int iHashCode = (gp2Var == null ? 0 : gp2Var.hashCode()) * 31;
        uq2 uq2Var = this.f3635b;
        return iHashCode + (uq2Var != null ? uq2Var.hashCode() : 0);
    }

    public final String toString() {
        return "Item(musicNavigationButtonRenderer=" + this.f3634a + ", musicTwoRowItemRenderer=" + this.f3635b + ")";
    }
}
