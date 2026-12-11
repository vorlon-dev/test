package p000;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o06 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11527a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ a16 f11528b;

    public /* synthetic */ o06(a16 a16Var, int i) {
        this.f11527a = i;
        this.f11528b = a16Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f11527a;
        a16 a16Var = this.f11528b;
        switch (i) {
            case 0:
                a16Var.m96U();
                break;
            case 1:
                gu5 gu5Var = (gu5) a16Var.f19021a;
                zq5 zq5Var = a16Var.f29d;
                if (zq5Var == null) {
                    cs5 cs5Var = gu5Var.f6170f;
                    gu5.m4323m(cs5Var);
                    cs5Var.f3248f.m12035a("Failed to send Dma consent settings to service");
                } else {
                    try {
                        zq5Var.mo5775o(a16Var.m106e0(false));
                        a16Var.m103b0();
                    } catch (RemoteException e) {
                        cs5 cs5Var2 = gu5Var.f6170f;
                        gu5.m4323m(cs5Var2);
                        cs5Var2.f3248f.m12036b(e, "Failed to send Dma consent settings to the service");
                        return;
                    }
                }
                break;
            default:
                gu5 gu5Var2 = (gu5) a16Var.f19021a;
                zq5 zq5Var2 = a16Var.f29d;
                if (zq5Var2 == null) {
                    cs5 cs5Var3 = gu5Var2.f6170f;
                    gu5.m4323m(cs5Var3);
                    cs5Var3.f3248f.m12035a("Failed to send storage consent settings to service");
                } else {
                    try {
                        zq5Var2.mo5756B(a16Var.m106e0(false));
                        a16Var.m103b0();
                    } catch (RemoteException e2) {
                        cs5 cs5Var4 = gu5Var2.f6170f;
                        gu5.m4323m(cs5Var4);
                        cs5Var4.f3248f.m12036b(e2, "Failed to send storage consent settings to the service");
                    }
                }
                break;
        }
    }
}
