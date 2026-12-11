package p000;

import com.music.innertube.models.Menu$MenuRenderer$Item$ToggleMenuServiceRenderer$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class zi2 {
    public static final Menu$MenuRenderer$Item$ToggleMenuServiceRenderer$Companion Companion = new Menu$MenuRenderer$Item$ToggleMenuServiceRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final dq1 f20562a;

    /* JADX INFO: renamed from: b */
    public final pj0 f20563b;

    /* JADX INFO: renamed from: c */
    public final qf4 f20564c;

    public /* synthetic */ zi2(int i, dq1 dq1Var, pj0 pj0Var, qf4 qf4Var) {
        if (7 != (i & 7)) {
            u30.m10260U(i, 7, yi2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f20562a = dq1Var;
        this.f20563b = pj0Var;
        this.f20564c = qf4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zi2)) {
            return false;
        }
        zi2 zi2Var = (zi2) obj;
        return nz1.m7903b(this.f20562a, zi2Var.f20562a) && nz1.m7903b(this.f20563b, zi2Var.f20563b) && nz1.m7903b(this.f20564c, zi2Var.f20564c);
    }

    public final int hashCode() {
        int iHashCode = (this.f20563b.hashCode() + (this.f20562a.f3861a.hashCode() * 31)) * 31;
        qf4 qf4Var = this.f20564c;
        return iHashCode + (qf4Var == null ? 0 : qf4Var.hashCode());
    }

    public final String toString() {
        return "ToggleMenuServiceRenderer(defaultIcon=" + this.f20562a + ", defaultServiceEndpoint=" + this.f20563b + ", toggledServiceEndpoint=" + this.f20564c + ")";
    }
}
