package p000;

import com.music.innertube.models.C1027x1a622766;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class jz4 {
    public static final C1027x1a622766 Companion = new C1027x1a622766();

    /* JADX INFO: renamed from: a */
    public final String f8815a;

    /* JADX INFO: renamed from: b */
    public final iz4 f8816b;

    public /* synthetic */ jz4(int i, String str, iz4 iz4Var) {
        if ((i & 1) == 0) {
            this.f8815a = null;
        } else {
            this.f8815a = str;
        }
        if ((i & 2) == 0) {
            this.f8816b = null;
        } else {
            this.f8816b = iz4Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jz4)) {
            return false;
        }
        jz4 jz4Var = (jz4) obj;
        return nz1.m7903b(this.f8815a, jz4Var.f8815a) && nz1.m7903b(this.f8816b, jz4Var.f8816b);
    }

    public final int hashCode() {
        String str = this.f8815a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        iz4 iz4Var = this.f8816b;
        return iHashCode + (iz4Var != null ? iz4Var.hashCode() : 0);
    }

    public final String toString() {
        return "ContinuationItemRenderer(trigger=" + this.f8815a + ", continuationEndpoint=" + this.f8816b + ")";
    }
}
