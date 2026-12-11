package p000;

import com.music.innertube.models.response.NextResponse$Companion;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class tt2 {
    public static final NextResponse$Companion Companion = new NextResponse$Companion();

    /* JADX INFO: renamed from: e */
    public static final w52[] f16490e = {null, tx3.m10190r(i62.f6985a, new dn2(15)), null, null};

    /* JADX INFO: renamed from: a */
    public final it2 f16491a;

    /* JADX INFO: renamed from: b */
    public final List f16492b;

    /* JADX INFO: renamed from: c */
    public final kt2 f16493c;

    /* JADX INFO: renamed from: d */
    public final xr2 f16494d;

    public /* synthetic */ tt2(int i, it2 it2Var, List list, kt2 kt2Var, xr2 xr2Var) {
        if (13 != (i & 13)) {
            u30.m10260U(i, 13, at2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f16491a = it2Var;
        if ((i & 2) == 0) {
            this.f16492b = null;
        } else {
            this.f16492b = list;
        }
        this.f16493c = kt2Var;
        this.f16494d = xr2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tt2)) {
            return false;
        }
        tt2 tt2Var = (tt2) obj;
        return nz1.m7903b(this.f16491a, tt2Var.f16491a) && nz1.m7903b(this.f16492b, tt2Var.f16492b) && nz1.m7903b(this.f16493c, tt2Var.f16493c) && nz1.m7903b(this.f16494d, tt2Var.f16494d);
    }

    public final int hashCode() {
        int iHashCode = this.f16491a.hashCode() * 31;
        List list = this.f16492b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        kt2 kt2Var = this.f16493c;
        int iHashCode3 = (iHashCode2 + (kt2Var == null ? 0 : kt2Var.f9447a.hashCode())) * 31;
        xr2 xr2Var = this.f16494d;
        return iHashCode3 + (xr2Var != null ? xr2Var.hashCode() : 0);
    }

    public final String toString() {
        return "NextResponse(contents=" + this.f16491a + ", engagementPanels=" + this.f16492b + ", continuationContents=" + this.f16493c + ", currentVideoEndpoint=" + this.f16494d + ")";
    }
}
