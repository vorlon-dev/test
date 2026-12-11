package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class if3 extends kb1 {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final if3 DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile z93 PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    static {
        if3 if3Var = new if3();
        DEFAULT_INSTANCE = if3Var;
        kb1.m6710j(if3.class, if3Var);
    }

    /* JADX INFO: renamed from: D */
    public static hf3 m4914D() {
        return (hf3) ((ib1) DEFAULT_INSTANCE.mo3380c(5));
    }

    /* JADX INFO: renamed from: l */
    public static void m4915l(if3 if3Var, long j) {
        if3Var.valueCase_ = 4;
        if3Var.value_ = Long.valueOf(j);
    }

    /* JADX INFO: renamed from: m */
    public static void m4916m(if3 if3Var, String str) {
        if3Var.getClass();
        if3Var.valueCase_ = 5;
        if3Var.value_ = str;
    }

    /* JADX INFO: renamed from: n */
    public static void m4917n(if3 if3Var, gf3 gf3Var) {
        if3Var.getClass();
        if3Var.value_ = gf3Var;
        if3Var.valueCase_ = 6;
    }

    /* JADX INFO: renamed from: o */
    public static void m4918o(if3 if3Var, double d) {
        if3Var.valueCase_ = 7;
        if3Var.value_ = Double.valueOf(d);
    }

    /* JADX INFO: renamed from: p */
    public static void m4919p(if3 if3Var, C1454fu c1454fu) {
        if3Var.getClass();
        if3Var.valueCase_ = 8;
        if3Var.value_ = c1454fu;
    }

    /* JADX INFO: renamed from: q */
    public static void m4920q(if3 if3Var, boolean z) {
        if3Var.valueCase_ = 1;
        if3Var.value_ = Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: r */
    public static void m4921r(if3 if3Var, float f) {
        if3Var.valueCase_ = 2;
        if3Var.value_ = Float.valueOf(f);
    }

    /* JADX INFO: renamed from: s */
    public static void m4922s(if3 if3Var, int i) {
        if3Var.valueCase_ = 3;
        if3Var.value_ = Integer.valueOf(i);
    }

    /* JADX INFO: renamed from: v */
    public static if3 m4923v() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: A */
    public final String m4924A() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    /* JADX INFO: renamed from: B */
    public final gf3 m4925B() {
        return this.valueCase_ == 6 ? (gf3) this.value_ : gf3.m4151m();
    }

    /* JADX INFO: renamed from: C */
    public final int m4926C() {
        switch (this.valueCase_) {
            case 0:
                return 9;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            default:
                return 0;
        }
    }

    @Override // p000.kb1
    /* JADX INFO: renamed from: c */
    public final Object mo3380c(int i) {
        z93 jb1Var;
        switch (ba0.m1357C(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new tk3(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", gf3.class});
            case 3:
                return new if3();
            case 4:
                return new hf3(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                z93 z93Var = PARSER;
                if (z93Var != null) {
                    return z93Var;
                }
                synchronized (if3.class) {
                    try {
                        jb1Var = PARSER;
                        if (jb1Var == null) {
                            jb1Var = new jb1();
                            PARSER = jb1Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return jb1Var;
            default:
                qg1.m9196d();
                return null;
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m4927t() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: u */
    public final C1454fu m4928u() {
        return this.valueCase_ == 8 ? (C1454fu) this.value_ : C1454fu.f5401c;
    }

    /* JADX INFO: renamed from: w */
    public final double m4929w() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: x */
    public final float m4930x() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: y */
    public final int m4931y() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: z */
    public final long m4932z() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }
}
