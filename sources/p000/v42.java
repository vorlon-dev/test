package p000;

import androidx.webkit.ProxyConfig;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class v42 {
    public static final t42 Companion = new t42();

    /* JADX INFO: renamed from: c */
    public static final v42 f17455c = new v42(null, null);

    /* JADX INFO: renamed from: a */
    public final x42 f17456a;

    /* JADX INFO: renamed from: b */
    public final s42 f17457b;

    public v42(x42 x42Var, mm4 mm4Var) {
        String str;
        this.f17456a = x42Var;
        this.f17457b = mm4Var;
        if ((x42Var == null) == (mm4Var == null)) {
            return;
        }
        if (x42Var == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + x42Var + " requires type to be specified.";
        }
        C0522cg.m1951k(str);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v42)) {
            return false;
        }
        v42 v42Var = (v42) obj;
        return this.f17456a == v42Var.f17456a && nz1.m7903b(this.f17457b, v42Var.f17457b);
    }

    public final int hashCode() {
        x42 x42Var = this.f17456a;
        int iHashCode = (x42Var == null ? 0 : x42Var.hashCode()) * 31;
        s42 s42Var = this.f17457b;
        return iHashCode + (s42Var != null ? s42Var.hashCode() : 0);
    }

    public final String toString() {
        x42 x42Var = this.f17456a;
        int i = x42Var == null ? -1 : u42.f16758a[x42Var.ordinal()];
        if (i == -1) {
            return ProxyConfig.MATCH_ALL_SCHEMES;
        }
        s42 s42Var = this.f17457b;
        if (i == 1) {
            return String.valueOf(s42Var);
        }
        if (i == 2) {
            return "in " + s42Var;
        }
        if (i != 3) {
            C0522cg.m1945e();
            return null;
        }
        return "out " + s42Var;
    }
}
