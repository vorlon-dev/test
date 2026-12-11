package p000;

import java.util.Set;

/* JADX INFO: renamed from: j7 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2355j7 extends oq4 {
    @Override // p000.oq4
    /* JADX INFO: renamed from: e */
    public final void mo4826e(q10 q10Var, Set set) {
        synchronized (q10Var) {
            try {
                if (q10Var.f8985w == null) {
                    q10Var.f8985w = set;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.oq4
    /* JADX INFO: renamed from: g */
    public final int mo4827g(q10 q10Var) {
        int i;
        synchronized (q10Var) {
            i = q10Var.f8986x - 1;
            q10Var.f8986x = i;
        }
        return i;
    }
}
