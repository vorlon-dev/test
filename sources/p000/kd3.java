package p000;

import com.music.innertube.models.response.PlayerResponse$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class kd3 {
    public static final PlayerResponse$Companion Companion = new PlayerResponse$Companion();

    /* JADX INFO: renamed from: a */
    public final jp3 f9112a;

    /* JADX INFO: renamed from: b */
    public final pc3 f9113b;

    /* JADX INFO: renamed from: c */
    public final bd3 f9114c;

    /* JADX INFO: renamed from: d */
    public final hd3 f9115d;

    /* JADX INFO: renamed from: e */
    public final jd3 f9116e;

    /* JADX INFO: renamed from: f */
    public final xc3 f9117f;

    public /* synthetic */ kd3(int i, jp3 jp3Var, pc3 pc3Var, bd3 bd3Var, hd3 hd3Var, jd3 jd3Var, xc3 xc3Var) {
        if (63 != (i & 63)) {
            u30.m10260U(i, 63, nc3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f9112a = jp3Var;
        this.f9113b = pc3Var;
        this.f9114c = bd3Var;
        this.f9115d = hd3Var;
        this.f9116e = jd3Var;
        this.f9117f = xc3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kd3)) {
            return false;
        }
        kd3 kd3Var = (kd3) obj;
        return nz1.m7903b(this.f9112a, kd3Var.f9112a) && nz1.m7903b(this.f9113b, kd3Var.f9113b) && nz1.m7903b(this.f9114c, kd3Var.f9114c) && nz1.m7903b(this.f9115d, kd3Var.f9115d) && nz1.m7903b(this.f9116e, kd3Var.f9116e) && nz1.m7903b(this.f9117f, kd3Var.f9117f);
    }

    public final int hashCode() {
        int iHashCode = (this.f9113b.hashCode() + (this.f9112a.hashCode() * 31)) * 31;
        bd3 bd3Var = this.f9114c;
        int iHashCode2 = (iHashCode + (bd3Var == null ? 0 : bd3Var.f1460a.hashCode())) * 31;
        hd3 hd3Var = this.f9115d;
        int iHashCode3 = (iHashCode2 + (hd3Var == null ? 0 : hd3Var.hashCode())) * 31;
        jd3 jd3Var = this.f9116e;
        int iHashCode4 = (iHashCode3 + (jd3Var == null ? 0 : jd3Var.hashCode())) * 31;
        xc3 xc3Var = this.f9117f;
        return iHashCode4 + (xc3Var != null ? xc3Var.hashCode() : 0);
    }

    public final String toString() {
        return "PlayerResponse(responseContext=" + this.f9112a + ", playabilityStatus=" + this.f9113b + ", playerConfig=" + this.f9114c + ", streamingData=" + this.f9115d + ", videoDetails=" + this.f9116e + ", playbackTracking=" + this.f9117f + ")";
    }
}
