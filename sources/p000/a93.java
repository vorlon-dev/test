package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class a93 {

    /* JADX INFO: renamed from: a */
    public final String f163a;

    /* JADX INFO: renamed from: b */
    public final String f164b;

    public a93(String str, String str2) {
        this.f163a = str;
        this.f164b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a93)) {
            return false;
        }
        a93 a93Var = (a93) obj;
        return nz1.m7903b(this.f163a, a93Var.f163a) && nz1.m7903b(this.f164b, a93Var.f164b);
    }

    public final int hashCode() {
        String str = this.f163a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f164b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return vc4.m10664q("LibraryFeedbackTokens(addToken=", this.f163a, ", removeToken=", this.f164b, ")");
    }
}
