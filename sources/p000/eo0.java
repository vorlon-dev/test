package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class eo0 implements sh3 {

    /* JADX INFO: renamed from: c */
    public static final Object f4493c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile ew0 f4494a;

    /* JADX INFO: renamed from: b */
    public volatile Object f4495b;

    /* JADX INFO: renamed from: a */
    public static sh3 m3425a(ew0 ew0Var) {
        if (ew0Var instanceof eo0) {
            return ew0Var;
        }
        eo0 eo0Var = new eo0();
        eo0Var.f4495b = f4493c;
        eo0Var.f4494a = ew0Var;
        return eo0Var;
    }

    @Override // p000.th3
    public final Object get() {
        Object obj;
        Object obj2 = this.f4495b;
        Object obj3 = f4493c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.f4495b;
            if (obj == obj3) {
                obj = this.f4494a.get();
                Object obj4 = this.f4495b;
                if (obj4 != obj3 && obj4 != obj) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                }
                this.f4495b = obj;
                this.f4494a = null;
            }
        }
        return obj;
    }
}
