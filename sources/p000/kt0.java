package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class kt0 implements Runnable, Comparable, on0 {
    private volatile Object _heap;

    /* JADX INFO: renamed from: a */
    public long f9440a;

    /* JADX INFO: renamed from: b */
    public int f9441b = -1;

    public kt0(long j) {
        this.f9440a = j;
    }

    /* JADX INFO: renamed from: a */
    public final int m6919a(long j, lt0 lt0Var, mt0 mt0Var) {
        synchronized (this) {
            if (this._heap == i15.f6909b) {
                return 2;
            }
            synchronized (lt0Var) {
                try {
                    kt0[] kt0VarArr = lt0Var.f3601a;
                    kt0 kt0Var = kt0VarArr != null ? kt0VarArr[0] : null;
                    if (mt0.f10786w.get(mt0Var) == 1) {
                        return 1;
                    }
                    if (kt0Var == null) {
                        lt0Var.f10163c = j;
                    } else {
                        long j2 = kt0Var.f9440a;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        if (j - lt0Var.f10163c > 0) {
                            lt0Var.f10163c = j;
                        }
                    }
                    long j3 = this.f9440a;
                    long j4 = lt0Var.f10163c;
                    if (j3 - j4 < 0) {
                        this.f9440a = j4;
                    }
                    lt0Var.m3053a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m6920c(lt0 lt0Var) {
        if (this._heap != i15.f6909b) {
            this._heap = lt0Var;
        } else {
            C0522cg.m1952l("Failed requirement.");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.f9440a - ((kt0) obj).f9440a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    @Override // p000.on0
    public final void dispose() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                po5 po5Var = i15.f6909b;
                if (obj == po5Var) {
                    return;
                }
                lt0 lt0Var = obj instanceof lt0 ? (lt0) obj : null;
                if (lt0Var != null) {
                    synchronized (lt0Var) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof dd4 ? (dd4) obj2 : null) != null) {
                            lt0Var.m3054b(this.f9441b);
                        }
                    }
                }
                this._heap = po5Var;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.f9440a + ']';
    }
}
