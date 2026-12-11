package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 tp[], still in use, count: 1, list:
  (r0v1 tp[]) from 0x0030: CONSTRUCTOR (r0v1 tp[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:49) call: hs0.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: renamed from: tp */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC2842tp {
    RESPONSIVE,
    FROZEN_PROCESS,
    FOREGROUND_ANR,
    BACKGROUND_WARNING;

    private static final /* synthetic */ gs0 $ENTRIES;

    static {
        $ENTRIES = new hs0(enumC2842tpArr);
    }

    private EnumC2842tp() {
        super(str, i);
    }

    public static EnumC2842tp valueOf(String str) {
        return (EnumC2842tp) Enum.valueOf(EnumC2842tp.class, str);
    }

    public static EnumC2842tp[] values() {
        return (EnumC2842tp[]) $VALUES.clone();
    }
}
