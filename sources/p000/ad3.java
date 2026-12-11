package p000;

import com.music.innertube.models.response.PlayerResponse$PlayerConfig$AudioConfig$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class ad3 {
    public static final PlayerResponse$PlayerConfig$AudioConfig$Companion Companion = new PlayerResponse$PlayerConfig$AudioConfig$Companion();

    /* JADX INFO: renamed from: a */
    public final Double f213a;

    /* JADX INFO: renamed from: b */
    public final Double f214b;

    public /* synthetic */ ad3(int i, Double d, Double d2) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, zc3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f213a = d;
        this.f214b = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ad3)) {
            return false;
        }
        ad3 ad3Var = (ad3) obj;
        return nz1.m7903b(this.f213a, ad3Var.f213a) && nz1.m7903b(this.f214b, ad3Var.f214b);
    }

    public final int hashCode() {
        Double d = this.f213a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Double d2 = this.f214b;
        return iHashCode + (d2 != null ? d2.hashCode() : 0);
    }

    public final String toString() {
        return "AudioConfig(loudnessDb=" + this.f213a + ", perceptualLoudnessDb=" + this.f214b + ")";
    }
}
