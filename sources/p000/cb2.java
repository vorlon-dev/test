package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class cb2 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2154a = AtomicReferenceFieldUpdater.newUpdater(cb2.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2155b = AtomicReferenceFieldUpdater.newUpdater(cb2.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2156c = AtomicReferenceFieldUpdater.newUpdater(cb2.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* JADX INFO: renamed from: c */
    public final boolean m1902c(cb2 cb2Var, int i) {
        while (true) {
            cb2 cb2VarM1903d = m1903d();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2155b;
            if (cb2VarM1903d == null) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                while (true) {
                    cb2VarM1903d = (cb2) obj;
                    if (!cb2VarM1903d.mo1906g()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(cb2VarM1903d);
                }
            }
            if (cb2VarM1903d instanceof b82) {
                return (((b82) cb2VarM1903d).f1377d & i) == 0 && cb2VarM1903d.m1902c(cb2Var, i);
            }
            atomicReferenceFieldUpdater.set(cb2Var, cb2VarM1903d);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2154a;
            atomicReferenceFieldUpdater2.set(cb2Var, this);
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(cb2VarM1903d, this, cb2Var)) {
                    cb2Var.m1904e(this);
                    return true;
                }
            } while (atomicReferenceFieldUpdater2.get(cb2VarM1903d) == this);
        }
    }

    /* JADX INFO: renamed from: d */
    public final cb2 m1903d() {
        cb2 cb2Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2155b;
            cb2 cb2Var2 = (cb2) atomicReferenceFieldUpdater2.get(this);
            cb2Var = cb2Var2;
            while (true) {
                cb2 cb2Var3 = null;
                while (true) {
                    atomicReferenceFieldUpdater = f2154a;
                    obj = atomicReferenceFieldUpdater.get(cb2Var);
                    if (obj == this) {
                        if (cb2Var2 != cb2Var) {
                            while (!atomicReferenceFieldUpdater2.compareAndSet(this, cb2Var2, cb2Var)) {
                                if (atomicReferenceFieldUpdater2.get(this) != cb2Var2) {
                                    break;
                                }
                            }
                            break loop0;
                        }
                        break;
                    }
                    if (mo1906g()) {
                        return null;
                    }
                    if (!(obj instanceof wn3)) {
                        obj.getClass();
                        cb2Var3 = cb2Var;
                        cb2Var = (cb2) obj;
                    } else {
                        if (cb2Var3 != null) {
                            break;
                        }
                        cb2Var = (cb2) atomicReferenceFieldUpdater2.get(cb2Var);
                    }
                }
                cb2 cb2Var4 = ((wn3) obj).f18474a;
                while (!atomicReferenceFieldUpdater.compareAndSet(cb2Var3, cb2Var, cb2Var4)) {
                    if (atomicReferenceFieldUpdater.get(cb2Var3) != cb2Var) {
                        break;
                    }
                }
                cb2Var = cb2Var3;
            }
        }
        return cb2Var;
    }

    /* JADX INFO: renamed from: e */
    public final void m1904e(cb2 cb2Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2155b;
            cb2 cb2Var2 = (cb2) atomicReferenceFieldUpdater.get(cb2Var);
            if (f2154a.get(this) != cb2Var) {
                return;
            }
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(cb2Var, cb2Var2, this)) {
                    if (mo1906g()) {
                        cb2Var.m1903d();
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(cb2Var) == cb2Var2);
        }
    }

    /* JADX INFO: renamed from: f */
    public final cb2 m1905f() {
        Object obj = f2154a.get(this);
        wn3 wn3Var = obj instanceof wn3 ? (wn3) obj : null;
        if (wn3Var != null) {
            return wn3Var.f18474a;
        }
        obj.getClass();
        return (cb2) obj;
    }

    /* JADX INFO: renamed from: g */
    public boolean mo1906g() {
        return f2154a.get(this) instanceof wn3;
    }

    public String toString() {
        return new bb2(this, lh0.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + lh0.m7241z(this);
    }
}
