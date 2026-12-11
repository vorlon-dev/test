package p000;

import com.music.innertube.models.Tabs$Tab$TabRenderer$Content$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class ec4 {
    public static final Tabs$Tab$TabRenderer$Content$Companion Companion = new Tabs$Tab$TabRenderer$Content$Companion();

    /* JADX INFO: renamed from: a */
    public final tv3 f4253a;

    /* JADX INFO: renamed from: b */
    public final sp2 f4254b;

    public /* synthetic */ ec4(int i, tv3 tv3Var, sp2 sp2Var) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, dc4.INSTANCE.getDescriptor());
            throw null;
        }
        this.f4253a = tv3Var;
        this.f4254b = sp2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ec4)) {
            return false;
        }
        ec4 ec4Var = (ec4) obj;
        return nz1.m7903b(this.f4253a, ec4Var.f4253a) && nz1.m7903b(this.f4254b, ec4Var.f4254b);
    }

    public final int hashCode() {
        tv3 tv3Var = this.f4253a;
        int iHashCode = (tv3Var == null ? 0 : tv3Var.hashCode()) * 31;
        sp2 sp2Var = this.f4254b;
        return iHashCode + (sp2Var != null ? sp2Var.hashCode() : 0);
    }

    public final String toString() {
        return "Content(sectionListRenderer=" + this.f4253a + ", musicQueueRenderer=" + this.f4254b + ")";
    }
}
