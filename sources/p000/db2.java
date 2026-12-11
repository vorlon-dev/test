package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class db2 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3567a = AtomicReferenceFieldUpdater.newUpdater(db2.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile = new gb2(8, false);

    /* JADX INFO: renamed from: a */
    public final boolean m2956a(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3567a;
            gb2 gb2Var = (gb2) atomicReferenceFieldUpdater.get(this);
            int iM4109a = gb2Var.m4109a(runnable);
            if (iM4109a == 0) {
                return true;
            }
            if (iM4109a == 1) {
                gb2 gb2VarM4111c = gb2Var.m4111c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, gb2Var, gb2VarM4111c) && atomicReferenceFieldUpdater.get(this) == gb2Var) {
                }
            } else if (iM4109a == 2) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2957b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3567a;
            gb2 gb2Var = (gb2) atomicReferenceFieldUpdater.get(this);
            if (gb2Var.m4110b()) {
                return;
            }
            gb2 gb2VarM4111c = gb2Var.m4111c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, gb2Var, gb2VarM4111c) && atomicReferenceFieldUpdater.get(this) == gb2Var) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m2958c() {
        gb2 gb2Var = (gb2) f3567a.get(this);
        gb2Var.getClass();
        long j = gb2.f5738f.get(gb2Var);
        return 1073741823 & (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j)));
    }

    /* JADX INFO: renamed from: d */
    public final Object m2959d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3567a;
            gb2 gb2Var = (gb2) atomicReferenceFieldUpdater.get(this);
            Object objM4112d = gb2Var.m4112d();
            if (objM4112d != gb2.f5739g) {
                return objM4112d;
            }
            gb2 gb2VarM4111c = gb2Var.m4111c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, gb2Var, gb2VarM4111c) && atomicReferenceFieldUpdater.get(this) == gb2Var) {
            }
        }
    }
}
