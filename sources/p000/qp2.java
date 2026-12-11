package p000;

import com.music.innertube.models.MusicQueueRenderer$Header$MusicQueueHeaderRenderer$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class qp2 {
    public static final MusicQueueRenderer$Header$MusicQueueHeaderRenderer$Companion Companion = new MusicQueueRenderer$Header$MusicQueueHeaderRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final wr3 f14303a;

    /* JADX INFO: renamed from: b */
    public final wr3 f14304b;

    public /* synthetic */ qp2(int i, wr3 wr3Var, wr3 wr3Var2) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, pp2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f14303a = wr3Var;
        this.f14304b = wr3Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qp2)) {
            return false;
        }
        qp2 qp2Var = (qp2) obj;
        return nz1.m7903b(this.f14303a, qp2Var.f14303a) && nz1.m7903b(this.f14304b, qp2Var.f14304b);
    }

    public final int hashCode() {
        wr3 wr3Var = this.f14303a;
        int iHashCode = (wr3Var == null ? 0 : wr3Var.hashCode()) * 31;
        wr3 wr3Var2 = this.f14304b;
        return iHashCode + (wr3Var2 != null ? wr3Var2.hashCode() : 0);
    }

    public final String toString() {
        return "MusicQueueHeaderRenderer(title=" + this.f14303a + ", subtitle=" + this.f14304b + ")";
    }
}
