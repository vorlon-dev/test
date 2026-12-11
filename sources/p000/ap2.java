package p000;

import com.music.innertube.models.MusicMultiRowImageItemRenderer$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class ap2 {
    public static final MusicMultiRowImageItemRenderer$Companion Companion = new MusicMultiRowImageItemRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final wr3 f1044a;

    /* JADX INFO: renamed from: b */
    public final wr3 f1045b;

    /* JADX INFO: renamed from: c */
    public final he4 f1046c;

    /* JADX INFO: renamed from: d */
    public final xr2 f1047d;

    public /* synthetic */ ap2(int i, wr3 wr3Var, wr3 wr3Var2, he4 he4Var, xr2 xr2Var) {
        if (15 != (i & 15)) {
            u30.m10260U(i, 15, zo2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f1044a = wr3Var;
        this.f1045b = wr3Var2;
        this.f1046c = he4Var;
        this.f1047d = xr2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ap2)) {
            return false;
        }
        ap2 ap2Var = (ap2) obj;
        return nz1.m7903b(this.f1044a, ap2Var.f1044a) && nz1.m7903b(this.f1045b, ap2Var.f1045b) && nz1.m7903b(this.f1046c, ap2Var.f1046c) && nz1.m7903b(this.f1047d, ap2Var.f1047d);
    }

    public final int hashCode() {
        return this.f1047d.hashCode() + ((this.f1046c.hashCode() + ((this.f1045b.hashCode() + (this.f1044a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "MusicMultiRowImageItemRenderer(title=" + this.f1044a + ", subtitle=" + this.f1045b + ", thumbnail=" + this.f1046c + ", onTap=" + this.f1047d + ")";
    }
}
