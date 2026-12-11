package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 q52[], still in use, count: 1, list:
  (r0v1 q52[]) from 0x004c: CONSTRUCTOR (r0v1 q52[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:77) call: hs0.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class q52 {
    IO(2, 3, 200, "OneSignal-IO", 4),
    DEFAULT(2, 3, 200, "OneSignal-Default", 5),
    SERIAL_IO(1, 1, Integer.MAX_VALUE, "OneSignal-SerialIO", 4),
    INGRESS(1, 1, Integer.MAX_VALUE, "OneSignal-Ingress", 4);

    private static final /* synthetic */ gs0 $ENTRIES;
    private final int core;
    private final int max;
    private final int priority;
    private final int queueCapacity;
    private final String threadName;

    static {
        $ENTRIES = new hs0(q52VarArr);
    }

    private q52(int i, int i2, int i3, String str, int i4) {
        super(str, i);
        this.core = i;
        this.max = i2;
        this.queueCapacity = i3;
        this.threadName = str;
        this.priority = i4;
    }

    public static q52 valueOf(String str) {
        return (q52) Enum.valueOf(q52.class, str);
    }

    public static q52[] values() {
        return (q52[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final ha0 m9039a() {
        int i = p52.f13167a[ordinal()];
        if (i == 1) {
            kj0 kj0Var = in0.f7320a;
            return cj0.f2297b;
        }
        if (i == 2) {
            return in0.f7320a;
        }
        if (i == 3 || i == 4) {
            kj0 kj0Var2 = in0.f7320a;
            return cj0.f2297b.mo1983L(1, null);
        }
        C0522cg.m1945e();
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final int m9040b() {
        return this.core;
    }

    /* JADX INFO: renamed from: c */
    public final int m9041c() {
        return this.max;
    }

    /* JADX INFO: renamed from: d */
    public final int m9042d() {
        return this.priority;
    }

    /* JADX INFO: renamed from: e */
    public final int m9043e() {
        return this.queueCapacity;
    }

    /* JADX INFO: renamed from: f */
    public final String m9044f() {
        return this.threadName;
    }
}
