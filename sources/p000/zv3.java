package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zv3 extends c60 implements ku2 {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f20777d = AtomicIntegerFieldUpdater.newUpdater(zv3.class, "cleanedAndPointers$volatile");

    /* JADX INFO: renamed from: c */
    public final long f20778c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public zv3(long j, zv3 zv3Var, int i) {
        super(zv3Var);
        this.f20778c = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // p000.c60
    /* JADX INFO: renamed from: d */
    public final boolean mo1842d() {
        return f20777d.get(this) == mo3469g() && m1841c() != null;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m12088f() {
        return f20777d.addAndGet(this, -65536) == mo3469g() && m1841c() != null;
    }

    /* JADX INFO: renamed from: g */
    public abstract int mo3469g();

    /* JADX INFO: renamed from: h */
    public abstract void mo3470h(int i, fa0 fa0Var);

    /* JADX INFO: renamed from: i */
    public final void m12089i() {
        if (f20777d.incrementAndGet(this) == mo3469g()) {
            m1843e();
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m12090j() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        do {
            atomicIntegerFieldUpdater = f20777d;
            i = atomicIntegerFieldUpdater.get(this);
            if (i == mo3469g() && m1841c() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 65536 + i));
        return true;
    }
}
