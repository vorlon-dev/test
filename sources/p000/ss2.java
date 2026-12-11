package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ss2 {

    /* JADX INFO: renamed from: a */
    public static final ss2 f15676a = new ss2();

    /* JADX INFO: renamed from: b */
    public static final int f15677b = 3;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ss2$a[], still in use, count: 1, list:
  (r0v1 ss2$a[]) from 0x003a: CONSTRUCTOR (r0v1 ss2$a[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:59) call: hs0.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
    /* JADX INFO: renamed from: ss2$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class EnumC2806a {
        INVALID,
        RETRYABLE,
        UNAUTHORIZED,
        MISSING,
        CONFLICT;

        private static final /* synthetic */ gs0 $ENTRIES;

        static {
            $ENTRIES = new hs0(enumC2806aArr);
        }

        private EnumC2806a() {
            super(str, i);
        }

        public static EnumC2806a valueOf(String str) {
            return (EnumC2806a) Enum.valueOf(EnumC2806a.class, str);
        }

        public static EnumC2806a[] values() {
            return (EnumC2806a[]) $VALUES.clone();
        }
    }

    private ss2() {
    }

    /* JADX INFO: renamed from: a */
    public static EnumC2806a m9906a(int i) {
        if (i == 409) {
            return EnumC2806a.CONFLICT;
        }
        if (i != 410) {
            if (i == 429) {
                return EnumC2806a.RETRYABLE;
            }
            switch (i) {
                case 400:
                case 402:
                    return EnumC2806a.INVALID;
                case 401:
                case 403:
                    return EnumC2806a.UNAUTHORIZED;
                case 404:
                    break;
                default:
                    return EnumC2806a.RETRYABLE;
            }
        }
        return EnumC2806a.MISSING;
    }
}
