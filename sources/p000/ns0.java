package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'NOT_INITIALIZED' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ns0 {
    private static final /* synthetic */ gs0 $ENTRIES;
    private static final /* synthetic */ ns0[] $VALUES;
    public static final ns0 BACKEND_ERROR;
    public static final ns0 INVALID_ARGUMENT;
    public static final ns0 NOT_INITIALIZED;
    public static final ns0 STORAGE_LOCKED;
    public static final ns0 UNKNOWN;
    private final ps0 source;

    static {
        ps0 ps0Var = ps0.CLIENT;
        ns0 ns0Var = new ns0("NOT_INITIALIZED", 0, ps0Var);
        NOT_INITIALIZED = ns0Var;
        ns0 ns0Var2 = new ns0("STORAGE_LOCKED", 1, ps0Var);
        STORAGE_LOCKED = ns0Var2;
        ns0 ns0Var3 = new ns0("INVALID_ARGUMENT", 2, ps0Var);
        INVALID_ARGUMENT = ns0Var3;
        ns0 ns0Var4 = new ns0("BACKEND_ERROR", 3, ps0.BACKEND);
        BACKEND_ERROR = ns0Var4;
        ns0 ns0Var5 = new ns0("UNKNOWN", 4, ps0Var);
        UNKNOWN = ns0Var5;
        ns0[] ns0VarArr = {ns0Var, ns0Var2, ns0Var3, ns0Var4, ns0Var5};
        $VALUES = ns0VarArr;
        $ENTRIES = new hs0(ns0VarArr);
    }

    private ns0(String str, int i, ps0 ps0Var) {
        super(str, i);
        this.source = ps0Var;
    }

    public static ns0 valueOf(String str) {
        return (ns0) Enum.valueOf(ns0.class, str);
    }

    public static ns0[] values() {
        return (ns0[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final ps0 m7824a() {
        return this.source;
    }
}
