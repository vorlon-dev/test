package p000;

import com.music.innertube.models.body.NextBody$Companion;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class zs2 {
    public static final NextBody$Companion Companion = new NextBody$Companion();

    /* JADX INFO: renamed from: a */
    public final n80 f20720a;

    /* JADX INFO: renamed from: b */
    public final String f20721b;

    /* JADX INFO: renamed from: c */
    public final String f20722c;

    /* JADX INFO: renamed from: d */
    public final String f20723d;

    /* JADX INFO: renamed from: e */
    public final Integer f20724e;

    /* JADX INFO: renamed from: f */
    public final String f20725f;

    /* JADX INFO: renamed from: g */
    public final String f20726g;

    public /* synthetic */ zs2(int i, n80 n80Var, String str, String str2, String str3, Integer num, String str4, String str5) {
        if (127 != (i & 127)) {
            u30.m10260U(i, 127, ys2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f20720a = n80Var;
        this.f20721b = str;
        this.f20722c = str2;
        this.f20723d = str3;
        this.f20724e = num;
        this.f20725f = str4;
        this.f20726g = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zs2)) {
            return false;
        }
        zs2 zs2Var = (zs2) obj;
        return nz1.m7903b(this.f20720a, zs2Var.f20720a) && nz1.m7903b(this.f20721b, zs2Var.f20721b) && nz1.m7903b(this.f20722c, zs2Var.f20722c) && nz1.m7903b(this.f20723d, zs2Var.f20723d) && nz1.m7903b(this.f20724e, zs2Var.f20724e) && nz1.m7903b(this.f20725f, zs2Var.f20725f) && nz1.m7903b(this.f20726g, zs2Var.f20726g);
    }

    public final int hashCode() {
        int iHashCode = this.f20720a.hashCode() * 31;
        String str = this.f20721b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f20722c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f20723d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f20724e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.f20725f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f20726g;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NextBody(context=");
        sb.append(this.f20720a);
        sb.append(", videoId=");
        sb.append(this.f20721b);
        sb.append(", playlistId=");
        ba0.m1356B(sb, this.f20722c, ", playlistSetVideoId=", this.f20723d, ", index=");
        sb.append(this.f20724e);
        sb.append(", params=");
        sb.append(this.f20725f);
        sb.append(", continuation=");
        return vc4.m10665r(sb, this.f20726g, ")");
    }

    public zs2(n80 n80Var, String str, String str2, String str3, Integer num, String str4) {
        this.f20720a = n80Var;
        this.f20721b = str;
        this.f20722c = str2;
        this.f20723d = str3;
        this.f20724e = num;
        this.f20725f = str4;
        this.f20726g = null;
    }
}
