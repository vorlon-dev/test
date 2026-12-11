package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class mt0 extends ht0 implements rk0 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f10784f = AtomicReferenceFieldUpdater.newUpdater(mt0.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: v */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f10785v = AtomicReferenceFieldUpdater.newUpdater(mt0.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: w */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f10786w = AtomicIntegerFieldUpdater.newUpdater(mt0.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    @Override // p000.ht0
    /* JADX INFO: renamed from: U */
    public final long mo4557U() {
        Runnable runnable;
        kt0 kt0Var;
        po5 po5Var = i15.f6910c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10784f;
        if (!m4558V()) {
            m7550X();
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                if (obj != null) {
                    if (obj instanceof gb2) {
                        gb2 gb2Var = (gb2) obj;
                        Object objM4112d = gb2Var.m4112d();
                        if (objM4112d != gb2.f5739g) {
                            runnable = (Runnable) objM4112d;
                            break;
                        }
                        gb2 gb2VarM4111c = gb2Var.m4111c();
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, gb2VarM4111c) && atomicReferenceFieldUpdater.get(this) == obj) {
                        }
                    } else if (obj != po5Var) {
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                                runnable = (Runnable) obj;
                                break loop0;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == obj);
                    }
                }
                runnable = null;
                break;
            }
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            C2869ud c2869ud = this.f6783d;
            if (((c2869ud == null || c2869ud.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object obj2 = atomicReferenceFieldUpdater.get(this);
                if (obj2 != null) {
                    if (obj2 instanceof gb2) {
                        long j = gb2.f5738f.get((gb2) obj2);
                        if (((int) (1073741823 & j)) != ((int) ((j & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (obj2 == po5Var) {
                        return Long.MAX_VALUE;
                    }
                }
                lt0 lt0Var = (lt0) f10785v.get(this);
                if (lt0Var != null) {
                    synchronized (lt0Var) {
                        kt0[] kt0VarArr = lt0Var.f3601a;
                        kt0Var = kt0VarArr != null ? kt0VarArr[0] : null;
                    }
                    if (kt0Var != null) {
                        long jNanoTime = kt0Var.f9440a - System.nanoTime();
                        if (jNanoTime >= 0) {
                            return jNanoTime;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    /* JADX INFO: renamed from: W */
    public void mo7549W(Runnable runnable) {
        m7550X();
        if (!m7551Y(runnable)) {
            ui0.f17033x.mo7549W(runnable);
            return;
        }
        Thread threadMo7552Z = mo7552Z();
        if (Thread.currentThread() != threadMo7552Z) {
            LockSupport.unpark(threadMo7552Z);
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m7550X() {
        kt0 kt0VarM3054b;
        lt0 lt0Var = (lt0) f10785v.get(this);
        if (lt0Var == null || dd4.f3600b.get(lt0Var) == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (lt0Var) {
                try {
                    kt0[] kt0VarArr = lt0Var.f3601a;
                    kt0VarM3054b = null;
                    kt0 kt0Var = kt0VarArr != null ? kt0VarArr[0] : null;
                    if (kt0Var != null) {
                        if (jNanoTime - kt0Var.f9440a >= 0 ? m7551Y(kt0Var) : false) {
                            kt0VarM3054b = lt0Var.m3054b(0);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (kt0VarM3054b != null);
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m7551Y(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10784f;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f10786w.get(this) == 1) {
                return false;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                    }
                }
                return true;
            }
            if (!(obj instanceof gb2)) {
                if (obj == i15.f6910c) {
                    return false;
                }
                gb2 gb2Var = new gb2(8, true);
                gb2Var.m4109a((Runnable) obj);
                gb2Var.m4109a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, gb2Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return true;
            }
            gb2 gb2Var2 = (gb2) obj;
            int iM4109a = gb2Var2.m4109a(runnable);
            if (iM4109a == 0) {
                return true;
            }
            if (iM4109a == 1) {
                gb2 gb2VarM4111c = gb2Var2.m4111c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, gb2VarM4111c) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (iM4109a == 2) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: Z */
    public abstract Thread mo7552Z();

    /* JADX WARN: Code duplicated, block: B:17:0x0027  */
    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    /* JADX WARN: Code duplicated, block: B:22:0x0034  */
    /* JADX WARN: Code duplicated, block: B:24:0x004d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x004e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX INFO: renamed from: a0 */
    public final boolean m7553a0() {
        Object obj;
        long j;
        C2869ud c2869ud = this.f6783d;
        if (c2869ud != null ? c2869ud.isEmpty() : true) {
            lt0 lt0Var = (lt0) f10785v.get(this);
            if (lt0Var == null) {
                obj = f10784f.get(this);
                if (obj != null) {
                    if (obj instanceof gb2) {
                        j = gb2.f5738f.get((gb2) obj);
                        if (((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30))) {
                            return true;
                        }
                        return false;
                    }
                    if (obj == i15.f6910c) {
                    }
                }
                return true;
            }
            if (dd4.f3600b.get(lt0Var) == 0) {
                obj = f10784f.get(this);
                if (obj != null) {
                    if (obj instanceof gb2) {
                        j = gb2.f5738f.get((gb2) obj);
                        if (((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30))) {
                            return true;
                        }
                        return false;
                    }
                    if (obj == i15.f6910c) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // p000.rk0
    /* JADX INFO: renamed from: b */
    public final void mo2794b(long j, C2891uv c2891uv) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            it0 it0Var = new it0(this, j2 + jNanoTime, c2891uv);
            m7555c0(jNanoTime, it0Var);
            c2891uv.m10481u(new C2630ov(it0Var, 2));
        }
    }

    /* JADX INFO: renamed from: b0 */
    public void mo7554b0(long j, kt0 kt0Var) {
        ui0.f17033x.m7555c0(j, kt0Var);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m7555c0(long j, kt0 kt0Var) {
        int iM6919a;
        Thread threadMo7552Z;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10785v;
        kt0 kt0Var2 = null;
        if (f10786w.get(this) == 1) {
            iM6919a = 1;
        } else {
            lt0 lt0Var = (lt0) atomicReferenceFieldUpdater.get(this);
            if (lt0Var == null) {
                lt0 lt0Var2 = new lt0();
                lt0Var2.f10163c = j;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, lt0Var2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                obj.getClass();
                lt0Var = (lt0) obj;
            }
            iM6919a = kt0Var.m6919a(j, lt0Var, this);
        }
        if (iM6919a != 0) {
            if (iM6919a == 1) {
                mo7554b0(j, kt0Var);
                return;
            } else {
                if (iM6919a == 2) {
                    return;
                }
                C0522cg.m1953m("unexpected result");
                return;
            }
        }
        lt0 lt0Var3 = (lt0) atomicReferenceFieldUpdater.get(this);
        if (lt0Var3 != null) {
            synchronized (lt0Var3) {
                kt0[] kt0VarArr = lt0Var3.f3601a;
                kt0Var2 = kt0VarArr != null ? kt0VarArr[0] : null;
            }
        }
        if (kt0Var2 != kt0Var || Thread.currentThread() == (threadMo7552Z = mo7552Z())) {
            return;
        }
        LockSupport.unpark(threadMo7552Z);
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: o */
    public final void mo1396o(fa0 fa0Var, Runnable runnable) {
        mo7549W(runnable);
    }

    @Override // p000.ht0
    public void shutdown() {
        kt0 kt0VarM3054b;
        cd4.f2185a.set(null);
        f10786w.set(this, 1);
        po5 po5Var = i15.f6910c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10784f;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, po5Var)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
            } else if (obj instanceof gb2) {
                ((gb2) obj).m4110b();
                break;
            } else {
                if (obj == po5Var) {
                    break;
                }
                gb2 gb2Var = new gb2(8, true);
                gb2Var.m4109a((Runnable) obj);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, gb2Var)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        while (mo4557U() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            lt0 lt0Var = (lt0) f10785v.get(this);
            if (lt0Var == null) {
                return;
            }
            synchronized (lt0Var) {
                kt0VarM3054b = dd4.f3600b.get(lt0Var) > 0 ? lt0Var.m3054b(0) : null;
            }
            if (kt0VarM3054b == null) {
                return;
            } else {
                mo7554b0(jNanoTime, kt0VarM3054b);
            }
        }
    }
}
