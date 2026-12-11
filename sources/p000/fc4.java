package p000;

import com.music.innertube.models.Tabs$Tab$TabRenderer$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class fc4 {
    public static final Tabs$Tab$TabRenderer$Companion Companion = new Tabs$Tab$TabRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final String f4946a;

    /* JADX INFO: renamed from: b */
    public final ec4 f4947b;

    /* JADX INFO: renamed from: c */
    public final xr2 f4948c;

    public /* synthetic */ fc4(int i, String str, ec4 ec4Var, xr2 xr2Var) {
        if (7 != (i & 7)) {
            u30.m10260U(i, 7, cc4.INSTANCE.getDescriptor());
            throw null;
        }
        this.f4946a = str;
        this.f4947b = ec4Var;
        this.f4948c = xr2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fc4)) {
            return false;
        }
        fc4 fc4Var = (fc4) obj;
        return nz1.m7903b(this.f4946a, fc4Var.f4946a) && nz1.m7903b(this.f4947b, fc4Var.f4947b) && nz1.m7903b(this.f4948c, fc4Var.f4948c);
    }

    public final int hashCode() {
        String str = this.f4946a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ec4 ec4Var = this.f4947b;
        int iHashCode2 = (iHashCode + (ec4Var == null ? 0 : ec4Var.hashCode())) * 31;
        xr2 xr2Var = this.f4948c;
        return iHashCode2 + (xr2Var != null ? xr2Var.hashCode() : 0);
    }

    public final String toString() {
        return "TabRenderer(title=" + this.f4946a + ", content=" + this.f4947b + ", endpoint=" + this.f4948c + ")";
    }
}
