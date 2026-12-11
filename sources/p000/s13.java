package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 s13[], still in use, count: 1, list:
  (r0v1 s13[]) from 0x0019: CONSTRUCTOR (r0v1 s13[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:26) call: hs0.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class s13 {
    DEVICE_GESTURE("sdk.device_gesture", uw0.SDK_EVENT_DEVICE_GESTURE, null, 4, null);

    private static final /* synthetic */ gs0 $ENTRIES;
    private final String eventName;
    private final uw0 flag;
    private final s21 flagEffect;

    static {
        $ENTRIES = new hs0(s13VarArr);
    }

    public /* synthetic */ s13(String str, uw0 uw0Var, s21 s21Var, int i, si0 si0Var) {
        this(str, i, str, (i & 2) != 0 ? null : uw0Var, (i & 4) != 0 ? s21.ENABLES : s21Var);
    }

    public static s13 valueOf(String str) {
        return (s13) Enum.valueOf(s13.class, str);
    }

    public static s13[] values() {
        return (s13[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m9711a(bl1 bl1Var) {
        bl1Var.getClass();
        s21 s21Var = this.flagEffect;
        uw0 uw0Var = this.flag;
        s21Var.getClass();
        if (uw0Var != null) {
            el1 el1Var = (el1) ((C2608og) bl1Var).f11798b;
            el1Var.getClass();
            if (((jx0) el1Var).m6608a(uw0Var) != (s21Var == s21.ENABLES)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final String m9712b() {
        s21 s21Var = this.flagEffect;
        uw0 uw0Var = this.flag;
        s21Var.getClass();
        if (uw0Var == null) {
            return "nothing";
        }
        if (s21Var == s21.ENABLES) {
            return uw0Var.m10517c() + " is off";
        }
        return uw0Var.m10517c() + " is on";
    }

    /* JADX INFO: renamed from: c */
    public final String m9713c() {
        return this.eventName;
    }

    private s13(String str, int i, String str2, uw0 uw0Var, s21 s21Var) {
        super(str, i);
        this.eventName = str2;
        this.flag = uw0Var;
        this.flagEffect = s21Var;
    }
}
