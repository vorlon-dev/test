package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class iq3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7475a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ wx4 f7476b;

    public /* synthetic */ iq3(wx4 wx4Var, int i) {
        this.f7475a = i;
        this.f7476b = wx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f7475a;
        wx4 wx4Var = this.f7476b;
        switch (i) {
            case 0:
                uf2 uf2Var = (uf2) wx4Var.f18596c;
                uf2Var.f16987z = true;
                l00 l00Var = uf2Var.f16982u;
                lx4 lx4Var = uf2Var.f16980s;
                l00Var.mo1553h((j64) lx4Var.f10255b, (k00) lx4Var.f10256c, (fl2) lx4Var.f10257d);
                break;
            default:
                uf2 uf2Var2 = (uf2) wx4Var.f18596c;
                if (!uf2Var2.f16987z) {
                    uf2Var2.f16982u.mo1552g();
                }
                break;
        }
    }
}
