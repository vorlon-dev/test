package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fo0 implements th3 {

    /* JADX INFO: renamed from: c */
    public static final Object f5152c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile fw0 f5153a;

    /* JADX INFO: renamed from: b */
    public volatile Object f5154b;

    /* JADX INFO: renamed from: a */
    public static th3 m3706a(fw0 fw0Var) {
        if (fw0Var instanceof fo0) {
            return fw0Var;
        }
        fo0 fo0Var = new fo0();
        fo0Var.f5154b = f5152c;
        fo0Var.f5153a = fw0Var;
        return fo0Var;
    }

    @Override // p000.th3
    public final Object get() {
        Object obj;
        Object obj2 = this.f5154b;
        Object obj3 = f5152c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f5154b;
                if (obj == obj3) {
                    obj = this.f5153a.get();
                    Object obj4 = this.f5154b;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.f5154b = obj;
                    this.f5153a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
