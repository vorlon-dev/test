package p000;

import com.music.innertube.models.MusicShelfRenderer$Content$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class rq2 {
    public static final MusicShelfRenderer$Content$Companion Companion = new MusicShelfRenderer$Content$Companion();

    /* JADX INFO: renamed from: a */
    public final oq2 f14945a;

    /* JADX INFO: renamed from: b */
    public final l90 f14946b;

    public /* synthetic */ rq2(int i, oq2 oq2Var, l90 l90Var) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, qq2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f14945a = oq2Var;
        this.f14946b = l90Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rq2)) {
            return false;
        }
        rq2 rq2Var = (rq2) obj;
        return nz1.m7903b(this.f14945a, rq2Var.f14945a) && nz1.m7903b(this.f14946b, rq2Var.f14946b);
    }

    public final int hashCode() {
        oq2 oq2Var = this.f14945a;
        int iHashCode = (oq2Var == null ? 0 : oq2Var.hashCode()) * 31;
        l90 l90Var = this.f14946b;
        return iHashCode + (l90Var != null ? l90Var.hashCode() : 0);
    }

    public final String toString() {
        return "Content(musicResponsiveListItemRenderer=" + this.f14945a + ", continuationItemRenderer=" + this.f14946b + ")";
    }
}
