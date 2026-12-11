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
public final class fy0 {

    /* JADX INFO: renamed from: b */
    public static final fy0 f5447b;

    /* JADX INFO: renamed from: c */
    public static final fy0 f5448c;

    /* JADX INFO: renamed from: d */
    public static final fy0[] f5449d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ fy0[] f5450e;

    /* JADX INFO: renamed from: a */
    public final int f5451a;

    /* JADX INFO: Fake field, exist only in values array */
    fy0 EF0;

    static {
        d12 d12Var = d12.DOUBLE;
        fy0 fy0Var = new fy0("DOUBLE", 0, 0, 1, d12Var);
        d12 d12Var2 = d12.FLOAT;
        fy0 fy0Var2 = new fy0("FLOAT", 1, 1, 1, d12Var2);
        d12 d12Var3 = d12.LONG;
        fy0 fy0Var3 = new fy0("INT64", 2, 2, 1, d12Var3);
        fy0 fy0Var4 = new fy0("UINT64", 3, 3, 1, d12Var3);
        d12 d12Var4 = d12.INT;
        fy0 fy0Var5 = new fy0("INT32", 4, 4, 1, d12Var4);
        fy0 fy0Var6 = new fy0("FIXED64", 5, 5, 1, d12Var3);
        fy0 fy0Var7 = new fy0("FIXED32", 6, 6, 1, d12Var4);
        d12 d12Var5 = d12.BOOLEAN;
        fy0 fy0Var8 = new fy0("BOOL", 7, 7, 1, d12Var5);
        d12 d12Var6 = d12.STRING;
        fy0 fy0Var9 = new fy0("STRING", 8, 8, 1, d12Var6);
        d12 d12Var7 = d12.MESSAGE;
        fy0 fy0Var10 = new fy0("MESSAGE", 9, 9, 1, d12Var7);
        d12 d12Var8 = d12.BYTE_STRING;
        fy0 fy0Var11 = new fy0("BYTES", 10, 10, 1, d12Var8);
        fy0 fy0Var12 = new fy0("UINT32", 11, 11, 1, d12Var4);
        d12 d12Var9 = d12.ENUM;
        fy0 fy0Var13 = new fy0("ENUM", 12, 12, 1, d12Var9);
        fy0 fy0Var14 = new fy0("SFIXED32", 13, 13, 1, d12Var4);
        fy0 fy0Var15 = new fy0("SFIXED64", 14, 14, 1, d12Var3);
        fy0 fy0Var16 = new fy0("SINT32", 15, 15, 1, d12Var4);
        fy0 fy0Var17 = new fy0("SINT64", 16, 16, 1, d12Var3);
        fy0 fy0Var18 = new fy0("GROUP", 17, 17, 1, d12Var7);
        fy0 fy0Var19 = new fy0("DOUBLE_LIST", 18, 18, 2, d12Var);
        fy0 fy0Var20 = new fy0("FLOAT_LIST", 19, 19, 2, d12Var2);
        fy0 fy0Var21 = new fy0("INT64_LIST", 20, 20, 2, d12Var3);
        fy0 fy0Var22 = new fy0("UINT64_LIST", 21, 21, 2, d12Var3);
        fy0 fy0Var23 = new fy0("INT32_LIST", 22, 22, 2, d12Var4);
        fy0 fy0Var24 = new fy0("FIXED64_LIST", 23, 23, 2, d12Var3);
        fy0 fy0Var25 = new fy0("FIXED32_LIST", 24, 24, 2, d12Var4);
        fy0 fy0Var26 = new fy0("BOOL_LIST", 25, 25, 2, d12Var5);
        fy0 fy0Var27 = new fy0("STRING_LIST", 26, 26, 2, d12Var6);
        fy0 fy0Var28 = new fy0("MESSAGE_LIST", 27, 27, 2, d12Var7);
        fy0 fy0Var29 = new fy0("BYTES_LIST", 28, 28, 2, d12Var8);
        fy0 fy0Var30 = new fy0("UINT32_LIST", 29, 29, 2, d12Var4);
        fy0 fy0Var31 = new fy0("ENUM_LIST", 30, 30, 2, d12Var9);
        fy0 fy0Var32 = new fy0("SFIXED32_LIST", 31, 31, 2, d12Var4);
        fy0 fy0Var33 = new fy0("SFIXED64_LIST", 32, 32, 2, d12Var3);
        fy0 fy0Var34 = new fy0("SINT32_LIST", 33, 33, 2, d12Var4);
        fy0 fy0Var35 = new fy0("SINT64_LIST", 34, 34, 2, d12Var3);
        fy0 fy0Var36 = new fy0("DOUBLE_LIST_PACKED", 35, 35, 3, d12Var);
        f5447b = fy0Var36;
        fy0 fy0Var37 = new fy0("FLOAT_LIST_PACKED", 36, 36, 3, d12Var2);
        fy0 fy0Var38 = new fy0("INT64_LIST_PACKED", 37, 37, 3, d12Var3);
        fy0 fy0Var39 = new fy0("UINT64_LIST_PACKED", 38, 38, 3, d12Var3);
        fy0 fy0Var40 = new fy0("INT32_LIST_PACKED", 39, 39, 3, d12Var4);
        fy0 fy0Var41 = new fy0("FIXED64_LIST_PACKED", 40, 40, 3, d12Var3);
        fy0 fy0Var42 = new fy0("FIXED32_LIST_PACKED", 41, 41, 3, d12Var4);
        fy0 fy0Var43 = new fy0("BOOL_LIST_PACKED", 42, 42, 3, d12Var5);
        fy0 fy0Var44 = new fy0("UINT32_LIST_PACKED", 43, 43, 3, d12Var4);
        fy0 fy0Var45 = new fy0("ENUM_LIST_PACKED", 44, 44, 3, d12Var9);
        fy0 fy0Var46 = new fy0("SFIXED32_LIST_PACKED", 45, 45, 3, d12Var4);
        fy0 fy0Var47 = new fy0("SFIXED64_LIST_PACKED", 46, 46, 3, d12Var3);
        fy0 fy0Var48 = new fy0("SINT32_LIST_PACKED", 47, 47, 3, d12Var4);
        fy0 fy0Var49 = new fy0("SINT64_LIST_PACKED", 48, 48, 3, d12Var3);
        f5448c = fy0Var49;
        f5450e = new fy0[]{fy0Var, fy0Var2, fy0Var3, fy0Var4, fy0Var5, fy0Var6, fy0Var7, fy0Var8, fy0Var9, fy0Var10, fy0Var11, fy0Var12, fy0Var13, fy0Var14, fy0Var15, fy0Var16, fy0Var17, fy0Var18, fy0Var19, fy0Var20, fy0Var21, fy0Var22, fy0Var23, fy0Var24, fy0Var25, fy0Var26, fy0Var27, fy0Var28, fy0Var29, fy0Var30, fy0Var31, fy0Var32, fy0Var33, fy0Var34, fy0Var35, fy0Var36, fy0Var37, fy0Var38, fy0Var39, fy0Var40, fy0Var41, fy0Var42, fy0Var43, fy0Var44, fy0Var45, fy0Var46, fy0Var47, fy0Var48, fy0Var49, new fy0("GROUP_LIST", 49, 49, 2, d12Var7), new fy0("MAP", 50, 50, 4, d12.VOID)};
        fy0[] fy0VarArrValues = values();
        f5449d = new fy0[fy0VarArrValues.length];
        for (fy0 fy0Var50 : fy0VarArrValues) {
            f5449d[fy0Var50.f5451a] = fy0Var50;
        }
    }

    public fy0(String str, int i, int i2, int i3, d12 d12Var) {
        super(str, i);
        this.f5451a = i2;
        int iM1357C = ba0.m1357C(i3);
        if (iM1357C == 1 || iM1357C == 3) {
            d12Var.getClass();
        }
        if (i3 == 1) {
            d12Var.ordinal();
        }
    }

    public static fy0 valueOf(String str) {
        return (fy0) Enum.valueOf(fy0.class, str);
    }

    public static fy0[] values() {
        return (fy0[]) f5450e.clone();
    }
}
