package p000;

import com.music.innertube.models.C1040xd62aa617;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class n05 {
    public static final C1040xd62aa617 Companion = new C1040xd62aa617();

    /* JADX INFO: renamed from: a */
    public final i05 f10913a;

    /* JADX INFO: renamed from: b */
    public final g05 f10914b;

    /* JADX INFO: renamed from: c */
    public final m05 f10915c;

    /* JADX INFO: renamed from: d */
    public final xr2 f10916d;

    public /* synthetic */ n05(int i, i05 i05Var, g05 g05Var, m05 m05Var, xr2 xr2Var) {
        if ((i & 1) == 0) {
            this.f10913a = null;
        } else {
            this.f10913a = i05Var;
        }
        if ((i & 2) == 0) {
            this.f10914b = null;
        } else {
            this.f10914b = g05Var;
        }
        if ((i & 4) == 0) {
            this.f10915c = null;
        } else {
            this.f10915c = m05Var;
        }
        if ((i & 8) == 0) {
            this.f10916d = null;
        } else {
            this.f10916d = xr2Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n05)) {
            return false;
        }
        n05 n05Var = (n05) obj;
        return nz1.m7903b(this.f10913a, n05Var.f10913a) && nz1.m7903b(this.f10914b, n05Var.f10914b) && nz1.m7903b(this.f10915c, n05Var.f10915c) && nz1.m7903b(this.f10916d, n05Var.f10916d);
    }

    public final int hashCode() {
        i05 i05Var = this.f10913a;
        int iHashCode = (i05Var == null ? 0 : i05Var.hashCode()) * 31;
        g05 g05Var = this.f10914b;
        int iHashCode2 = (iHashCode + (g05Var == null ? 0 : g05Var.hashCode())) * 31;
        m05 m05Var = this.f10915c;
        int iHashCode3 = (iHashCode2 + (m05Var == null ? 0 : m05Var.hashCode())) * 31;
        xr2 xr2Var = this.f10916d;
        return iHashCode3 + (xr2Var != null ? xr2Var.hashCode() : 0);
    }

    public final String toString() {
        return "VideoOwnerRenderer(thumbnail=" + this.f10913a + ", subscriberCountText=" + this.f10914b + ", title=" + this.f10915c + ", navigationEndpoint=" + this.f10916d + ")";
    }
}
