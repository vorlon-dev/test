package p000;

import com.music.innertube.models.MusicDetailHeaderRenderer$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class so2 {
    public static final MusicDetailHeaderRenderer$Companion Companion = new MusicDetailHeaderRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final wr3 f15613a;

    /* JADX INFO: renamed from: b */
    public final wr3 f15614b;

    /* JADX INFO: renamed from: c */
    public final wr3 f15615c;

    /* JADX INFO: renamed from: d */
    public final wr3 f15616d;

    /* JADX INFO: renamed from: e */
    public final he4 f15617e;

    /* JADX INFO: renamed from: f */
    public final gj2 f15618f;

    public /* synthetic */ so2(int i, wr3 wr3Var, wr3 wr3Var2, wr3 wr3Var3, wr3 wr3Var4, he4 he4Var, gj2 gj2Var) {
        if (63 != (i & 63)) {
            u30.m10260U(i, 63, ro2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f15613a = wr3Var;
        this.f15614b = wr3Var2;
        this.f15615c = wr3Var3;
        this.f15616d = wr3Var4;
        this.f15617e = he4Var;
        this.f15618f = gj2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof so2)) {
            return false;
        }
        so2 so2Var = (so2) obj;
        return nz1.m7903b(this.f15613a, so2Var.f15613a) && nz1.m7903b(this.f15614b, so2Var.f15614b) && nz1.m7903b(this.f15615c, so2Var.f15615c) && nz1.m7903b(this.f15616d, so2Var.f15616d) && nz1.m7903b(this.f15617e, so2Var.f15617e) && nz1.m7903b(this.f15618f, so2Var.f15618f);
    }

    public final int hashCode() {
        int iHashCode = (this.f15615c.hashCode() + ((this.f15614b.hashCode() + (this.f15613a.hashCode() * 31)) * 31)) * 31;
        wr3 wr3Var = this.f15616d;
        return this.f15618f.f5948a.hashCode() + ((this.f15617e.hashCode() + ((iHashCode + (wr3Var == null ? 0 : wr3Var.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "MusicDetailHeaderRenderer(title=" + this.f15613a + ", subtitle=" + this.f15614b + ", secondSubtitle=" + this.f15615c + ", description=" + this.f15616d + ", thumbnail=" + this.f15617e + ", menu=" + this.f15618f + ")";
    }
}
