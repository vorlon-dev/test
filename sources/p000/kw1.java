package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 kw1[], still in use, count: 1, list:
  (r0v1 kw1[]) from 0x0020: CONSTRUCTOR (r0v1 kw1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:33) call: hs0.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class kw1 {
    IAM("iam"),
    NOTIFICATION("notification");

    private static final /* synthetic */ gs0 $ENTRIES;
    public static final C2438a Companion = new C2438a(null);
    private final String nameValue;

    static {
        $ENTRIES = new hs0(new kw1[]{r0, r1});
    }

    private kw1(String str) {
        super(str, i);
        this.nameValue = str;
    }

    public static kw1 valueOf(String str) {
        return (kw1) Enum.valueOf(kw1.class, str);
    }

    public static kw1[] values() {
        return (kw1[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6938a(String str) {
        return nz1.m7903b(this.nameValue, str);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.nameValue;
    }

    /* JADX INFO: renamed from: kw1$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2438a {
        public /* synthetic */ C2438a(si0 si0Var) {
            this();
        }

        private C2438a() {
        }
    }
}
