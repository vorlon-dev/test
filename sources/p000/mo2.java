package p000;

import com.music.innertube.models.C1012x52880906;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class mo2 {
    public static final C1012x52880906 Companion = new C1012x52880906();

    /* JADX INFO: renamed from: a */
    public final wr3 f10716a;

    /* JADX INFO: renamed from: b */
    public final wr3 f10717b;

    /* JADX INFO: renamed from: c */
    public final he4 f10718c;

    /* JADX INFO: renamed from: d */
    public final C2672pt f10719d;

    public /* synthetic */ mo2(int i, wr3 wr3Var, wr3 wr3Var2, he4 he4Var, C2672pt c2672pt) {
        if (15 != (i & 15)) {
            u30.m10260U(i, 15, lo2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f10716a = wr3Var;
        this.f10717b = wr3Var2;
        this.f10718c = he4Var;
        this.f10719d = c2672pt;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mo2)) {
            return false;
        }
        mo2 mo2Var = (mo2) obj;
        return nz1.m7903b(this.f10716a, mo2Var.f10716a) && nz1.m7903b(this.f10717b, mo2Var.f10717b) && nz1.m7903b(this.f10718c, mo2Var.f10718c) && nz1.m7903b(this.f10719d, mo2Var.f10719d);
    }

    public final int hashCode() {
        wr3 wr3Var = this.f10716a;
        int iHashCode = (this.f10717b.hashCode() + ((wr3Var == null ? 0 : wr3Var.hashCode()) * 31)) * 31;
        he4 he4Var = this.f10718c;
        int iHashCode2 = (iHashCode + (he4Var == null ? 0 : he4Var.hashCode())) * 31;
        C2672pt c2672pt = this.f10719d;
        return iHashCode2 + (c2672pt != null ? c2672pt.f13659a.hashCode() : 0);
    }

    public final String toString() {
        return "MusicCarouselShelfBasicHeaderRenderer(strapline=" + this.f10716a + ", title=" + this.f10717b + ", thumbnail=" + this.f10718c + ", moreContentButton=" + this.f10719d + ")";
    }
}
