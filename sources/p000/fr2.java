package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class fr2 extends kw3 implements dr2 {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5342g = AtomicReferenceFieldUpdater.newUpdater(fr2.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile = t93.f15960b;

    /* JADX INFO: renamed from: c */
    public final boolean m3854c() {
        return Math.max(kw3.f9508f.get(this), 0) == 0;
    }

    /* JADX INFO: renamed from: d */
    public final Object m3855d(z80 z80Var) {
        if (m3856e()) {
            return Unit.INSTANCE;
        }
        C2891uv c2891uvM4213n = gk5.m4213n(uz1.intercepted(z80Var));
        try {
            m6939a(new er2(this, c2891uvM4213n));
            Object objM10477q = c2891uvM4213n.m10477q();
            vz1.getCOROUTINE_SUSPENDED();
            if (objM10477q != vz1.getCOROUTINE_SUSPENDED()) {
                objM10477q = Unit.INSTANCE;
            }
            return objM10477q == vz1.getCOROUTINE_SUSPENDED() ? objM10477q : Unit.INSTANCE;
        } catch (Throwable th) {
            c2891uvM4213n.m10483y();
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3856e() {
        int i;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = kw3.f9508f;
            int i2 = atomicIntegerFieldUpdater.get(this);
            if (i2 > 1) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= 1) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 1));
            } else {
                if (i2 <= 0) {
                    return false;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i2, i2 - 1)) {
                    f5342g.set(this, null);
                    return true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3857f(Object obj) {
        while (m3854c()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5342g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            po5 po5Var = t93.f15960b;
            if (obj2 != po5Var) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, po5Var)) {
                        m6940b();
                        return;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj2);
            }
        }
        C0522cg.m1953m("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + lh0.m7241z(this) + "[isLocked=" + m3854c() + ",owner=" + f5342g.get(this) + ']';
    }
}
