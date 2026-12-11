package p000;

import com.music.innertube.models.NavigationEndpoint$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class xr2 {
    public static final NavigationEndpoint$Companion Companion = new NavigationEndpoint$Companion();

    /* JADX INFO: renamed from: a */
    public final fu4 f19135a;

    /* JADX INFO: renamed from: b */
    public final fu4 f19136b;

    /* JADX INFO: renamed from: c */
    public final C3012xq f19137c;

    /* JADX INFO: renamed from: d */
    public final mu3 f19138d;

    /* JADX INFO: renamed from: e */
    public final sj3 f19139e;

    /* JADX INFO: renamed from: f */
    public final z04 f19140f;

    /* JADX INFO: renamed from: g */
    public final ux0 f19141g;

    /* JADX INFO: renamed from: h */
    public final ip4 f19142h;

    /* JADX INFO: renamed from: i */
    public final wr2 f19143i;

    public /* synthetic */ xr2(int i, fu4 fu4Var, fu4 fu4Var2, C3012xq c3012xq, mu3 mu3Var, sj3 sj3Var, z04 z04Var, ux0 ux0Var, ip4 ip4Var, wr2 wr2Var) {
        if ((i & 1) == 0) {
            this.f19135a = null;
        } else {
            this.f19135a = fu4Var;
        }
        if ((i & 2) == 0) {
            this.f19136b = null;
        } else {
            this.f19136b = fu4Var2;
        }
        if ((i & 4) == 0) {
            this.f19137c = null;
        } else {
            this.f19137c = c3012xq;
        }
        if ((i & 8) == 0) {
            this.f19138d = null;
        } else {
            this.f19138d = mu3Var;
        }
        if ((i & 16) == 0) {
            this.f19139e = null;
        } else {
            this.f19139e = sj3Var;
        }
        if ((i & 32) == 0) {
            this.f19140f = null;
        } else {
            this.f19140f = z04Var;
        }
        if ((i & 64) == 0) {
            this.f19141g = null;
        } else {
            this.f19141g = ux0Var;
        }
        if ((i & 128) == 0) {
            this.f19142h = null;
        } else {
            this.f19142h = ip4Var;
        }
        if ((i & 256) == 0) {
            this.f19143i = null;
        } else {
            this.f19143i = wr2Var;
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m11377a() {
        eu4 eu4Var;
        du4 du4Var;
        fu4 fu4Var = this.f19135a;
        if (fu4Var == null) {
            fu4Var = this.f19136b;
        }
        if (fu4Var == null || (eu4Var = fu4Var.f5415g) == null || (du4Var = eu4Var.f4598a) == null) {
            return null;
        }
        return du4Var.f3916a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xr2)) {
            return false;
        }
        xr2 xr2Var = (xr2) obj;
        return nz1.m7903b(this.f19135a, xr2Var.f19135a) && nz1.m7903b(this.f19136b, xr2Var.f19136b) && nz1.m7903b(this.f19137c, xr2Var.f19137c) && nz1.m7903b(this.f19138d, xr2Var.f19138d) && nz1.m7903b(this.f19139e, xr2Var.f19139e) && nz1.m7903b(this.f19140f, xr2Var.f19140f) && nz1.m7903b(this.f19141g, xr2Var.f19141g) && nz1.m7903b(this.f19142h, xr2Var.f19142h) && nz1.m7903b(this.f19143i, xr2Var.f19143i);
    }

    public final int hashCode() {
        fu4 fu4Var = this.f19135a;
        int iHashCode = (fu4Var == null ? 0 : fu4Var.hashCode()) * 31;
        fu4 fu4Var2 = this.f19136b;
        int iHashCode2 = (iHashCode + (fu4Var2 == null ? 0 : fu4Var2.hashCode())) * 31;
        C3012xq c3012xq = this.f19137c;
        int iHashCode3 = (iHashCode2 + (c3012xq == null ? 0 : c3012xq.hashCode())) * 31;
        mu3 mu3Var = this.f19138d;
        int iHashCode4 = (iHashCode3 + (mu3Var == null ? 0 : mu3Var.hashCode())) * 31;
        sj3 sj3Var = this.f19139e;
        int iHashCode5 = (iHashCode4 + (sj3Var == null ? 0 : sj3Var.hashCode())) * 31;
        z04 z04Var = this.f19140f;
        int iHashCode6 = (iHashCode5 + (z04Var == null ? 0 : z04Var.f20198b.hashCode())) * 31;
        ux0 ux0Var = this.f19141g;
        int iHashCode7 = (iHashCode6 + (ux0Var == null ? 0 : ux0Var.f17327b.hashCode())) * 31;
        ip4 ip4Var = this.f19142h;
        int iHashCode8 = (iHashCode7 + (ip4Var == null ? 0 : ip4Var.hashCode())) * 31;
        wr2 wr2Var = this.f19143i;
        return iHashCode8 + (wr2Var != null ? wr2Var.hashCode() : 0);
    }

    public final String toString() {
        return "NavigationEndpoint(watchEndpoint=" + this.f19135a + ", watchPlaylistEndpoint=" + this.f19136b + ", browseEndpoint=" + this.f19137c + ", searchEndpoint=" + this.f19138d + ", queueAddEndpoint=" + this.f19139e + ", shareEntityEndpoint=" + this.f19140f + ", feedbackEndpoint=" + this.f19141g + ", urlEndpoint=" + this.f19142h + ", continuationCommand=" + this.f19143i + ")";
    }
}
