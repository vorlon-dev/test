package p000;

import com.music.innertube.models.Button$ButtonRenderer$Companion;

/* JADX INFO: renamed from: ot */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C2627ot {
    public static final Button$ButtonRenderer$Companion Companion = new Button$ButtonRenderer$Companion();

    /* JADX INFO: renamed from: a */
    public final wr3 f12895a;

    /* JADX INFO: renamed from: b */
    public final xr2 f12896b;

    /* JADX INFO: renamed from: c */
    public final xr2 f12897c;

    /* JADX INFO: renamed from: d */
    public final dq1 f12898d;

    public /* synthetic */ C2627ot(int i, wr3 wr3Var, xr2 xr2Var, xr2 xr2Var2, dq1 dq1Var) {
        if (15 != (i & 15)) {
            u30.m10260U(i, 15, C2576nt.INSTANCE.getDescriptor());
            throw null;
        }
        this.f12895a = wr3Var;
        this.f12896b = xr2Var;
        this.f12897c = xr2Var2;
        this.f12898d = dq1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2627ot)) {
            return false;
        }
        C2627ot c2627ot = (C2627ot) obj;
        return nz1.m7903b(this.f12895a, c2627ot.f12895a) && nz1.m7903b(this.f12896b, c2627ot.f12896b) && nz1.m7903b(this.f12897c, c2627ot.f12897c) && nz1.m7903b(this.f12898d, c2627ot.f12898d);
    }

    public final int hashCode() {
        int iHashCode = this.f12895a.hashCode() * 31;
        xr2 xr2Var = this.f12896b;
        int iHashCode2 = (iHashCode + (xr2Var == null ? 0 : xr2Var.hashCode())) * 31;
        xr2 xr2Var2 = this.f12897c;
        int iHashCode3 = (iHashCode2 + (xr2Var2 == null ? 0 : xr2Var2.hashCode())) * 31;
        dq1 dq1Var = this.f12898d;
        return iHashCode3 + (dq1Var != null ? dq1Var.f3861a.hashCode() : 0);
    }

    public final String toString() {
        return "ButtonRenderer(text=" + this.f12895a + ", navigationEndpoint=" + this.f12896b + ", command=" + this.f12897c + ", icon=" + this.f12898d + ")";
    }
}
