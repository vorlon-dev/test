package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class q13 {

    /* JADX INFO: renamed from: q13$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2682a extends q13 {

        /* JADX INFO: renamed from: a */
        public static final C2682a f13807a = new C2682a();

        private C2682a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: q13$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2683b extends q13 {

        /* JADX INFO: renamed from: a */
        public final gc2 f13808a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2683b(gc2 gc2Var) {
            super(null);
            gc2Var.getClass();
            this.f13808a = gc2Var;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C2683b) && this.f13808a == ((C2683b) obj).f13808a;
        }

        public final int hashCode() {
            return this.f13808a.hashCode();
        }

        public final String toString() {
            return "Enable(logLevel=" + this.f13808a + ')';
        }
    }

    /* JADX INFO: renamed from: q13$c */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2684c extends q13 {

        /* JADX INFO: renamed from: a */
        public static final C2684c f13809a = new C2684c();

        private C2684c() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: q13$d */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2685d extends q13 {

        /* JADX INFO: renamed from: a */
        public final gc2 f13810a;

        /* JADX INFO: renamed from: b */
        public final gc2 f13811b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2685d(gc2 gc2Var, gc2 gc2Var2) {
            super(null);
            gc2Var.getClass();
            gc2Var2.getClass();
            this.f13810a = gc2Var;
            this.f13811b = gc2Var2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2685d)) {
                return false;
            }
            C2685d c2685d = (C2685d) obj;
            return this.f13810a == c2685d.f13810a && this.f13811b == c2685d.f13811b;
        }

        public final int hashCode() {
            return this.f13811b.hashCode() + (this.f13810a.hashCode() * 31);
        }

        public final String toString() {
            return "UpdateLogLevel(oldLevel=" + this.f13810a + ", newLevel=" + this.f13811b + ')';
        }
    }

    public /* synthetic */ q13(si0 si0Var) {
        this();
    }

    private q13() {
    }
}
