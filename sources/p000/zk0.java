package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zk0 extends AbstractC2583nz {

    /* JADX INFO: renamed from: a */
    public final AbstractC2583nz f20592a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f20593b;

    /* JADX INFO: renamed from: c */
    public List f20594c = new ArrayList();

    public zk0(AbstractC2583nz abstractC2583nz) {
        this.f20592a = abstractC2583nz;
    }

    /* JADX INFO: renamed from: a */
    public final void m12000a(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.f20593b) {
                    runnable.run();
                } else {
                    this.f20594c.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.AbstractC2583nz
    public final void onClose(j64 j64Var, fl2 fl2Var) {
        m12000a(new uk0(this, j64Var, fl2Var, 1));
    }

    @Override // p000.AbstractC2583nz
    public final void onHeaders(fl2 fl2Var) {
        if (this.f20593b) {
            this.f20592a.onHeaders(fl2Var);
        } else {
            m12000a(new t45(10, this, fl2Var));
        }
    }

    @Override // p000.AbstractC2583nz
    public final void onMessage(Object obj) {
        if (this.f20593b) {
            this.f20592a.onMessage(obj);
        } else {
            m12000a(new t45(11, this, obj));
        }
    }

    @Override // p000.AbstractC2583nz
    public final void onReady() {
        if (this.f20593b) {
            this.f20592a.onReady();
        } else {
            m12000a(new RunnableC0022af(this, 3));
        }
    }
}
