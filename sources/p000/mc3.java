package p000;

import com.music.innertube.models.body.PlayerBody$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class mc3 {
    public static final PlayerBody$Companion Companion = new PlayerBody$Companion();

    /* JADX INFO: renamed from: a */
    public final n80 f10483a;

    /* JADX INFO: renamed from: b */
    public final String f10484b;

    /* JADX INFO: renamed from: c */
    public final String f10485c;

    /* JADX INFO: renamed from: d */
    public final jc3 f10486d;

    /* JADX INFO: renamed from: e */
    public final lc3 f10487e;

    /* JADX INFO: renamed from: f */
    public final boolean f10488f;

    /* JADX INFO: renamed from: g */
    public final boolean f10489g;

    public /* synthetic */ mc3(int i, n80 n80Var, String str, String str2, jc3 jc3Var, lc3 lc3Var, boolean z, boolean z2) {
        if (7 != (i & 7)) {
            u30.m10260U(i, 7, fc3.INSTANCE.getDescriptor());
            throw null;
        }
        this.f10483a = n80Var;
        this.f10484b = str;
        this.f10485c = str2;
        if ((i & 8) == 0) {
            this.f10486d = null;
        } else {
            this.f10486d = jc3Var;
        }
        if ((i & 16) == 0) {
            this.f10487e = null;
        } else {
            this.f10487e = lc3Var;
        }
        if ((i & 32) == 0) {
            this.f10488f = true;
        } else {
            this.f10488f = z;
        }
        if ((i & 64) == 0) {
            this.f10489g = true;
        } else {
            this.f10489g = z2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mc3)) {
            return false;
        }
        mc3 mc3Var = (mc3) obj;
        return nz1.m7903b(this.f10483a, mc3Var.f10483a) && nz1.m7903b(this.f10484b, mc3Var.f10484b) && nz1.m7903b(this.f10485c, mc3Var.f10485c) && nz1.m7903b(this.f10486d, mc3Var.f10486d) && nz1.m7903b(this.f10487e, mc3Var.f10487e) && this.f10488f == mc3Var.f10488f && this.f10489g == mc3Var.f10489g;
    }

    public final int hashCode() {
        int iM1367f = ba0.m1367f(this.f10483a.hashCode() * 31, 31, this.f10484b);
        String str = this.f10485c;
        int iHashCode = (iM1367f + (str == null ? 0 : str.hashCode())) * 31;
        jc3 jc3Var = this.f10486d;
        int iHashCode2 = (iHashCode + (jc3Var == null ? 0 : jc3Var.hashCode())) * 31;
        lc3 lc3Var = this.f10487e;
        return Boolean.hashCode(this.f10489g) + n32.m7626b((iHashCode2 + (lc3Var != null ? lc3Var.f9790a.hashCode() : 0)) * 31, 31, this.f10488f);
    }

    public final String toString() {
        return "PlayerBody(context=" + this.f10483a + ", videoId=" + this.f10484b + ", playlistId=" + this.f10485c + ", playbackContext=" + this.f10486d + ", serviceIntegrityDimensions=" + this.f10487e + ", contentCheckOk=" + this.f10488f + ", racyCheckOk=" + this.f10489g + ")";
    }

    public mc3(n80 n80Var, String str, jc3 jc3Var, lc3 lc3Var) {
        str.getClass();
        this.f10483a = n80Var;
        this.f10484b = str;
        this.f10485c = null;
        this.f10486d = jc3Var;
        this.f10487e = lc3Var;
        this.f10488f = true;
        this.f10489g = true;
    }
}
