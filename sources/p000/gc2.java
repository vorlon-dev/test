package p000;

import java.util.Locale;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 gc2[], still in use, count: 1, list:
  (r0v1 gc2[]) from 0x004e: CONSTRUCTOR (r0v1 gc2[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:79) call: hs0.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class gc2 {
    NONE,
    FATAL,
    ERROR,
    WARN,
    INFO,
    DEBUG,
    VERBOSE;

    private static final /* synthetic */ gs0 $ENTRIES;
    public static final C1476a Companion = new C1476a(null);

    static {
        $ENTRIES = new hs0(new gc2[]{r0, r1, r2, r3, r4, r5, r6});
    }

    private gc2() {
        super(str, i);
    }

    public static gc2 valueOf(String str) {
        return (gc2) Enum.valueOf(gc2.class, str);
    }

    public static gc2[] values() {
        return (gc2[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: gc2$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1476a {
        public /* synthetic */ C1476a(si0 si0Var) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static gc2 m4140a(String str) {
            if (str == null) {
                return null;
            }
            try {
                String upperCase = str.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                return gc2.valueOf(upperCase);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        private C1476a() {
        }
    }
}
