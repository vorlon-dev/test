package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class y94 implements x94, Serializable {

    /* JADX INFO: renamed from: a */
    public final transient Object f19489a = new Object();

    /* JADX INFO: renamed from: b */
    public final x94 f19490b;

    /* JADX INFO: renamed from: c */
    public volatile transient boolean f19491c;

    /* JADX INFO: renamed from: d */
    public transient Object f19492d;

    public y94(x94 x94Var) {
        x94Var.getClass();
        this.f19490b = x94Var;
    }

    @Override // p000.x94
    public final Object get() {
        if (!this.f19491c) {
            synchronized (this.f19489a) {
                try {
                    if (!this.f19491c) {
                        Object obj = this.f19490b.get();
                        this.f19492d = obj;
                        this.f19491c = true;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f19492d;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (this.f19491c) {
            obj = "<supplier that returned " + this.f19492d + ">";
        } else {
            obj = this.f19490b;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
