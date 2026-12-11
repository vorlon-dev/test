package p000;

import com.music.innertube.models.MusicDescriptionShelfRenderer$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class qo2 {
    public static final MusicDescriptionShelfRenderer$Companion Companion = new MusicDescriptionShelfRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final wr3 f14278a;

    /* JADX INFO: renamed from: b */
    public final wr3 f14279b;

    /* JADX INFO: renamed from: c */
    public final wr3 f14280c;

    /* JADX INFO: renamed from: d */
    public final wr3 f14281d;

    public /* synthetic */ qo2(int i, wr3 wr3Var, wr3 wr3Var2, wr3 wr3Var3, wr3 wr3Var4) {
        if (15 != (i & 15)) {
            u30.m10260U(i, 15, po2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f14278a = wr3Var;
        this.f14279b = wr3Var2;
        this.f14280c = wr3Var3;
        this.f14281d = wr3Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qo2)) {
            return false;
        }
        qo2 qo2Var = (qo2) obj;
        return nz1.m7903b(this.f14278a, qo2Var.f14278a) && nz1.m7903b(this.f14279b, qo2Var.f14279b) && nz1.m7903b(this.f14280c, qo2Var.f14280c) && nz1.m7903b(this.f14281d, qo2Var.f14281d);
    }

    public final int hashCode() {
        wr3 wr3Var = this.f14278a;
        int iHashCode = (wr3Var == null ? 0 : wr3Var.hashCode()) * 31;
        wr3 wr3Var2 = this.f14279b;
        int iHashCode2 = (this.f14280c.hashCode() + ((iHashCode + (wr3Var2 == null ? 0 : wr3Var2.hashCode())) * 31)) * 31;
        wr3 wr3Var3 = this.f14281d;
        return iHashCode2 + (wr3Var3 != null ? wr3Var3.hashCode() : 0);
    }

    public final String toString() {
        return "MusicDescriptionShelfRenderer(header=" + this.f14278a + ", subheader=" + this.f14279b + ", description=" + this.f14280c + ", footer=" + this.f14281d + ")";
    }
}
