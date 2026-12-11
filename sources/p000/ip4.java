package p000;

import com.music.innertube.models.UrlEndpoint$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class ip4 {
    public static final UrlEndpoint$Companion Companion = new UrlEndpoint$Companion();

    /* JADX INFO: renamed from: a */
    public final String f7459a;

    /* JADX INFO: renamed from: b */
    public final String f7460b;

    public /* synthetic */ ip4(int i, String str, String str2) {
        if ((i & 1) == 0) {
            this.f7459a = null;
        } else {
            this.f7459a = str;
        }
        if ((i & 2) == 0) {
            this.f7460b = null;
        } else {
            this.f7460b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ip4)) {
            return false;
        }
        ip4 ip4Var = (ip4) obj;
        return nz1.m7903b(this.f7459a, ip4Var.f7459a) && nz1.m7903b(this.f7460b, ip4Var.f7460b);
    }

    public final int hashCode() {
        String str = this.f7459a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f7460b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return vc4.m10664q("UrlEndpoint(url=", this.f7459a, ", target=", this.f7460b, ")");
    }
}
