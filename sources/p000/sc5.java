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
/* JADX INFO: loaded from: classes.dex */
public final class sc5 {

    /* JADX INFO: renamed from: c */
    public static final sc5 f15359c;

    /* JADX INFO: renamed from: d */
    public static final sc5 f15360d;

    /* JADX INFO: renamed from: e */
    public static final sc5 f15361e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ sc5[] f15362f;

    /* JADX INFO: renamed from: a */
    public final uc5 f15363a;

    /* JADX INFO: renamed from: b */
    public final int f15364b;

    /* JADX INFO: Fake field, exist only in values array */
    sc5 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    sc5 EF2;

    /* JADX INFO: Fake field, exist only in values array */
    sc5 EF0;

    static {
        sc5 sc5Var = new sc5("DOUBLE", 0, uc5.f16898d, 1);
        sc5 sc5Var2 = new sc5("FLOAT", 1, uc5.f16897c, 5);
        uc5 uc5Var = uc5.f16896b;
        sc5 sc5Var3 = new sc5("INT64", 2, uc5Var, 0);
        sc5 sc5Var4 = new sc5("UINT64", 3, uc5Var, 0);
        uc5 uc5Var2 = uc5.f16895a;
        sc5 sc5Var5 = new sc5("INT32", 4, uc5Var2, 0);
        sc5 sc5Var6 = new sc5("FIXED64", 5, uc5Var, 1);
        sc5 sc5Var7 = new sc5("FIXED32", 6, uc5Var2, 5);
        sc5 sc5Var8 = new sc5("BOOL", 7, uc5.f16899e, 0);
        sc5 sc5Var9 = new sc5("STRING", 8, uc5.f16900f, 2);
        f15359c = sc5Var9;
        uc5 uc5Var3 = uc5.f16903x;
        sc5 sc5Var10 = new sc5("GROUP", 9, uc5Var3, 3);
        f15360d = sc5Var10;
        sc5 sc5Var11 = new sc5("MESSAGE", 10, uc5Var3, 2);
        f15361e = sc5Var11;
        f15362f = new sc5[]{sc5Var, sc5Var2, sc5Var3, sc5Var4, sc5Var5, sc5Var6, sc5Var7, sc5Var8, sc5Var9, sc5Var10, sc5Var11, new sc5("BYTES", 11, uc5.f16901v, 2), new sc5("UINT32", 12, uc5Var2, 0), new sc5("ENUM", 13, uc5.f16902w, 0), new sc5("SFIXED32", 14, uc5Var2, 5), new sc5("SFIXED64", 15, uc5Var, 1), new sc5("SINT32", 16, uc5Var2, 0), new sc5("SINT64", 17, uc5Var, 0)};
    }

    public sc5(String str, int i, uc5 uc5Var, int i2) {
        super(str, i);
        this.f15363a = uc5Var;
        this.f15364b = i2;
    }

    public static sc5[] values() {
        return (sc5[]) f15362f.clone();
    }
}
