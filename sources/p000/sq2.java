package p000;

import com.music.innertube.models.MusicShelfRenderer$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class sq2 {
    public static final MusicShelfRenderer$Companion Companion = new MusicShelfRenderer$Companion();

    /* JADX INFO: renamed from: f */
    public static final w52[] f15639f;

    /* JADX INFO: renamed from: a */
    public final wr3 f15640a;

    /* JADX INFO: renamed from: b */
    public final List f15641b;

    /* JADX INFO: renamed from: c */
    public final List f15642c;

    /* JADX INFO: renamed from: d */
    public final xr2 f15643d;

    /* JADX INFO: renamed from: e */
    public final C2672pt f15644e;

    static {
        dn2 dn2Var = new dn2(12);
        i62 i62Var = i62.f6985a;
        f15639f = new w52[]{null, tx3.m10190r(i62Var, dn2Var), tx3.m10190r(i62Var, new dn2(13)), null, null};
    }

    public /* synthetic */ sq2(int i, wr3 wr3Var, List list, List list2, xr2 xr2Var, C2672pt c2672pt) {
        if (31 != (i & 31)) {
            u30.m10260U(i, 31, pq2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f15640a = wr3Var;
        this.f15641b = list;
        this.f15642c = list2;
        this.f15643d = xr2Var;
        this.f15644e = c2672pt;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sq2)) {
            return false;
        }
        sq2 sq2Var = (sq2) obj;
        return nz1.m7903b(this.f15640a, sq2Var.f15640a) && nz1.m7903b(this.f15641b, sq2Var.f15641b) && nz1.m7903b(this.f15642c, sq2Var.f15642c) && nz1.m7903b(this.f15643d, sq2Var.f15643d) && nz1.m7903b(this.f15644e, sq2Var.f15644e);
    }

    public final int hashCode() {
        wr3 wr3Var = this.f15640a;
        int iHashCode = (wr3Var == null ? 0 : wr3Var.hashCode()) * 31;
        List list = this.f15641b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.f15642c;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        xr2 xr2Var = this.f15643d;
        int iHashCode4 = (iHashCode3 + (xr2Var == null ? 0 : xr2Var.hashCode())) * 31;
        C2672pt c2672pt = this.f15644e;
        return iHashCode4 + (c2672pt != null ? c2672pt.f13659a.hashCode() : 0);
    }

    public final String toString() {
        return "MusicShelfRenderer(title=" + this.f15640a + ", contents=" + this.f15641b + ", continuations=" + this.f15642c + ", bottomEndpoint=" + this.f15643d + ", moreContentButton=" + this.f15644e + ")";
    }
}
