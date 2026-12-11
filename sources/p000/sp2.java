package p000;

import com.music.innertube.models.MusicQueueRenderer$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class sp2 {
    public static final MusicQueueRenderer$Companion Companion = new MusicQueueRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final np2 f15627a;

    /* JADX INFO: renamed from: b */
    public final rp2 f15628b;

    public /* synthetic */ sp2(int i, np2 np2Var, rp2 rp2Var) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, lp2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f15627a = np2Var;
        this.f15628b = rp2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sp2)) {
            return false;
        }
        sp2 sp2Var = (sp2) obj;
        return nz1.m7903b(this.f15627a, sp2Var.f15627a) && nz1.m7903b(this.f15628b, sp2Var.f15628b);
    }

    public final int hashCode() {
        np2 np2Var = this.f15627a;
        int iHashCode = (np2Var == null ? 0 : np2Var.f11294a.hashCode()) * 31;
        rp2 rp2Var = this.f15628b;
        return iHashCode + (rp2Var != null ? rp2Var.hashCode() : 0);
    }

    public final String toString() {
        return "MusicQueueRenderer(content=" + this.f15627a + ", header=" + this.f15628b + ")";
    }
}
