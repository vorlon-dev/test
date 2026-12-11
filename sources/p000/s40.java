package p000;

import android.window.OnBackInvokedDispatcher;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s40 implements c72 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15180a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f15181b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f15182c;

    public /* synthetic */ s40(int i, Object obj, Object obj2) {
        this.f15180a = i;
        this.f15181b = obj;
        this.f15182c = obj2;
    }

    @Override // p000.c72
    /* JADX INFO: renamed from: z */
    public final void mo128z(f72 f72Var, u62 u62Var) {
        int i = this.f15180a;
        Object obj = this.f15182c;
        Object obj2 = this.f15181b;
        switch (i) {
            case 0:
                c33 c33Var = (c33) obj2;
                d50 d50Var = (d50) obj;
                c33Var.getClass();
                if (u62Var == u62.ON_CREATE) {
                    OnBackInvokedDispatcher onBackInvokedDispatcherM9938a = t40.f15846a.m9938a(d50Var);
                    onBackInvokedDispatcherM9938a.getClass();
                    c33Var.f1998e = onBackInvokedDispatcherM9938a;
                    c33Var.m1812d(c33Var.f2000g);
                }
                break;
            default:
                pj2 pj2Var = (pj2) obj2;
                fk2 fk2Var = (fk2) obj;
                pj2Var.getClass();
                if (u62Var == u62.ON_DESTROY) {
                    pj2Var.m8909b(fk2Var);
                }
                break;
        }
    }
}
