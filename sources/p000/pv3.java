package p000;

import com.music.innertube.models.C1019x8461f539;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class pv3 {
    public static final C1019x8461f539 Companion = new C1019x8461f539();

    /* JADX INFO: renamed from: a */
    public final boolean f13709a;

    /* JADX INFO: renamed from: b */
    public final xr2 f13710b;

    /* JADX INFO: renamed from: c */
    public final xr2 f13711c;

    /* JADX INFO: renamed from: d */
    public final wr3 f13712d;

    /* JADX INFO: renamed from: e */
    public final String f13713e;

    public /* synthetic */ pv3(int i, boolean z, xr2 xr2Var, xr2 xr2Var2, wr3 wr3Var, String str) {
        if (27 != (i & 27)) {
            u30.m10260U(i, 27, ov3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f13709a = z;
        this.f13710b = xr2Var;
        if ((i & 4) == 0) {
            this.f13711c = null;
        } else {
            this.f13711c = xr2Var2;
        }
        this.f13712d = wr3Var;
        this.f13713e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pv3)) {
            return false;
        }
        pv3 pv3Var = (pv3) obj;
        return this.f13709a == pv3Var.f13709a && nz1.m7903b(this.f13710b, pv3Var.f13710b) && nz1.m7903b(this.f13711c, pv3Var.f13711c) && nz1.m7903b(this.f13712d, pv3Var.f13712d) && nz1.m7903b(this.f13713e, pv3Var.f13713e);
    }

    public final int hashCode() {
        int iHashCode = (this.f13710b.hashCode() + (Boolean.hashCode(this.f13709a) * 31)) * 31;
        xr2 xr2Var = this.f13711c;
        int iHashCode2 = (iHashCode + (xr2Var == null ? 0 : xr2Var.hashCode())) * 31;
        wr3 wr3Var = this.f13712d;
        int iHashCode3 = (iHashCode2 + (wr3Var == null ? 0 : wr3Var.hashCode())) * 31;
        String str = this.f13713e;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChipCloudChipRenderer(isSelected=");
        sb.append(this.f13709a);
        sb.append(", navigationEndpoint=");
        sb.append(this.f13710b);
        sb.append(", onDeselectedCommand=");
        sb.append(this.f13711c);
        sb.append(", text=");
        sb.append(this.f13712d);
        sb.append(", uniqueId=");
        return vc4.m10665r(sb, this.f13713e, ")");
    }
}
