package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 vk1[], still in use, count: 1, list:
  (r0v1 vk1[]) from 0x0028: CONSTRUCTOR (r0v1 vk1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:41) call: hs0.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class vk1 {
    Fire(2),
    Android(1),
    Huawei(13);

    private static final /* synthetic */ gs0 $ENTRIES;
    private final int value;

    static {
        $ENTRIES = new hs0(vk1VarArr);
    }

    private vk1(int i) {
        super(str, i);
        this.value = i;
    }

    public static vk1 valueOf(String str) {
        return (vk1) Enum.valueOf(vk1.class, str);
    }

    public static vk1[] values() {
        return (vk1[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m10694a() {
        return this.value;
    }
}
