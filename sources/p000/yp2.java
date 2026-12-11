package p000;

import com.music.innertube.models.MusicResponsiveHeaderRenderer$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class yp2 {
    public static final MusicResponsiveHeaderRenderer$Companion Companion = new MusicResponsiveHeaderRenderer$Companion();

    /* JADX INFO: renamed from: h */
    public static final w52[] f19902h = {null, tx3.m10190r(i62.f6985a, new dn2(8)), null, null, null, null, null};

    /* JADX INFO: renamed from: a */
    public final he4 f19903a;

    /* JADX INFO: renamed from: b */
    public final List f19904b;

    /* JADX INFO: renamed from: c */
    public final wr3 f19905c;

    /* JADX INFO: renamed from: d */
    public final wr3 f19906d;

    /* JADX INFO: renamed from: e */
    public final wr3 f19907e;

    /* JADX INFO: renamed from: f */
    public final wr3 f19908f;

    /* JADX INFO: renamed from: g */
    public final wr3 f19909g;

    public /* synthetic */ yp2(int i, he4 he4Var, List list, wr3 wr3Var, wr3 wr3Var2, wr3 wr3Var3, wr3 wr3Var4, wr3 wr3Var5) {
        if (63 != (i & 63)) {
            u30.m10260U(i, 63, tp2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f19903a = he4Var;
        this.f19904b = list;
        this.f19905c = wr3Var;
        this.f19906d = wr3Var2;
        this.f19907e = wr3Var3;
        this.f19908f = wr3Var4;
        if ((i & 64) == 0) {
            this.f19909g = null;
        } else {
            this.f19909g = wr3Var5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yp2)) {
            return false;
        }
        yp2 yp2Var = (yp2) obj;
        return nz1.m7903b(this.f19903a, yp2Var.f19903a) && nz1.m7903b(this.f19904b, yp2Var.f19904b) && nz1.m7903b(this.f19905c, yp2Var.f19905c) && nz1.m7903b(this.f19906d, yp2Var.f19906d) && nz1.m7903b(this.f19907e, yp2Var.f19907e) && nz1.m7903b(this.f19908f, yp2Var.f19908f) && nz1.m7903b(this.f19909g, yp2Var.f19909g);
    }

    public final int hashCode() {
        he4 he4Var = this.f19903a;
        int iHashCode = (this.f19906d.hashCode() + ((this.f19905c.hashCode() + n32.m7627c(this.f19904b, (he4Var == null ? 0 : he4Var.hashCode()) * 31, 31)) * 31)) * 31;
        wr3 wr3Var = this.f19907e;
        int iHashCode2 = (iHashCode + (wr3Var == null ? 0 : wr3Var.hashCode())) * 31;
        wr3 wr3Var2 = this.f19908f;
        int iHashCode3 = (iHashCode2 + (wr3Var2 == null ? 0 : wr3Var2.hashCode())) * 31;
        wr3 wr3Var3 = this.f19909g;
        return iHashCode3 + (wr3Var3 != null ? wr3Var3.hashCode() : 0);
    }

    public final String toString() {
        return "MusicResponsiveHeaderRenderer(thumbnail=" + this.f19903a + ", buttons=" + this.f19904b + ", title=" + this.f19905c + ", subtitle=" + this.f19906d + ", secondSubtitle=" + this.f19907e + ", straplineTextOne=" + this.f19908f + ", description=" + this.f19909g + ")";
    }
}
