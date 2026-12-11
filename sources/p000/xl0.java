package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xl0 {

    /* JADX INFO: renamed from: a */
    public final mj3 f19046a;

    /* JADX INFO: renamed from: b */
    public final int f19047b;

    /* JADX INFO: renamed from: c */
    public final int f19048c;

    public xl0(mj3 mj3Var, int i, int i2) {
        nz1.m7907f(mj3Var, "Null dependency anInterface.");
        this.f19046a = mj3Var;
        this.f19047b = i;
        this.f19048c = i2;
    }

    /* JADX INFO: renamed from: a */
    public static xl0 m11346a(Class cls) {
        return new xl0(0, 1, cls);
    }

    /* JADX INFO: renamed from: b */
    public static xl0 m11347b(mj3 mj3Var) {
        return new xl0(mj3Var, 1, 0);
    }

    /* JADX INFO: renamed from: c */
    public static xl0 m11348c(Class cls) {
        return new xl0(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xl0)) {
            return false;
        }
        xl0 xl0Var = (xl0) obj;
        return this.f19046a.equals(xl0Var.f19046a) && this.f19047b == xl0Var.f19047b && this.f19048c == xl0Var.f19048c;
    }

    public final int hashCode() {
        return this.f19048c ^ ((((this.f19046a.hashCode() ^ 1000003) * 1000003) ^ this.f19047b) * 1000003);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f19046a);
        sb.append(", type=");
        int i = this.f19047b;
        if (i == 1) {
            str = "required";
        } else {
            str = i == 0 ? "optional" : "set";
        }
        sb.append(str);
        sb.append(", injection=");
        int i2 = this.f19048c;
        if (i2 == 0) {
            str2 = "direct";
        } else if (i2 == 1) {
            str2 = "provider";
        } else {
            if (i2 != 2) {
                C0522cg.m1948h(n32.m7629e(i2, "Unsupported injection: "));
                return null;
            }
            str2 = "deferred";
        }
        return vc4.m10665r(sb, str2, "}");
    }

    public xl0(int i, int i2, Class cls) {
        this(mj3.m7512a(cls), i, i2);
    }
}
