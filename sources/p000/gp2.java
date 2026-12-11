package p000;

import com.music.innertube.models.MusicNavigationButtonRenderer$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class gp2 {
    public static final MusicNavigationButtonRenderer$Companion Companion = new MusicNavigationButtonRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final wr3 f6057a;

    /* JADX INFO: renamed from: b */
    public final fp2 f6058b;

    /* JADX INFO: renamed from: c */
    public final dp2 f6059c;

    /* JADX INFO: renamed from: d */
    public final xr2 f6060d;

    public /* synthetic */ gp2(int i, wr3 wr3Var, fp2 fp2Var, dp2 dp2Var, xr2 xr2Var) {
        if (15 != (i & 15)) {
            u30.m10260U(i, 15, bp2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f6057a = wr3Var;
        this.f6058b = fp2Var;
        this.f6059c = dp2Var;
        this.f6060d = xr2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gp2)) {
            return false;
        }
        gp2 gp2Var = (gp2) obj;
        return nz1.m7903b(this.f6057a, gp2Var.f6057a) && nz1.m7903b(this.f6058b, gp2Var.f6058b) && nz1.m7903b(this.f6059c, gp2Var.f6059c) && nz1.m7903b(this.f6060d, gp2Var.f6060d);
    }

    public final int hashCode() {
        int iHashCode = this.f6057a.hashCode() * 31;
        fp2 fp2Var = this.f6058b;
        int iHashCode2 = (iHashCode + (fp2Var == null ? 0 : Long.hashCode(fp2Var.f5304a))) * 31;
        dp2 dp2Var = this.f6059c;
        return this.f6060d.hashCode() + ((iHashCode2 + (dp2Var != null ? dp2Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "MusicNavigationButtonRenderer(buttonText=" + this.f6057a + ", solid=" + this.f6058b + ", iconStyle=" + this.f6059c + ", clickCommand=" + this.f6060d + ")";
    }
}
