package p000;

import com.music.innertube.models.response.BrowseResponse$Header$Companion;

/* JADX INFO: renamed from: as */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class C0443as {
    public static final BrowseResponse$Header$Companion Companion = new BrowseResponse$Header$Companion();

    /* JADX INFO: renamed from: a */
    public final C2844tr f1065a;

    /* JADX INFO: renamed from: b */
    public final so2 f1066b;

    /* JADX INFO: renamed from: c */
    public final yo2 f1067c;

    /* JADX INFO: renamed from: d */
    public final C3104zr f1068d;

    /* JADX INFO: renamed from: e */
    public final C2574nr f1069e;

    public /* synthetic */ C0443as(int i, C2844tr c2844tr, so2 so2Var, yo2 yo2Var, C3104zr c3104zr, C2574nr c2574nr) {
        if (31 != (i & 31)) {
            u30.m10260U(i, 31, C2379jr.INSTANCE.getDescriptor());
            throw null;
        }
        this.f1065a = c2844tr;
        this.f1066b = so2Var;
        this.f1067c = yo2Var;
        this.f1068d = c3104zr;
        this.f1069e = c2574nr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0443as)) {
            return false;
        }
        C0443as c0443as = (C0443as) obj;
        return nz1.m7903b(this.f1065a, c0443as.f1065a) && nz1.m7903b(this.f1066b, c0443as.f1066b) && nz1.m7903b(this.f1067c, c0443as.f1067c) && nz1.m7903b(this.f1068d, c0443as.f1068d) && nz1.m7903b(this.f1069e, c0443as.f1069e);
    }

    public final int hashCode() {
        C2844tr c2844tr = this.f1065a;
        int iHashCode = (c2844tr == null ? 0 : c2844tr.hashCode()) * 31;
        so2 so2Var = this.f1066b;
        int iHashCode2 = (iHashCode + (so2Var == null ? 0 : so2Var.hashCode())) * 31;
        yo2 yo2Var = this.f1067c;
        int iHashCode3 = (iHashCode2 + (yo2Var == null ? 0 : yo2Var.hashCode())) * 31;
        C3104zr c3104zr = this.f1068d;
        int iHashCode4 = (iHashCode3 + (c3104zr == null ? 0 : c3104zr.hashCode())) * 31;
        C2574nr c2574nr = this.f1069e;
        return iHashCode4 + (c2574nr != null ? c2574nr.hashCode() : 0);
    }

    public final String toString() {
        return "Header(musicImmersiveHeaderRenderer=" + this.f1065a + ", musicDetailHeaderRenderer=" + this.f1066b + ", musicEditablePlaylistDetailHeaderRenderer=" + this.f1067c + ", musicVisualHeaderRenderer=" + this.f1068d + ", musicHeaderRenderer=" + this.f1069e + ")";
    }
}
