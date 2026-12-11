package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c60 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2062a = AtomicReferenceFieldUpdater.newUpdater(c60.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2063b = AtomicReferenceFieldUpdater.newUpdater(c60.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public c60(zv3 zv3Var) {
        this._prev$volatile = zv3Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m1840b() {
        f2063b.set(this, null);
    }

    /* JADX INFO: renamed from: c */
    public final c60 m1841c() {
        Object obj = f2062a.get(this);
        if (obj == yk3.f19808b) {
            return null;
        }
        return (c60) obj;
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean mo1842d();

    /* JADX INFO: renamed from: e */
    public final void m1843e() {
        c60 c60VarM1841c;
        if (m1841c() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2063b;
            c60 c60Var = (c60) atomicReferenceFieldUpdater.get(this);
            while (c60Var != null && c60Var.mo1842d()) {
                c60Var = (c60) atomicReferenceFieldUpdater.get(c60Var);
            }
            c60 c60VarM1841c2 = m1841c();
            c60VarM1841c2.getClass();
            while (c60VarM1841c2.mo1842d() && (c60VarM1841c = c60VarM1841c2.m1841c()) != null) {
                c60VarM1841c2 = c60VarM1841c;
            }
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(c60VarM1841c2);
                c60 c60Var2 = ((c60) obj) == null ? null : c60Var;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(c60VarM1841c2, obj, c60Var2)) {
                        break;
                    } else if (atomicReferenceFieldUpdater.get(c60VarM1841c2) != obj) {
                    }
                }
            }
            if (c60Var != null) {
                f2062a.set(c60Var, c60VarM1841c2);
            }
            if (!c60VarM1841c2.mo1842d() || c60VarM1841c2.m1841c() == null) {
                if (c60Var == null || !c60Var.mo1842d()) {
                    return;
                }
            }
        }
    }
}
