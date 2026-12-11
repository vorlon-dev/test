package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF2' uses external variables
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
public class uw4 {

    /* JADX INFO: renamed from: c */
    public static final qw4 f17315c;

    /* JADX INFO: renamed from: d */
    public static final rw4 f17316d;

    /* JADX INFO: renamed from: e */
    public static final sw4 f17317e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ uw4[] f17318f;

    /* JADX INFO: renamed from: a */
    public final vw4 f17319a;

    /* JADX INFO: renamed from: b */
    public final int f17320b;

    /* JADX INFO: Fake field, exist only in values array */
    uw4 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    uw4 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    uw4 EF2;

    static {
        uw4 uw4Var = new uw4("DOUBLE", 0, vw4.DOUBLE, 1);
        uw4 uw4Var2 = new uw4("FLOAT", 1, vw4.FLOAT, 5);
        vw4 vw4Var = vw4.LONG;
        uw4 uw4Var3 = new uw4("INT64", 2, vw4Var, 0);
        uw4 uw4Var4 = new uw4("UINT64", 3, vw4Var, 0);
        vw4 vw4Var2 = vw4.INT;
        uw4 uw4Var5 = new uw4("INT32", 4, vw4Var2, 0);
        uw4 uw4Var6 = new uw4("FIXED64", 5, vw4Var, 1);
        uw4 uw4Var7 = new uw4("FIXED32", 6, vw4Var2, 5);
        uw4 uw4Var8 = new uw4("BOOL", 7, vw4.BOOLEAN, 0);
        qw4 qw4Var = new qw4("STRING", 8, vw4.STRING, 2);
        f17315c = qw4Var;
        vw4 vw4Var3 = vw4.MESSAGE;
        rw4 rw4Var = new rw4("GROUP", 9, vw4Var3, 3);
        f17316d = rw4Var;
        sw4 sw4Var = new sw4("MESSAGE", 10, vw4Var3, 2);
        f17317e = sw4Var;
        f17318f = new uw4[]{uw4Var, uw4Var2, uw4Var3, uw4Var4, uw4Var5, uw4Var6, uw4Var7, uw4Var8, qw4Var, rw4Var, sw4Var, new tw4("BYTES", 11, vw4.BYTE_STRING, 2), new uw4("UINT32", 12, vw4Var2, 0), new uw4("ENUM", 13, vw4.ENUM, 0), new uw4("SFIXED32", 14, vw4Var2, 5), new uw4("SFIXED64", 15, vw4Var, 1), new uw4("SINT32", 16, vw4Var2, 0), new uw4("SINT64", 17, vw4Var, 0)};
    }

    public uw4(String str, int i, vw4 vw4Var, int i2) {
        super(str, i);
        this.f17319a = vw4Var;
        this.f17320b = i2;
    }

    public static uw4 valueOf(String str) {
        return (uw4) Enum.valueOf(uw4.class, str);
    }

    public static uw4[] values() {
        return (uw4[]) f17318f.clone();
    }
}
