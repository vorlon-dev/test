package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 qw1[], still in use, count: 1, list:
  (r0v1 qw1[]) from 0x0030: CONSTRUCTOR (r0v1 qw1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:49) call: hs0.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class qw1 {
    DIRECT,
    INDIRECT,
    UNATTRIBUTED,
    DISABLED;

    private static final /* synthetic */ gs0 $ENTRIES;
    public static final C2719a Companion = new C2719a(null);

    static {
        $ENTRIES = new hs0(new qw1[]{r0, r1, r2, r3});
    }

    private qw1() {
        super(str, i);
    }

    public static qw1 valueOf(String str) {
        return (qw1) Enum.valueOf(qw1.class, str);
    }

    public static qw1[] values() {
        return (qw1[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: qw1$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2719a {
        public /* synthetic */ C2719a(si0 si0Var) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static qw1 m9408a(String str) {
            qw1 qw1Var;
            if (str != null) {
                qw1[] qw1VarArrValues = qw1.values();
                int length = qw1VarArrValues.length - 1;
                if (length < 0) {
                    qw1Var = null;
                    break;
                }
                while (true) {
                    int i = length - 1;
                    qw1Var = qw1VarArrValues[length];
                    if (v74.m10599M0(qw1Var.name(), str, true)) {
                        break;
                    }
                    if (i < 0) {
                        qw1Var = null;
                        break;
                    }
                    length = i;
                }
                if (qw1Var != null) {
                    return qw1Var;
                }
            }
            return qw1.UNATTRIBUTED;
        }

        private C2719a() {
        }
    }
}
