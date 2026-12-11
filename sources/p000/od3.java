package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class od3 extends hy4 {

    /* JADX INFO: renamed from: a */
    public final String f11748a;

    /* JADX INFO: renamed from: b */
    public final String f11749b;

    /* JADX INFO: renamed from: c */
    public final C2657pe f11750c;

    /* JADX INFO: renamed from: d */
    public final String f11751d;

    /* JADX INFO: renamed from: e */
    public final String f11752e;

    /* JADX INFO: renamed from: f */
    public final fu4 f11753f;

    /* JADX INFO: renamed from: g */
    public final fu4 f11754g;

    /* JADX INFO: renamed from: h */
    public final fu4 f11755h;

    /* JADX INFO: renamed from: i */
    public final boolean f11756i;

    public od3(String str, String str2, C2657pe c2657pe, String str3, String str4, fu4 fu4Var, fu4 fu4Var2, fu4 fu4Var3, boolean z) {
        str.getClass();
        str2.getClass();
        this.f11748a = str;
        this.f11749b = str2;
        this.f11750c = c2657pe;
        this.f11751d = str3;
        this.f11752e = str4;
        this.f11753f = fu4Var;
        this.f11754g = fu4Var2;
        this.f11755h = fu4Var3;
        this.f11756i = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof od3)) {
            return false;
        }
        od3 od3Var = (od3) obj;
        return nz1.m7903b(this.f11748a, od3Var.f11748a) && nz1.m7903b(this.f11749b, od3Var.f11749b) && nz1.m7903b(this.f11750c, od3Var.f11750c) && nz1.m7903b(this.f11751d, od3Var.f11751d) && nz1.m7903b(this.f11752e, od3Var.f11752e) && nz1.m7903b(this.f11753f, od3Var.f11753f) && nz1.m7903b(this.f11754g, od3Var.f11754g) && nz1.m7903b(this.f11755h, od3Var.f11755h) && this.f11756i == od3Var.f11756i;
    }

    public final int hashCode() {
        int iM1367f = ba0.m1367f(this.f11748a.hashCode() * 31, 31, this.f11749b);
        C2657pe c2657pe = this.f11750c;
        int iHashCode = (iM1367f + (c2657pe == null ? 0 : c2657pe.hashCode())) * 31;
        String str = this.f11751d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f11752e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        fu4 fu4Var = this.f11753f;
        int iHashCode4 = (iHashCode3 + (fu4Var == null ? 0 : fu4Var.hashCode())) * 31;
        fu4 fu4Var2 = this.f11754g;
        int iHashCode5 = (iHashCode4 + (fu4Var2 == null ? 0 : fu4Var2.hashCode())) * 31;
        fu4 fu4Var3 = this.f11755h;
        return Boolean.hashCode(this.f11756i) + ((iHashCode5 + (fu4Var3 != null ? fu4Var3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbM10666s = vc4.m10666s("PlaylistItem(id=", this.f11748a, ", title=", this.f11749b, ", author=");
        sbM10666s.append(this.f11750c);
        sbM10666s.append(", songCountText=");
        sbM10666s.append(this.f11751d);
        sbM10666s.append(", thumbnail=");
        sbM10666s.append(this.f11752e);
        sbM10666s.append(", playEndpoint=");
        sbM10666s.append(this.f11753f);
        sbM10666s.append(", shuffleEndpoint=");
        sbM10666s.append(this.f11754g);
        sbM10666s.append(", radioEndpoint=");
        sbM10666s.append(this.f11755h);
        sbM10666s.append(", isEditable=");
        sbM10666s.append(this.f11756i);
        sbM10666s.append(")");
        return sbM10666s.toString();
    }
}
