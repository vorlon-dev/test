package p000;

/* JADX INFO: renamed from: pd */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2652pd extends yk3 {

    /* JADX INFO: renamed from: p */
    public static volatile C2652pd f13338p;

    /* JADX INFO: renamed from: q */
    public static final ExecutorC2605od f13339q = new ExecutorC2605od(0);

    /* JADX INFO: renamed from: o */
    public final fk0 f13340o;

    public C2652pd() {
        super(16);
        this.f13340o = new fk0();
    }

    /* JADX INFO: renamed from: F */
    public static C2652pd m8829F() {
        if (f13338p != null) {
            return f13338p;
        }
        synchronized (C2652pd.class) {
            try {
                if (f13338p == null) {
                    f13338p = new C2652pd();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f13338p;
    }
}
