package p000;

/* JADX INFO: renamed from: qe */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2700qe extends hy4 {

    /* JADX INFO: renamed from: a */
    public final String f14106a;

    /* JADX INFO: renamed from: b */
    public final String f14107b;

    /* JADX INFO: renamed from: c */
    public final String f14108c;

    /* JADX INFO: renamed from: d */
    public final String f14109d;

    /* JADX INFO: renamed from: e */
    public final fu4 f14110e;

    /* JADX INFO: renamed from: f */
    public final fu4 f14111f;

    /* JADX INFO: renamed from: g */
    public final fu4 f14112g;

    public C2700qe(String str, String str2, String str3, String str4, fu4 fu4Var, fu4 fu4Var2, fu4 fu4Var3) {
        str.getClass();
        str2.getClass();
        this.f14106a = str;
        this.f14107b = str2;
        this.f14108c = str3;
        this.f14109d = str4;
        this.f14110e = fu4Var;
        this.f14111f = fu4Var2;
        this.f14112g = fu4Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2700qe)) {
            return false;
        }
        C2700qe c2700qe = (C2700qe) obj;
        return nz1.m7903b(this.f14106a, c2700qe.f14106a) && nz1.m7903b(this.f14107b, c2700qe.f14107b) && nz1.m7903b(this.f14108c, c2700qe.f14108c) && nz1.m7903b(this.f14109d, c2700qe.f14109d) && nz1.m7903b(this.f14110e, c2700qe.f14110e) && nz1.m7903b(this.f14111f, c2700qe.f14111f) && nz1.m7903b(this.f14112g, c2700qe.f14112g);
    }

    public final int hashCode() {
        int iM1367f = ba0.m1367f(this.f14106a.hashCode() * 31, 31, this.f14107b);
        String str = this.f14108c;
        int iHashCode = (iM1367f + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f14109d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        fu4 fu4Var = this.f14110e;
        int iHashCode3 = (iHashCode2 + (fu4Var == null ? 0 : fu4Var.hashCode())) * 31;
        fu4 fu4Var2 = this.f14111f;
        int iHashCode4 = (iHashCode3 + (fu4Var2 == null ? 0 : fu4Var2.hashCode())) * 31;
        fu4 fu4Var3 = this.f14112g;
        return iHashCode4 + (fu4Var3 != null ? fu4Var3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM10666s = vc4.m10666s("ArtistItem(id=", this.f14106a, ", title=", this.f14107b, ", thumbnail=");
        ba0.m1356B(sbM10666s, this.f14108c, ", channelId=", this.f14109d, ", playEndpoint=");
        sbM10666s.append(this.f14110e);
        sbM10666s.append(", shuffleEndpoint=");
        sbM10666s.append(this.f14111f);
        sbM10666s.append(", radioEndpoint=");
        sbM10666s.append(this.f14112g);
        sbM10666s.append(")");
        return sbM10666s.toString();
    }

    public /* synthetic */ C2700qe(String str, String str2, String str3, String str4, fu4 fu4Var, fu4 fu4Var2, int i) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4, (fu4) null, fu4Var, fu4Var2);
    }
}
