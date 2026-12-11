package p000;

import com.music.innertube.models.MusicCardShelfRenderer$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class go2 {
    public static final MusicCardShelfRenderer$Companion Companion = new MusicCardShelfRenderer$Companion();

    /* JADX INFO: renamed from: i */
    public static final w52[] f6044i;

    /* JADX INFO: renamed from: a */
    public final wr3 f6045a;

    /* JADX INFO: renamed from: b */
    public final wr3 f6046b;

    /* JADX INFO: renamed from: c */
    public final he4 f6047c;

    /* JADX INFO: renamed from: d */
    public final fo2 f6048d;

    /* JADX INFO: renamed from: e */
    public final List f6049e;

    /* JADX INFO: renamed from: f */
    public final List f6050f;

    /* JADX INFO: renamed from: g */
    public final xr2 f6051g;

    /* JADX INFO: renamed from: h */
    public final List f6052h;

    static {
        dn2 dn2Var = new dn2(2);
        i62 i62Var = i62.f6985a;
        f6044i = new w52[]{null, null, null, null, tx3.m10190r(i62Var, dn2Var), tx3.m10190r(i62Var, new dn2(3)), null, tx3.m10190r(i62Var, new dn2(4))};
    }

    public /* synthetic */ go2(int i, wr3 wr3Var, wr3 wr3Var2, he4 he4Var, fo2 fo2Var, List list, List list2, xr2 xr2Var, List list3) {
        if (255 != (i & 255)) {
            u30.m10260U(i, 255, zn2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f6045a = wr3Var;
        this.f6046b = wr3Var2;
        this.f6047c = he4Var;
        this.f6048d = fo2Var;
        this.f6049e = list;
        this.f6050f = list2;
        this.f6051g = xr2Var;
        this.f6052h = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof go2)) {
            return false;
        }
        go2 go2Var = (go2) obj;
        return nz1.m7903b(this.f6045a, go2Var.f6045a) && nz1.m7903b(this.f6046b, go2Var.f6046b) && nz1.m7903b(this.f6047c, go2Var.f6047c) && nz1.m7903b(this.f6048d, go2Var.f6048d) && nz1.m7903b(this.f6049e, go2Var.f6049e) && nz1.m7903b(this.f6050f, go2Var.f6050f) && nz1.m7903b(this.f6051g, go2Var.f6051g) && nz1.m7903b(this.f6052h, go2Var.f6052h);
    }

    public final int hashCode() {
        int iHashCode = (this.f6047c.hashCode() + ((this.f6046b.hashCode() + (this.f6045a.hashCode() * 31)) * 31)) * 31;
        fo2 fo2Var = this.f6048d;
        int iHashCode2 = (iHashCode + (fo2Var == null ? 0 : fo2Var.hashCode())) * 31;
        List list = this.f6049e;
        int iHashCode3 = (this.f6051g.hashCode() + n32.m7627c(this.f6050f, (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31, 31)) * 31;
        List list2 = this.f6052h;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "MusicCardShelfRenderer(title=" + this.f6045a + ", subtitle=" + this.f6046b + ", thumbnail=" + this.f6047c + ", header=" + this.f6048d + ", contents=" + this.f6049e + ", buttons=" + this.f6050f + ", onTap=" + this.f6051g + ", subtitleBadges=" + this.f6052h + ")";
    }
}
