package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ts0 extends at0 {

    /* JADX INFO: renamed from: a */
    public final String f16472a;

    /* JADX INFO: renamed from: b */
    public final String f16473b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f16474c;

    public ts0(String str, String str2, int i) {
        this.f16474c = i;
        oq4.m8561A(str);
        this.f16472a = nz1.m7920z(str);
        if ((str2.startsWith("'") && str2.endsWith("'")) || (str2.startsWith("\"") && str2.endsWith("\""))) {
            oq4.m8614x("Quoted value must have content", str2.length() > 1);
            str2 = str2.substring(1, str2.length() - 1);
        }
        this.f16473b = nz1.m7919y(str2);
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: a */
    public final int mo222a() {
        switch (this.f16474c) {
            case 0:
                return 3;
            case 1:
                return 6;
            case 2:
                return 4;
            case 3:
                return 3;
            default:
                return 4;
        }
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: b */
    public final boolean mo1228b(gq0 gq0Var, gq0 gq0Var2) {
        int i = this.f16474c;
        String str = this.f16473b;
        String str2 = this.f16472a;
        switch (i) {
            case 0:
                return gq0Var2.m11746m(str2) && str.equalsIgnoreCase(gq0Var2.mo6325c(str2));
            case 1:
                return gq0Var2.m11746m(str2) && nz1.m7919y(gq0Var2.mo6325c(str2)).contains(str);
            case 2:
                return gq0Var2.m11746m(str2) && nz1.m7919y(gq0Var2.mo6325c(str2)).endsWith(str);
            case 3:
                return !str.equalsIgnoreCase(gq0Var2.mo6325c(str2));
            default:
                return gq0Var2.m11746m(str2) && nz1.m7919y(gq0Var2.mo6325c(str2)).startsWith(str);
        }
    }

    public final String toString() {
        switch (this.f16474c) {
            case 0:
                return vc4.m10664q("[", this.f16472a, "=", this.f16473b, "]");
            case 1:
                return vc4.m10664q("[", this.f16472a, "*=", this.f16473b, "]");
            case 2:
                return vc4.m10664q("[", this.f16472a, "$=", this.f16473b, "]");
            case 3:
                return vc4.m10664q("[", this.f16472a, "!=", this.f16473b, "]");
            default:
                return vc4.m10664q("[", this.f16472a, "^=", this.f16473b, "]");
        }
    }
}
