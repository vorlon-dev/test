package p000;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pf1 extends ha0 implements rk0 {

    /* JADX INFO: renamed from: b */
    public final Handler f13404b;

    /* JADX INFO: renamed from: c */
    public final boolean f13405c;

    /* JADX INFO: renamed from: d */
    public final pf1 f13406d;

    public pf1(Handler handler, boolean z) {
        this.f13404b = handler;
        this.f13405c = z;
        this.f13406d = z ? this : new pf1(handler, true);
    }

    /* JADX INFO: renamed from: Q */
    public final void m8895Q(fa0 fa0Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        f12 f12Var = (f12) fa0Var.get(xp0.f19105d);
        if (f12Var != null) {
            f12Var.cancel(cancellationException);
        }
        kj0 kj0Var = in0.f7320a;
        cj0.f2297b.mo1396o(fa0Var, runnable);
    }

    @Override // p000.rk0
    /* JADX INFO: renamed from: b */
    public final void mo2794b(long j, C2891uv c2891uv) {
        tu0 tu0Var = new tu0(13, c2891uv, this);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.f13404b.postDelayed(tu0Var, j)) {
            c2891uv.m10480t(new C2845ts(8, this, tu0Var));
        } else {
            m8895Q(c2891uv.f17265e, tu0Var);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pf1)) {
            return false;
        }
        pf1 pf1Var = (pf1) obj;
        return pf1Var.f13404b == this.f13404b && pf1Var.f13405c == this.f13405c;
    }

    public final int hashCode() {
        return (this.f13405c ? 1231 : 1237) ^ System.identityHashCode(this.f13404b);
    }

    @Override // p000.rk0
    /* JADX INFO: renamed from: i */
    public final on0 mo2795i(long j, bf4 bf4Var, fa0 fa0Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.f13404b.postDelayed(bf4Var, j)) {
            return new of1(0, this, bf4Var);
        }
        m8895Q(fa0Var, bf4Var);
        return hu2.f6807a;
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: o */
    public final void mo1396o(fa0 fa0Var, Runnable runnable) {
        if (this.f13404b.post(runnable)) {
            return;
        }
        m8895Q(fa0Var, runnable);
    }

    @Override // p000.ha0
    public final String toString() {
        pf1 pf1Var;
        String str;
        kj0 kj0Var = in0.f7320a;
        pf1 pf1Var2 = mf2.f10544a;
        if (this == pf1Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                pf1Var = pf1Var2.f13406d;
            } catch (UnsupportedOperationException unused) {
                pf1Var = null;
            }
            str = this == pf1Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f13404b.toString();
        return this.f13405c ? ba0.m1374m(string, ".immediate") : string;
    }

    @Override // p000.ha0
    /* JADX INFO: renamed from: z */
    public final boolean mo4456z(fa0 fa0Var) {
        return (this.f13405c && nz1.m7903b(Looper.myLooper(), this.f13404b.getLooper())) ? false : true;
    }
}
