package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class s15 implements u15 {

    /* JADX INFO: renamed from: c */
    public static final Object f15125c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile u15 f15126a;

    /* JADX INFO: renamed from: b */
    public volatile Object f15127b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static s15 m9716b(t15 t15Var) {
        if (t15Var instanceof s15) {
            return (s15) t15Var;
        }
        s15 s15Var = new s15();
        s15Var.f15127b = f15125c;
        s15Var.f15126a = t15Var;
        return s15Var;
    }

    @Override // p000.u15
    /* JADX INFO: renamed from: a */
    public final Object mo2137a() {
        Object objMo2137a;
        Object obj = this.f15127b;
        Object obj2 = f15125c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objMo2137a = this.f15127b;
                if (objMo2137a == obj2) {
                    objMo2137a = this.f15126a.mo2137a();
                    Object obj3 = this.f15127b;
                    if (obj3 != obj2 && obj3 != objMo2137a) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objMo2137a + ". This is likely due to a circular dependency.");
                    }
                    this.f15127b = objMo2137a;
                    this.f15126a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objMo2137a;
    }
}
