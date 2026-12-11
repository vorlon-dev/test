package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class z94 implements x94 {

    /* JADX INFO: renamed from: d */
    public static final tf0 f20388d = new tf0(3);

    /* JADX INFO: renamed from: a */
    public final Object f20389a = new Object();

    /* JADX INFO: renamed from: b */
    public volatile x94 f20390b;

    /* JADX INFO: renamed from: c */
    public Object f20391c;

    public z94(x94 x94Var) {
        x94Var.getClass();
        this.f20390b = x94Var;
    }

    @Override // p000.x94
    public final Object get() {
        x94 x94Var = this.f20390b;
        tf0 tf0Var = f20388d;
        if (x94Var != tf0Var) {
            synchronized (this.f20389a) {
                try {
                    if (this.f20390b != tf0Var) {
                        Object obj = this.f20390b.get();
                        this.f20391c = obj;
                        this.f20390b = tf0Var;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f20391c;
    }

    public final String toString() {
        Object obj = this.f20390b;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == f20388d) {
            obj = "<supplier that returned " + this.f20391c + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
