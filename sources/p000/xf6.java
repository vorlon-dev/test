package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xf6 implements ye6 {

    /* JADX INFO: renamed from: a */
    public final ye6 f18932a;

    /* JADX INFO: renamed from: b */
    public final Object f18933b;

    public xf6(ye6 ye6Var, Object obj) {
        this.f18932a = ye6Var;
        w95.m10912G(obj, "log site qualifier");
        this.f18933b = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xf6)) {
            return false;
        }
        xf6 xf6Var = (xf6) obj;
        return this.f18932a.equals(xf6Var.f18932a) && this.f18933b.equals(xf6Var.f18933b);
    }

    public final int hashCode() {
        return this.f18933b.hashCode() ^ this.f18932a.hashCode();
    }

    public final String toString() {
        String string = this.f18932a.toString();
        int length = string.length();
        String string2 = this.f18933b.toString();
        StringBuilder sb = new StringBuilder(length + 47 + string2.length() + 3);
        ba0.m1356B(sb, "SpecializedLogSiteKey{ delegate='", string, "', qualifier='", string2);
        sb.append("' }");
        return sb.toString();
    }
}
