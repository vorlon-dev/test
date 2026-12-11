package p000;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lz5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10283a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ t56 f10284b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ a16 f10285c;

    public lz5(a16 a16Var, t56 t56Var) {
        this.f10283a = 4;
        this.f10284b = t56Var;
        Objects.requireNonNull(a16Var);
        this.f10285c = a16Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i = this.f10283a;
        t56 t56Var = this.f10284b;
        a16 a16Var = this.f10285c;
        switch (i) {
            case 0:
                zq5 zq5Var = a16Var.f29d;
                gu5 gu5Var = (gu5) a16Var.f19021a;
                if (zq5Var != null) {
                    try {
                        zq5Var.mo5760G(t56Var);
                    } catch (RemoteException e) {
                        cs5 cs5Var = gu5Var.f6170f;
                        gu5.m4323m(cs5Var);
                        cs5Var.f3248f.m12036b(e, "Failed to reset data on the service: remote exception");
                    }
                    a16Var.m103b0();
                } else {
                    cs5 cs5Var2 = gu5Var.f6170f;
                    gu5.m4323m(cs5Var2);
                    cs5Var2.f3248f.m12035a("Failed to reset data on the service: not connected to service");
                }
                break;
            case 1:
                zq5 zq5Var2 = a16Var.f29d;
                gu5 gu5Var2 = (gu5) a16Var.f19021a;
                if (zq5Var2 == null) {
                    cs5 cs5Var3 = gu5Var2.f6170f;
                    gu5.m4323m(cs5Var3);
                    cs5Var3.f3248f.m12035a("Discarding data. Failed to send app launch");
                } else {
                    try {
                        fh5 fh5Var = gu5Var2.f6168d;
                        sq5 sq5Var = tq5.f16382W0;
                        if (fh5Var.m3630Z(null, sq5Var)) {
                            a16Var.m108g0(zq5Var2, null, t56Var);
                        }
                        zq5Var2.mo5779x(t56Var);
                        gu5Var2.m4330o().m8934T();
                        gu5Var2.f6168d.m3630Z(null, sq5Var);
                        a16Var.m108g0(zq5Var2, null, t56Var);
                        a16Var.m103b0();
                    } catch (RemoteException e2) {
                        cs5 cs5Var4 = gu5Var2.f6170f;
                        gu5.m4323m(cs5Var4);
                        cs5Var4.f3248f.m12036b(e2, "Failed to send app launch to the service");
                        return;
                    }
                }
                break;
            case 2:
                zq5 zq5Var3 = a16Var.f29d;
                gu5 gu5Var3 = (gu5) a16Var.f19021a;
                if (zq5Var3 == null) {
                    cs5 cs5Var5 = gu5Var3.f6170f;
                    gu5.m4323m(cs5Var5);
                    cs5Var5.f3251x.m12035a("Failed to send app backgrounded");
                } else {
                    try {
                        zq5Var3.mo5761M(t56Var);
                        a16Var.m103b0();
                    } catch (RemoteException e3) {
                        cs5 cs5Var6 = gu5Var3.f6170f;
                        gu5.m4323m(cs5Var6);
                        cs5Var6.f3248f.m12036b(e3, "Failed to send app backgrounded to the service");
                        return;
                    }
                }
                break;
            case 3:
                zq5 zq5Var4 = a16Var.f29d;
                gu5 gu5Var4 = (gu5) a16Var.f19021a;
                if (zq5Var4 == null) {
                    cs5 cs5Var7 = gu5Var4.f6170f;
                    gu5.m4323m(cs5Var7);
                    cs5Var7.f3248f.m12035a("Failed to send measurementEnabled to service");
                } else {
                    try {
                        zq5Var4.mo5774m(t56Var);
                        a16Var.m103b0();
                    } catch (RemoteException e4) {
                        cs5 cs5Var8 = gu5Var4.f6170f;
                        gu5.m4323m(cs5Var8);
                        cs5Var8.f3248f.m12036b(e4, "Failed to send measurementEnabled to the service");
                        return;
                    }
                }
                break;
            default:
                zq5 zq5Var5 = a16Var.f29d;
                gu5 gu5Var5 = (gu5) a16Var.f19021a;
                if (zq5Var5 == null) {
                    cs5 cs5Var9 = gu5Var5.f6170f;
                    gu5.m4323m(cs5Var9);
                    cs5Var9.f3248f.m12035a("Failed to send consent settings to service");
                } else {
                    try {
                        zq5Var5.mo5758D(t56Var);
                        a16Var.m103b0();
                    } catch (RemoteException e5) {
                        cs5 cs5Var10 = gu5Var5.f6170f;
                        gu5.m4323m(cs5Var10);
                        cs5Var10.f3248f.m12036b(e5, "Failed to send consent settings to the service");
                    }
                }
                break;
        }
    }

    public /* synthetic */ lz5(a16 a16Var, t56 t56Var, int i) {
        this.f10283a = i;
        this.f10284b = t56Var;
        this.f10285c = a16Var;
    }
}
