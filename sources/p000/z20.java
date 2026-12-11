package p000;

import com.music.innertube.models.comment.C1057xe6276e1c;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class z20 {
    public static final C1057xe6276e1c Companion = new C1057xe6276e1c();

    /* JADX INFO: renamed from: a */
    public final r30 f20223a;

    /* JADX INFO: renamed from: b */
    public final k90 f20224b;

    /* JADX INFO: renamed from: c */
    public final x10 f20225c;

    public /* synthetic */ z20(int i, r30 r30Var, k90 k90Var, x10 x10Var) {
        if ((i & 1) == 0) {
            this.f20223a = null;
        } else {
            this.f20223a = r30Var;
        }
        if ((i & 2) == 0) {
            this.f20224b = null;
        } else {
            this.f20224b = k90Var;
        }
        if ((i & 4) == 0) {
            this.f20225c = null;
        } else {
            this.f20225c = x10Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z20)) {
            return false;
        }
        z20 z20Var = (z20) obj;
        return nz1.m7903b(this.f20223a, z20Var.f20223a) && nz1.m7903b(this.f20224b, z20Var.f20224b) && nz1.m7903b(this.f20225c, z20Var.f20225c);
    }

    public final int hashCode() {
        r30 r30Var = this.f20223a;
        int iHashCode = (r30Var == null ? 0 : r30Var.hashCode()) * 31;
        k90 k90Var = this.f20224b;
        int iHashCode2 = (iHashCode + (k90Var == null ? 0 : k90Var.hashCode())) * 31;
        x10 x10Var = this.f20225c;
        return iHashCode2 + (x10Var != null ? x10Var.hashCode() : 0);
    }

    public final String toString() {
        return "ContinuationItem(commentThreadRenderer=" + this.f20223a + ", continuationItemRenderer=" + this.f20224b + ", commentRenderer=" + this.f20225c + ")";
    }
}
