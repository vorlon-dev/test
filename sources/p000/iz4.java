package p000;

import com.music.innertube.models.C1028x6dc85d1a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class iz4 {
    public static final C1028x6dc85d1a Companion = new C1028x6dc85d1a();

    /* JADX INFO: renamed from: a */
    public final String f7672a;

    /* JADX INFO: renamed from: b */
    public final hz4 f7673b;

    public /* synthetic */ iz4(int i, String str, hz4 hz4Var) {
        if ((i & 1) == 0) {
            this.f7672a = null;
        } else {
            this.f7672a = str;
        }
        if ((i & 2) == 0) {
            this.f7673b = null;
        } else {
            this.f7673b = hz4Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iz4)) {
            return false;
        }
        iz4 iz4Var = (iz4) obj;
        return nz1.m7903b(this.f7672a, iz4Var.f7672a) && nz1.m7903b(this.f7673b, iz4Var.f7673b);
    }

    public final int hashCode() {
        String str = this.f7672a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        hz4 hz4Var = this.f7673b;
        return iHashCode + (hz4Var != null ? hz4Var.hashCode() : 0);
    }

    public final String toString() {
        return "ContinuationEndpoint(clickTrackingParams=" + this.f7672a + ", continuationCommand=" + this.f7673b + ")";
    }
}
