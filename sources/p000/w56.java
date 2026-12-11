package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class w56 extends hy5 {

    /* JADX INFO: renamed from: a */
    public final int f18072a;

    /* JADX INFO: renamed from: b */
    public final int f18073b;

    /* JADX INFO: renamed from: c */
    public final qo5 f18074c;

    public w56(int i, int i2, qo5 qo5Var) {
        this.f18072a = i;
        this.f18073b = i2;
        this.f18074c = qo5Var;
    }

    /* JADX INFO: renamed from: b */
    public static o36 m10841b() {
        o36 o36Var = new o36(3);
        o36Var.f11581b = null;
        o36Var.f11583d = null;
        o36Var.f11582c = qo5.f14289H;
        return o36Var;
    }

    @Override // p000.um5
    /* JADX INFO: renamed from: a */
    public final boolean mo2830a() {
        return this.f18074c != qo5.f14289H;
    }

    /* JADX INFO: renamed from: c */
    public final int m10842c() {
        qo5 qo5Var = qo5.f14289H;
        int i = this.f18073b;
        qo5 qo5Var2 = this.f18074c;
        if (qo5Var2 == qo5Var) {
            return i;
        }
        if (qo5Var2 == qo5.f14286E) {
            return i + 5;
        }
        if (qo5Var2 == qo5.f14287F) {
            return i + 5;
        }
        if (qo5Var2 == qo5.f14288G) {
            return i + 5;
        }
        C0522cg.m1953m("Unknown variant");
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w56)) {
            return false;
        }
        w56 w56Var = (w56) obj;
        return w56Var.f18072a == this.f18072a && w56Var.m10842c() == m10842c() && w56Var.f18074c == this.f18074c;
    }

    public final int hashCode() {
        return Objects.hash(w56.class, Integer.valueOf(this.f18072a), Integer.valueOf(this.f18073b), this.f18074c);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f18074c);
        StringBuilder sb = new StringBuilder("AES-CMAC Parameters (variant: ");
        sb.append(strValueOf);
        sb.append(", ");
        sb.append(this.f18073b);
        sb.append("-byte tags, and ");
        return n32.m7630f(this.f18072a, "-byte key)", sb);
    }
}
