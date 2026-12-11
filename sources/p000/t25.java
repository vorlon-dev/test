package p000;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class t25 implements f35 {

    /* JADX INFO: renamed from: a */
    public final h35 f15814a;

    public t25(h35 h35Var) {
        this.f15814a = h35Var;
    }

    @Override // p000.f35
    /* JADX INFO: renamed from: b */
    public final o55 mo3520b(o55 o55Var) {
        h35 h35Var = this.f15814a;
        try {
            c35 c35Var = h35Var.f6335y;
            bm0 bm0Var = c35Var.f2017L;
            ((Set) bm0Var.f1636b).add(o55Var);
            o55Var.f2433e.set((a45) bm0Var.f1637c);
            C2647p9 c2647p9 = o55Var.f11629m;
            od1 od1Var = (od1) c35Var.f2009D.get(c2647p9);
            lh0.m7229l(od1Var, "Appropriate Api was not requested.");
            if (!od1Var.m11718r() && h35Var.f6328r.containsKey(c2647p9)) {
                o55Var.m7963j(new Status(17, null, null, null));
                return o55Var;
            }
            try {
                o55Var.m7962i(od1Var);
            } catch (DeadObjectException e) {
                o55Var.m7963j(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                o55Var.m7963j(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return o55Var;
        } catch (DeadObjectException unused) {
            s25 s25Var = new s25(this, this);
            a35 a35Var = h35Var.f6326e;
            a35Var.sendMessage(a35Var.obtainMessage(1, s25Var));
            return o55Var;
        }
    }

    @Override // p000.f35
    /* JADX INFO: renamed from: k */
    public final boolean mo3522k() {
        h35 h35Var = this.f15814a;
        h35Var.f6335y.getClass();
        h35Var.m4416j(null);
        return true;
    }

    @Override // p000.f35
    /* JADX INFO: renamed from: p */
    public final void mo3524p(int i) {
        h35 h35Var = this.f15814a;
        h35Var.m4416j(null);
        h35Var.f6336z.mo1826o(i);
    }

    @Override // p000.f35
    /* JADX INFO: renamed from: a */
    public final void mo3519a() {
    }

    @Override // p000.f35
    /* JADX INFO: renamed from: l */
    public final void mo3523l() {
    }

    @Override // p000.f35
    /* JADX INFO: renamed from: d */
    public final void mo3521d(Bundle bundle) {
    }

    @Override // p000.f35
    /* JADX INFO: renamed from: q */
    public final void mo3525q(n60 n60Var, C2826t9 c2826t9, boolean z) {
    }
}
