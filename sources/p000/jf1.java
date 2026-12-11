package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jf1 {

    /* JADX INFO: renamed from: c */
    public static final jf1 f8387c;

    /* JADX INFO: renamed from: d */
    public static final jf1[] f8388d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ jf1[] f8389e;

    /* JADX INFO: renamed from: a */
    public final int f8390a;

    /* JADX INFO: renamed from: b */
    public final j64 f8391b;

    /* JADX INFO: Fake field, exist only in values array */
    jf1 EF0;

    static {
        j64 j64Var = j64.f8227o;
        jf1 jf1Var = new jf1("NO_ERROR", 0, 0, j64Var);
        j64 j64Var2 = j64.f8226n;
        jf1 jf1Var2 = new jf1("PROTOCOL_ERROR", 1, 1, j64Var2);
        jf1 jf1Var3 = new jf1("INTERNAL_ERROR", 2, 2, j64Var2);
        f8387c = jf1Var3;
        f8389e = new jf1[]{jf1Var, jf1Var2, jf1Var3, new jf1("FLOW_CONTROL_ERROR", 3, 3, j64Var2), new jf1("SETTINGS_TIMEOUT", 4, 4, j64Var2), new jf1("STREAM_CLOSED", 5, 5, j64Var2), new jf1("FRAME_SIZE_ERROR", 6, 6, j64Var2), new jf1("REFUSED_STREAM", 7, 7, j64Var), new jf1("CANCEL", 8, 8, j64.f8218f), new jf1("COMPRESSION_ERROR", 9, 9, j64Var2), new jf1("CONNECT_ERROR", 10, 10, j64Var2), new jf1("ENHANCE_YOUR_CALM", 11, 11, j64.f8223k.m6334h("Bandwidth exhausted")), new jf1("INADEQUATE_SECURITY", 12, 12, j64.f8221i.m6334h("Permission denied as protocol is not secure enough to call")), new jf1("HTTP_1_1_REQUIRED", 13, 13, j64.f8219g)};
        jf1[] jf1VarArrValues = values();
        jf1[] jf1VarArr = new jf1[jf1VarArrValues[jf1VarArrValues.length - 1].f8390a + 1];
        for (jf1 jf1Var4 : jf1VarArrValues) {
            jf1VarArr[jf1Var4.f8390a] = jf1Var4;
        }
        f8388d = jf1VarArr;
    }

    public jf1(String str, int i, int i2, j64 j64Var) {
        super(str, i);
        this.f8390a = i2;
        String str2 = "HTTP/2 error code: " + name();
        this.f8391b = j64Var.m6334h(j64Var.f8231b != null ? vc4.m10665r(n32.m7641q(str2, " ("), j64Var.f8231b, ")") : str2);
    }

    public static jf1 valueOf(String str) {
        return (jf1) Enum.valueOf(jf1.class, str);
    }

    public static jf1[] values() {
        return (jf1[]) f8389e.clone();
    }
}
