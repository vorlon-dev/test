package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 bt1[], still in use, count: 1, list:
  (r0v1 bt1[]) from 0x002c: CONSTRUCTOR (r0v1 bt1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:45) call: hs0.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class bt1 {
    IN_APP_WEBVIEW("webview"),
    BROWSER("browser"),
    REPLACE_CONTENT("replacement");

    private static final /* synthetic */ gs0 $ENTRIES;
    public static final C0493a Companion = new C0493a(null);
    private final String text;

    static {
        $ENTRIES = new hs0(new bt1[]{r0, r1, r2});
    }

    private bt1(String str) {
        super(str, i);
        this.text = str;
    }

    public static bt1 valueOf(String str) {
        return (bt1) Enum.valueOf(bt1.class, str);
    }

    public static bt1[] values() {
        return (bt1[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.text;
    }

    /* JADX INFO: renamed from: bt1$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C0493a {
        public /* synthetic */ C0493a(si0 si0Var) {
            this();
        }

        private C0493a() {
        }
    }
}
