package p000;

import android.os.Bundle;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class y25 implements ee1, fe1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ z25 f19344a;

    public /* synthetic */ y25(z25 z25Var) {
        this.f19344a = z25Var;
    }

    @Override // p000.fe1
    /* JADX INFO: renamed from: b */
    public final void mo3602b(n60 n60Var) {
        z25 z25Var = this.f19344a;
        Lock lock = z25Var.f20248b;
        Lock lock2 = z25Var.f20248b;
        lock.lock();
        try {
            if (z25Var.f20237A && !n60Var.m7671i()) {
                z25Var.m11873g();
                z25Var.m11870c();
            } else {
                z25Var.m11874h(n60Var);
            }
        } finally {
            lock2.unlock();
        }
    }

    @Override // p000.ee1
    /* JADX INFO: renamed from: u */
    public final void mo3372u(Bundle bundle) {
        z25 z25Var = this.f19344a;
        lh0.m7228k(z25Var.f20243G);
        t24 t24Var = z25Var.f20257z;
        lh0.m7228k(t24Var);
        t24Var.m9929x(new x25(z25Var));
    }

    @Override // p000.ee1
    /* JADX INFO: renamed from: c */
    public final void mo3371c(int i) {
    }
}
