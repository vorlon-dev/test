package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class nt1 {

    /* JADX INFO: renamed from: a */
    public boolean f11355a;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 nt1$a[], still in use, count: 1, list:
  (r0v1 nt1$a[]) from 0x0030: CONSTRUCTOR (r0v1 nt1$a[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:49) call: hs0.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
    /* JADX INFO: renamed from: nt1$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class EnumC2577a {
        PERMISSION_GRANTED,
        PERMISSION_DENIED,
        LOCATION_PERMISSIONS_MISSING_MANIFEST,
        ERROR;

        private static final /* synthetic */ gs0 $ENTRIES;

        static {
            $ENTRIES = new hs0(enumC2577aArr);
        }

        private EnumC2577a() {
            super(str, i);
        }

        public static EnumC2577a valueOf(String str) {
            return (EnumC2577a) Enum.valueOf(EnumC2577a.class, str);
        }

        public static EnumC2577a[] values() {
            return (EnumC2577a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo4559a();

    /* JADX INFO: renamed from: b */
    public abstract Object mo4560b(z80 z80Var);

    public final String toString() {
        StringBuilder sb = new StringBuilder("OSInAppMessagePrompt{key=");
        sb.append(mo4559a());
        sb.append(" prompted=");
        return n32.m7637m(sb, this.f11355a, '}');
    }
}
