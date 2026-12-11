package p000;

import com.music.innertube.models.response.PlayerResponse$PlayabilityStatus$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class pc3 {
    public static final PlayerResponse$PlayabilityStatus$Companion Companion = new PlayerResponse$PlayabilityStatus$Companion();

    /* JADX INFO: renamed from: a */
    public final String f13330a;

    /* JADX INFO: renamed from: b */
    public final String f13331b;

    public /* synthetic */ pc3(int i, String str, String str2) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, oc3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f13330a = str;
        this.f13331b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pc3)) {
            return false;
        }
        pc3 pc3Var = (pc3) obj;
        return nz1.m7903b(this.f13330a, pc3Var.f13330a) && nz1.m7903b(this.f13331b, pc3Var.f13331b);
    }

    public final int hashCode() {
        int iHashCode = this.f13330a.hashCode() * 31;
        String str = this.f13331b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return vc4.m10664q("PlayabilityStatus(status=", this.f13330a, ", reason=", this.f13331b, ")");
    }
}
