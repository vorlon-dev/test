package p000;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tb4 {
    public static final sb4 Companion = new sb4();

    /* JADX INFO: renamed from: a */
    public final String f16020a;

    /* JADX INFO: renamed from: b */
    public final String f16021b;

    /* JADX INFO: renamed from: c */
    public final boolean f16022c;

    /* JADX INFO: renamed from: d */
    public final int f16023d;

    /* JADX INFO: renamed from: e */
    public final String f16024e;

    /* JADX INFO: renamed from: f */
    public final int f16025f;

    /* JADX INFO: renamed from: g */
    public final int f16026g;

    public tb4(int i, String str, String str2, String str3, boolean z, int i2) {
        this.f16020a = str;
        this.f16021b = str2;
        this.f16022c = z;
        this.f16023d = i;
        this.f16024e = str3;
        this.f16025f = i2;
        Locale locale = Locale.US;
        locale.getClass();
        String upperCase = str2.toUpperCase(locale);
        upperCase.getClass();
        this.f16026g = o74.m7975V0(upperCase, "INT", false) ? 3 : (o74.m7975V0(upperCase, "CHAR", false) || o74.m7975V0(upperCase, "CLOB", false) || o74.m7975V0(upperCase, "TEXT", false)) ? 2 : o74.m7975V0(upperCase, "BLOB", false) ? 5 : (o74.m7975V0(upperCase, "REAL", false) || o74.m7975V0(upperCase, "FLOA", false) || o74.m7975V0(upperCase, "DOUB", false)) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof tb4)) {
                return false;
            }
            tb4 tb4Var = (tb4) obj;
            String str = tb4Var.f16024e;
            int i = tb4Var.f16025f;
            if (this.f16023d != tb4Var.f16023d || !this.f16020a.equals(tb4Var.f16020a) || this.f16022c != tb4Var.f16022c) {
                return false;
            }
            String str2 = this.f16024e;
            int i2 = this.f16025f;
            if (i2 == 1 && i == 2 && str2 != null) {
                Companion.getClass();
                if (!sb4.m9804a(str2, str)) {
                    return false;
                }
            }
            if (i2 == 2 && i == 1 && str != null) {
                Companion.getClass();
                if (!sb4.m9804a(str, str2)) {
                    return false;
                }
            }
            if (i2 != 0 && i2 == i) {
                if (str2 != null) {
                    Companion.getClass();
                    if (!sb4.m9804a(str2, str)) {
                        return false;
                    }
                } else if (str != null) {
                    return false;
                }
            }
            if (this.f16026g != tb4Var.f16026g) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.f16020a.hashCode() * 31) + this.f16026g) * 31) + (this.f16022c ? 1231 : 1237)) * 31) + this.f16023d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Column{name='");
        sb.append(this.f16020a);
        sb.append("', type='");
        sb.append(this.f16021b);
        sb.append("', affinity='");
        sb.append(this.f16026g);
        sb.append("', notNull=");
        sb.append(this.f16022c);
        sb.append(", primaryKeyPosition=");
        sb.append(this.f16023d);
        sb.append(", defaultValue='");
        String str = this.f16024e;
        if (str == null) {
            str = "undefined";
        }
        return vc4.m10665r(sb, str, "'}");
    }
}
