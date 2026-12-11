package p000;

import com.music.innertube.models.response.PlayerResponse$PlaybackTracking$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class xc3 {
    public static final PlayerResponse$PlaybackTracking$Companion Companion = new PlayerResponse$PlaybackTracking$Companion();

    /* JADX INFO: renamed from: a */
    public final uc3 f18894a;

    /* JADX INFO: renamed from: b */
    public final wc3 f18895b;

    /* JADX INFO: renamed from: c */
    public final sc3 f18896c;

    public /* synthetic */ xc3(int i, uc3 uc3Var, wc3 wc3Var, sc3 sc3Var) {
        if (7 != (i & 7)) {
            u30.m10260U(i, 7, qc3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f18894a = uc3Var;
        this.f18895b = wc3Var;
        this.f18896c = sc3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xc3)) {
            return false;
        }
        xc3 xc3Var = (xc3) obj;
        return nz1.m7903b(this.f18894a, xc3Var.f18894a) && nz1.m7903b(this.f18895b, xc3Var.f18895b) && nz1.m7903b(this.f18896c, xc3Var.f18896c);
    }

    public final int hashCode() {
        uc3 uc3Var = this.f18894a;
        int iHashCode = (uc3Var == null ? 0 : uc3Var.hashCode()) * 31;
        wc3 wc3Var = this.f18895b;
        int iHashCode2 = (iHashCode + (wc3Var == null ? 0 : wc3Var.hashCode())) * 31;
        sc3 sc3Var = this.f18896c;
        return iHashCode2 + (sc3Var != null ? sc3Var.hashCode() : 0);
    }

    public final String toString() {
        return "PlaybackTracking(videostatsPlaybackUrl=" + this.f18894a + ", videostatsWatchtimeUrl=" + this.f18895b + ", atrUrl=" + this.f18896c + ")";
    }
}
