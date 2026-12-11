package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 w32[], still in use, count: 1, list:
  (r0v1 w32[]) from 0x0026: CONSTRUCTOR (r0v1 w32[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:39) call: hs0.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class w32 {
    UNKNOWN,
    NOT_REQUIRED,
    REQUIRED;

    private static final /* synthetic */ gs0 $ENTRIES;
    public static final C2944a Companion = new C2944a(null);

    static {
        $ENTRIES = new hs0(new w32[]{r0, r1, r2});
    }

    private w32() {
        super(str, i);
    }

    public static w32 valueOf(String str) {
        return (w32) Enum.valueOf(w32.class, str);
    }

    public static w32[] values() {
        return (w32[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: w32$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2944a {
        public /* synthetic */ C2944a(si0 si0Var) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static w32 m10837a(Boolean bool) {
            if (bool == null) {
                return w32.UNKNOWN;
            }
            if (bool.equals(Boolean.FALSE)) {
                return w32.NOT_REQUIRED;
            }
            if (bool.equals(Boolean.TRUE)) {
                return w32.REQUIRED;
            }
            C0522cg.m1945e();
            return null;
        }

        private C2944a() {
        }
    }
}
