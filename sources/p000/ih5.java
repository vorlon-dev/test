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
public final class ih5 {

    /* JADX INFO: renamed from: b */
    public static final ih5 f7222b;

    /* JADX INFO: renamed from: c */
    public static final ih5 f7223c;

    /* JADX INFO: renamed from: d */
    public static final ih5[] f7224d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ ih5[] f7225e;

    /* JADX INFO: renamed from: a */
    public final int f7226a;

    /* JADX INFO: Fake field, exist only in values array */
    ih5 EF0;

    static {
        uh5 uh5Var = uh5.f17025e;
        ih5 ih5Var = new ih5("DOUBLE", 0, 0, 1, uh5Var);
        uh5 uh5Var2 = uh5.f17024d;
        ih5 ih5Var2 = new ih5("FLOAT", 1, 1, 1, uh5Var2);
        uh5 uh5Var3 = uh5.f17023c;
        ih5 ih5Var3 = new ih5("INT64", 2, 2, 1, uh5Var3);
        ih5 ih5Var4 = new ih5("UINT64", 3, 3, 1, uh5Var3);
        uh5 uh5Var4 = uh5.f17022b;
        ih5 ih5Var5 = new ih5("INT32", 4, 4, 1, uh5Var4);
        ih5 ih5Var6 = new ih5("FIXED64", 5, 5, 1, uh5Var3);
        ih5 ih5Var7 = new ih5("FIXED32", 6, 6, 1, uh5Var4);
        uh5 uh5Var5 = uh5.f17026f;
        ih5 ih5Var8 = new ih5("BOOL", 7, 7, 1, uh5Var5);
        uh5 uh5Var6 = uh5.f17027v;
        ih5 ih5Var9 = new ih5("STRING", 8, 8, 1, uh5Var6);
        uh5 uh5Var7 = uh5.f17030y;
        ih5 ih5Var10 = new ih5("MESSAGE", 9, 9, 1, uh5Var7);
        uh5 uh5Var8 = uh5.f17028w;
        ih5 ih5Var11 = new ih5("BYTES", 10, 10, 1, uh5Var8);
        ih5 ih5Var12 = new ih5("UINT32", 11, 11, 1, uh5Var4);
        uh5 uh5Var9 = uh5.f17029x;
        ih5 ih5Var13 = new ih5("ENUM", 12, 12, 1, uh5Var9);
        ih5 ih5Var14 = new ih5("SFIXED32", 13, 13, 1, uh5Var4);
        ih5 ih5Var15 = new ih5("SFIXED64", 14, 14, 1, uh5Var3);
        ih5 ih5Var16 = new ih5("SINT32", 15, 15, 1, uh5Var4);
        ih5 ih5Var17 = new ih5("SINT64", 16, 16, 1, uh5Var3);
        ih5 ih5Var18 = new ih5("GROUP", 17, 17, 1, uh5Var7);
        ih5 ih5Var19 = new ih5("DOUBLE_LIST", 18, 18, 2, uh5Var);
        ih5 ih5Var20 = new ih5("FLOAT_LIST", 19, 19, 2, uh5Var2);
        ih5 ih5Var21 = new ih5("INT64_LIST", 20, 20, 2, uh5Var3);
        ih5 ih5Var22 = new ih5("UINT64_LIST", 21, 21, 2, uh5Var3);
        ih5 ih5Var23 = new ih5("INT32_LIST", 22, 22, 2, uh5Var4);
        ih5 ih5Var24 = new ih5("FIXED64_LIST", 23, 23, 2, uh5Var3);
        ih5 ih5Var25 = new ih5("FIXED32_LIST", 24, 24, 2, uh5Var4);
        ih5 ih5Var26 = new ih5("BOOL_LIST", 25, 25, 2, uh5Var5);
        ih5 ih5Var27 = new ih5("STRING_LIST", 26, 26, 2, uh5Var6);
        ih5 ih5Var28 = new ih5("MESSAGE_LIST", 27, 27, 2, uh5Var7);
        ih5 ih5Var29 = new ih5("BYTES_LIST", 28, 28, 2, uh5Var8);
        ih5 ih5Var30 = new ih5("UINT32_LIST", 29, 29, 2, uh5Var4);
        ih5 ih5Var31 = new ih5("ENUM_LIST", 30, 30, 2, uh5Var9);
        ih5 ih5Var32 = new ih5("SFIXED32_LIST", 31, 31, 2, uh5Var4);
        ih5 ih5Var33 = new ih5("SFIXED64_LIST", 32, 32, 2, uh5Var3);
        ih5 ih5Var34 = new ih5("SINT32_LIST", 33, 33, 2, uh5Var4);
        ih5 ih5Var35 = new ih5("SINT64_LIST", 34, 34, 2, uh5Var3);
        ih5 ih5Var36 = new ih5("DOUBLE_LIST_PACKED", 35, 35, 3, uh5Var);
        f7222b = ih5Var36;
        ih5 ih5Var37 = new ih5("FLOAT_LIST_PACKED", 36, 36, 3, uh5Var2);
        ih5 ih5Var38 = new ih5("INT64_LIST_PACKED", 37, 37, 3, uh5Var3);
        ih5 ih5Var39 = new ih5("UINT64_LIST_PACKED", 38, 38, 3, uh5Var3);
        ih5 ih5Var40 = new ih5("INT32_LIST_PACKED", 39, 39, 3, uh5Var4);
        ih5 ih5Var41 = new ih5("FIXED64_LIST_PACKED", 40, 40, 3, uh5Var3);
        ih5 ih5Var42 = new ih5("FIXED32_LIST_PACKED", 41, 41, 3, uh5Var4);
        ih5 ih5Var43 = new ih5("BOOL_LIST_PACKED", 42, 42, 3, uh5Var5);
        ih5 ih5Var44 = new ih5("UINT32_LIST_PACKED", 43, 43, 3, uh5Var4);
        ih5 ih5Var45 = new ih5("ENUM_LIST_PACKED", 44, 44, 3, uh5Var9);
        ih5 ih5Var46 = new ih5("SFIXED32_LIST_PACKED", 45, 45, 3, uh5Var4);
        ih5 ih5Var47 = new ih5("SFIXED64_LIST_PACKED", 46, 46, 3, uh5Var3);
        ih5 ih5Var48 = new ih5("SINT32_LIST_PACKED", 47, 47, 3, uh5Var4);
        ih5 ih5Var49 = new ih5("SINT64_LIST_PACKED", 48, 48, 3, uh5Var3);
        f7223c = ih5Var49;
        f7225e = new ih5[]{ih5Var, ih5Var2, ih5Var3, ih5Var4, ih5Var5, ih5Var6, ih5Var7, ih5Var8, ih5Var9, ih5Var10, ih5Var11, ih5Var12, ih5Var13, ih5Var14, ih5Var15, ih5Var16, ih5Var17, ih5Var18, ih5Var19, ih5Var20, ih5Var21, ih5Var22, ih5Var23, ih5Var24, ih5Var25, ih5Var26, ih5Var27, ih5Var28, ih5Var29, ih5Var30, ih5Var31, ih5Var32, ih5Var33, ih5Var34, ih5Var35, ih5Var36, ih5Var37, ih5Var38, ih5Var39, ih5Var40, ih5Var41, ih5Var42, ih5Var43, ih5Var44, ih5Var45, ih5Var46, ih5Var47, ih5Var48, ih5Var49, new ih5("GROUP_LIST", 49, 49, 2, uh5Var7), new ih5("MAP", 50, 50, 4, uh5.f17021a)};
        ih5[] ih5VarArrValues = values();
        f7224d = new ih5[ih5VarArrValues.length];
        for (ih5 ih5Var50 : ih5VarArrValues) {
            f7224d[ih5Var50.f7226a] = ih5Var50;
        }
    }

    public ih5(String str, int i, int i2, int i3, uh5 uh5Var) {
        super(str, i);
        this.f7226a = i2;
        int iM1357C = ba0.m1357C(i3);
        if (iM1357C == 1 || iM1357C == 3) {
            uh5Var.getClass();
        }
        if (i3 == 1) {
            int i4 = jh5.f8457a[uh5Var.ordinal()];
        }
    }

    public static ih5[] values() {
        return (ih5[]) f7225e.clone();
    }
}
