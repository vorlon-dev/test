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
public final class v95 {

    /* JADX INFO: renamed from: b */
    public static final v95 f17549b;

    /* JADX INFO: renamed from: c */
    public static final v95 f17550c;

    /* JADX INFO: renamed from: d */
    public static final v95[] f17551d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ v95[] f17552e;

    /* JADX INFO: renamed from: a */
    public final int f17553a;

    /* JADX INFO: Fake field, exist only in values array */
    v95 EF0;

    static {
        qa5 qa5Var = qa5.f14022e;
        v95 v95Var = new v95("DOUBLE", 0, 0, 1, qa5Var);
        qa5 qa5Var2 = qa5.f14021d;
        v95 v95Var2 = new v95("FLOAT", 1, 1, 1, qa5Var2);
        qa5 qa5Var3 = qa5.f14020c;
        v95 v95Var3 = new v95("INT64", 2, 2, 1, qa5Var3);
        v95 v95Var4 = new v95("UINT64", 3, 3, 1, qa5Var3);
        qa5 qa5Var4 = qa5.f14019b;
        v95 v95Var5 = new v95("INT32", 4, 4, 1, qa5Var4);
        v95 v95Var6 = new v95("FIXED64", 5, 5, 1, qa5Var3);
        v95 v95Var7 = new v95("FIXED32", 6, 6, 1, qa5Var4);
        qa5 qa5Var5 = qa5.f14023f;
        v95 v95Var8 = new v95("BOOL", 7, 7, 1, qa5Var5);
        qa5 qa5Var6 = qa5.f14024v;
        v95 v95Var9 = new v95("STRING", 8, 8, 1, qa5Var6);
        qa5 qa5Var7 = qa5.f14027y;
        v95 v95Var10 = new v95("MESSAGE", 9, 9, 1, qa5Var7);
        qa5 qa5Var8 = qa5.f14025w;
        v95 v95Var11 = new v95("BYTES", 10, 10, 1, qa5Var8);
        v95 v95Var12 = new v95("UINT32", 11, 11, 1, qa5Var4);
        qa5 qa5Var9 = qa5.f14026x;
        v95 v95Var13 = new v95("ENUM", 12, 12, 1, qa5Var9);
        v95 v95Var14 = new v95("SFIXED32", 13, 13, 1, qa5Var4);
        v95 v95Var15 = new v95("SFIXED64", 14, 14, 1, qa5Var3);
        v95 v95Var16 = new v95("SINT32", 15, 15, 1, qa5Var4);
        v95 v95Var17 = new v95("SINT64", 16, 16, 1, qa5Var3);
        v95 v95Var18 = new v95("GROUP", 17, 17, 1, qa5Var7);
        v95 v95Var19 = new v95("DOUBLE_LIST", 18, 18, 2, qa5Var);
        v95 v95Var20 = new v95("FLOAT_LIST", 19, 19, 2, qa5Var2);
        v95 v95Var21 = new v95("INT64_LIST", 20, 20, 2, qa5Var3);
        v95 v95Var22 = new v95("UINT64_LIST", 21, 21, 2, qa5Var3);
        v95 v95Var23 = new v95("INT32_LIST", 22, 22, 2, qa5Var4);
        v95 v95Var24 = new v95("FIXED64_LIST", 23, 23, 2, qa5Var3);
        v95 v95Var25 = new v95("FIXED32_LIST", 24, 24, 2, qa5Var4);
        v95 v95Var26 = new v95("BOOL_LIST", 25, 25, 2, qa5Var5);
        v95 v95Var27 = new v95("STRING_LIST", 26, 26, 2, qa5Var6);
        v95 v95Var28 = new v95("MESSAGE_LIST", 27, 27, 2, qa5Var7);
        v95 v95Var29 = new v95("BYTES_LIST", 28, 28, 2, qa5Var8);
        v95 v95Var30 = new v95("UINT32_LIST", 29, 29, 2, qa5Var4);
        v95 v95Var31 = new v95("ENUM_LIST", 30, 30, 2, qa5Var9);
        v95 v95Var32 = new v95("SFIXED32_LIST", 31, 31, 2, qa5Var4);
        v95 v95Var33 = new v95("SFIXED64_LIST", 32, 32, 2, qa5Var3);
        v95 v95Var34 = new v95("SINT32_LIST", 33, 33, 2, qa5Var4);
        v95 v95Var35 = new v95("SINT64_LIST", 34, 34, 2, qa5Var3);
        v95 v95Var36 = new v95("DOUBLE_LIST_PACKED", 35, 35, 3, qa5Var);
        f17549b = v95Var36;
        v95 v95Var37 = new v95("FLOAT_LIST_PACKED", 36, 36, 3, qa5Var2);
        v95 v95Var38 = new v95("INT64_LIST_PACKED", 37, 37, 3, qa5Var3);
        v95 v95Var39 = new v95("UINT64_LIST_PACKED", 38, 38, 3, qa5Var3);
        v95 v95Var40 = new v95("INT32_LIST_PACKED", 39, 39, 3, qa5Var4);
        v95 v95Var41 = new v95("FIXED64_LIST_PACKED", 40, 40, 3, qa5Var3);
        v95 v95Var42 = new v95("FIXED32_LIST_PACKED", 41, 41, 3, qa5Var4);
        v95 v95Var43 = new v95("BOOL_LIST_PACKED", 42, 42, 3, qa5Var5);
        v95 v95Var44 = new v95("UINT32_LIST_PACKED", 43, 43, 3, qa5Var4);
        v95 v95Var45 = new v95("ENUM_LIST_PACKED", 44, 44, 3, qa5Var9);
        v95 v95Var46 = new v95("SFIXED32_LIST_PACKED", 45, 45, 3, qa5Var4);
        v95 v95Var47 = new v95("SFIXED64_LIST_PACKED", 46, 46, 3, qa5Var3);
        v95 v95Var48 = new v95("SINT32_LIST_PACKED", 47, 47, 3, qa5Var4);
        v95 v95Var49 = new v95("SINT64_LIST_PACKED", 48, 48, 3, qa5Var3);
        f17550c = v95Var49;
        f17552e = new v95[]{v95Var, v95Var2, v95Var3, v95Var4, v95Var5, v95Var6, v95Var7, v95Var8, v95Var9, v95Var10, v95Var11, v95Var12, v95Var13, v95Var14, v95Var15, v95Var16, v95Var17, v95Var18, v95Var19, v95Var20, v95Var21, v95Var22, v95Var23, v95Var24, v95Var25, v95Var26, v95Var27, v95Var28, v95Var29, v95Var30, v95Var31, v95Var32, v95Var33, v95Var34, v95Var35, v95Var36, v95Var37, v95Var38, v95Var39, v95Var40, v95Var41, v95Var42, v95Var43, v95Var44, v95Var45, v95Var46, v95Var47, v95Var48, v95Var49, new v95("GROUP_LIST", 49, 49, 2, qa5Var7), new v95("MAP", 50, 50, 4, qa5.f14018a)};
        v95[] v95VarArrValues = values();
        f17551d = new v95[v95VarArrValues.length];
        for (v95 v95Var50 : v95VarArrValues) {
            f17551d[v95Var50.f17553a] = v95Var50;
        }
    }

    public v95(String str, int i, int i2, int i3, qa5 qa5Var) {
        super(str, i);
        this.f17553a = i2;
        int i4 = i3 - 1;
        if (i4 == 1 || i4 == 3) {
            qa5Var.getClass();
        }
        if (i3 == 1) {
            qa5 qa5Var2 = qa5.f14018a;
            qa5Var.ordinal();
        }
    }

    public static v95[] values() {
        return (v95[]) f17552e.clone();
    }
}
