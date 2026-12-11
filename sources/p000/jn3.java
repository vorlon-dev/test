package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 jn3[], still in use, count: 1, list:
  (r0v1 jn3[]) from 0x003a: CONSTRUCTOR (r0v1 jn3[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:59) call: hs0.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class jn3 {
    INVALID_APP_ID,
    INVALID_SDK_VERSION,
    NON_SUCCESS_HTTP,
    EMPTY_BODY,
    INVALID_JSON;

    private static final /* synthetic */ gs0 $ENTRIES;

    static {
        $ENTRIES = new hs0(jn3VarArr);
    }

    private jn3() {
        super(str, i);
    }

    public static jn3 valueOf(String str) {
        return (jn3) Enum.valueOf(jn3.class, str);
    }

    public static jn3[] values() {
        return (jn3[]) $VALUES.clone();
    }
}
