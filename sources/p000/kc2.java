package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 kc2[], still in use, count: 1, list:
  (r0v1 kc2[]) from 0x004e: CONSTRUCTOR (r0v1 kc2[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:79) call: hs0.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class kc2 {
    TRACE(1, "TRACE"),
    DEBUG(5, "DEBUG"),
    INFO(9, "INFO"),
    WARN(13, "WARN"),
    ERROR(17, "ERROR"),
    FATAL(21, "FATAL");

    private static final /* synthetic */ gs0 $ENTRIES;
    public static final C2409a Companion = new C2409a(null);
    private final int severityNumber;
    private final String severityText;

    static {
        $ENTRIES = new hs0(new kc2[]{r0, r1, r2, r3, r4, r5});
    }

    private kc2(int i, String str) {
        super(str, i);
        this.severityNumber = i;
        this.severityText = str;
    }

    public static kc2 valueOf(String str) {
        return (kc2) Enum.valueOf(kc2.class, str);
    }

    public static kc2[] values() {
        return (kc2[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m6723a() {
        return this.severityNumber;
    }

    /* JADX INFO: renamed from: b */
    public final String m6724b() {
        return this.severityText;
    }

    /* JADX INFO: renamed from: kc2$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2409a {
        public /* synthetic */ C2409a(si0 si0Var) {
            this();
        }

        private C2409a() {
        }
    }
}
