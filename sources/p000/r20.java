package p000;

import com.music.innertube.models.comment.C1052x5ac6d333;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class r20 {
    public static final C1052x5ac6d333 Companion = new C1052x5ac6d333();

    /* JADX INFO: renamed from: a */
    public final k20 f14525a;

    /* JADX INFO: renamed from: b */
    public final m20 f14526b;

    /* JADX INFO: renamed from: c */
    public final q20 f14527c;

    public /* synthetic */ r20(int i, k20 k20Var, m20 m20Var, q20 q20Var) {
        if ((i & 1) == 0) {
            this.f14525a = null;
        } else {
            this.f14525a = k20Var;
        }
        if ((i & 2) == 0) {
            this.f14526b = null;
        } else {
            this.f14526b = m20Var;
        }
        if ((i & 4) == 0) {
            this.f14527c = null;
        } else {
            this.f14527c = q20Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r20)) {
            return false;
        }
        r20 r20Var = (r20) obj;
        return nz1.m7903b(this.f14525a, r20Var.f14525a) && nz1.m7903b(this.f14526b, r20Var.f14526b) && nz1.m7903b(this.f14527c, r20Var.f14527c);
    }

    public final int hashCode() {
        k20 k20Var = this.f14525a;
        int iHashCode = (k20Var == null ? 0 : k20Var.hashCode()) * 31;
        m20 m20Var = this.f14526b;
        int iHashCode2 = (iHashCode + (m20Var == null ? 0 : m20Var.hashCode())) * 31;
        q20 q20Var = this.f14527c;
        return iHashCode2 + (q20Var != null ? q20Var.hashCode() : 0);
    }

    public final String toString() {
        return "Payload(commentEntityPayload=" + this.f14525a + ", engagementToolbarStateEntityPayload=" + this.f14526b + ", engagementToolbarSurfaceEntityPayload=" + this.f14527c + ")";
    }
}
