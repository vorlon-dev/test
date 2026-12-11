package p000;

import android.view.View;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class o61 implements c72 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11636a;

    /* JADX INFO: renamed from: b */
    public final Object f11637b;

    public /* synthetic */ o61(Object obj, int i) {
        this.f11636a = i;
        this.f11637b = obj;
    }

    @Override // p000.c72
    /* JADX INFO: renamed from: z */
    public final void mo128z(f72 f72Var, u62 u62Var) {
        View view;
        int i = this.f11636a;
        Object obj = this.f11637b;
        switch (i) {
            case 0:
                if (u62Var != u62.ON_STOP || (view = ((t61) obj).mView) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
                return;
            case 1:
                d50 d50Var = (d50) obj;
                d50.access$ensureViewModelStore(d50Var);
                d50Var.getLifecycle().mo4829b(this);
                return;
            case 2:
                new HashMap();
                fb1[] fb1VarArr = (fb1[]) obj;
                if (fb1VarArr.length > 0) {
                    fb1 fb1Var = fb1VarArr[0];
                    throw null;
                }
                if (fb1VarArr.length <= 0) {
                    return;
                }
                fb1 fb1Var2 = fb1VarArr[0];
                throw null;
            default:
                if (u62Var != u62.ON_CREATE) {
                    a73.m207r(u62Var, "Next event must be ON_CREATE, it was ");
                    return;
                } else {
                    f72Var.getLifecycle().mo4829b(this);
                    ((gt3) obj).m4308a();
                    return;
                }
        }
    }
}
