package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ey4[], still in use, count: 1, list:
  (r0v1 ey4[]) from 0x0038: CONSTRUCTOR (r0v1 ey4[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:57) call: hs0.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ey4 {
    OBJ('{', '}'),
    LIST('[', ']'),
    MAP('{', '}'),
    POLY_OBJ('[', ']');


    /* JADX INFO: renamed from: w */
    public static final /* synthetic */ hs0 f4678w;

    /* JADX INFO: renamed from: a */
    public final char f4679a;

    /* JADX INFO: renamed from: b */
    public final char f4680b;

    static {
        f4678w = new hs0(ey4VarArr);
    }

    public ey4(char c, char c2) {
        super(str, i);
        this.f4679a = c;
        this.f4680b = c2;
    }

    public static ey4 valueOf(String str) {
        return (ey4) Enum.valueOf(ey4.class, str);
    }

    public static ey4[] values() {
        return (ey4[]) f4677v.clone();
    }
}
