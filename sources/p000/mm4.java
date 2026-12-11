package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mm4 implements s42 {
    public static final lm4 Companion = new lm4();

    /* JADX INFO: renamed from: a */
    public final e42 f10696a;

    /* JADX INFO: renamed from: b */
    public final List f10697b;

    /* JADX INFO: renamed from: c */
    public final int f10698c;

    public mm4(e42 e42Var, List list, int i) {
        e42Var.getClass();
        list.getClass();
        this.f10696a = e42Var;
        this.f10697b = list;
        this.f10698c = i;
    }

    @Override // p000.s42
    /* JADX INFO: renamed from: a */
    public final boolean mo7533a() {
        return (this.f10698c & 1) != 0;
    }

    @Override // p000.s42
    /* JADX INFO: renamed from: b */
    public final e42 mo7534b() {
        return this.f10696a;
    }

    /* JADX INFO: renamed from: c */
    public final String m7535c(boolean z) {
        String name;
        e42 e42Var = this.f10696a;
        d42 d42Var = e42Var instanceof d42 ? (d42) e42Var : null;
        Class clsM7202A = d42Var != null ? lh0.m7202A(d42Var) : null;
        if (clsM7202A == null) {
            name = e42Var.toString();
        } else if ((this.f10698c & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (!clsM7202A.isArray()) {
            name = (z && clsM7202A.isPrimitive()) ? lh0.m7203B((d42) e42Var).getName() : clsM7202A.getName();
        } else if (clsM7202A.equals(boolean[].class)) {
            name = "kotlin.BooleanArray";
        } else if (clsM7202A.equals(char[].class)) {
            name = "kotlin.CharArray";
        } else if (clsM7202A.equals(byte[].class)) {
            name = "kotlin.ByteArray";
        } else if (clsM7202A.equals(short[].class)) {
            name = "kotlin.ShortArray";
        } else if (clsM7202A.equals(int[].class)) {
            name = "kotlin.IntArray";
        } else if (clsM7202A.equals(float[].class)) {
            name = "kotlin.FloatArray";
        } else if (clsM7202A.equals(long[].class)) {
            name = "kotlin.LongArray";
        } else {
            name = clsM7202A.equals(double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
        }
        return ba0.m1375n(name, this.f10697b.isEmpty() ? "" : h10.m4367I0(this.f10697b, ", ", "<", ">", new rd2(this), 24), mo7533a() ? "?" : "");
    }

    @Override // p000.s42
    /* JADX INFO: renamed from: d */
    public final List mo7536d() {
        return this.f10697b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mm4)) {
            return false;
        }
        mm4 mm4Var = (mm4) obj;
        return nz1.m7903b(this.f10696a, mm4Var.f10696a) && nz1.m7903b(this.f10697b, mm4Var.f10697b) && this.f10698c == mm4Var.f10698c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f10698c) + n32.m7627c(this.f10697b, this.f10696a.hashCode() * 31, 31);
    }

    public final String toString() {
        return m7535c(false).concat(" (Kotlin reflection is not available)");
    }
}
