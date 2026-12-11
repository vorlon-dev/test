package p000;

import com.music.innertube.models.Menu$MenuRenderer$Item$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class aj2 {
    public static final Menu$MenuRenderer$Item$Companion Companion = new Menu$MenuRenderer$Item$Companion();

    /* JADX INFO: renamed from: a */
    public final vi2 f388a;

    /* JADX INFO: renamed from: b */
    public final xi2 f389b;

    /* JADX INFO: renamed from: c */
    public final zi2 f390c;

    public /* synthetic */ aj2(int i, vi2 vi2Var, xi2 xi2Var, zi2 zi2Var) {
        if (7 != (i & 7)) {
            u30.m10260U(i, 7, ti2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f388a = vi2Var;
        this.f389b = xi2Var;
        this.f390c = zi2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aj2)) {
            return false;
        }
        aj2 aj2Var = (aj2) obj;
        return nz1.m7903b(this.f388a, aj2Var.f388a) && nz1.m7903b(this.f389b, aj2Var.f389b) && nz1.m7903b(this.f390c, aj2Var.f390c);
    }

    public final int hashCode() {
        vi2 vi2Var = this.f388a;
        int iHashCode = (vi2Var == null ? 0 : vi2Var.hashCode()) * 31;
        xi2 xi2Var = this.f389b;
        int iHashCode2 = (iHashCode + (xi2Var == null ? 0 : xi2Var.hashCode())) * 31;
        zi2 zi2Var = this.f390c;
        return iHashCode2 + (zi2Var != null ? zi2Var.hashCode() : 0);
    }

    public final String toString() {
        return "Item(menuNavigationItemRenderer=" + this.f388a + ", menuServiceItemRenderer=" + this.f389b + ", toggleMenuServiceItemRenderer=" + this.f390c + ")";
    }
}
