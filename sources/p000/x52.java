package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class x52 implements uh3 {

    /* JADX INFO: renamed from: c */
    public static final Object f18724c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile Object f18725a = f18724c;

    /* JADX INFO: renamed from: b */
    public volatile uh3 f18726b;

    public x52(uh3 uh3Var) {
        this.f18726b = uh3Var;
    }

    @Override // p000.uh3
    public final Object get() {
        Object obj;
        Object obj2 = this.f18725a;
        Object obj3 = f18724c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f18725a;
                if (obj == obj3) {
                    obj = this.f18726b.get();
                    this.f18725a = obj;
                    this.f18726b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
