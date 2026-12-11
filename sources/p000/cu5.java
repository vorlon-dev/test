package p000;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class cu5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3265a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ tm5 f3266b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AppMeasurementDynamiteService f3267c;

    public /* synthetic */ cu5(AppMeasurementDynamiteService appMeasurementDynamiteService, tm5 tm5Var, int i) {
        this.f3265a = i;
        this.f3266b = tm5Var;
        this.f3267c = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = false;
        switch (this.f3265a) {
            case 0:
                a16 a16VarM4331p = this.f3267c.f2453a.m4331p();
                tm5 tm5Var = this.f3266b;
                a16VarM4331p.mo1242N();
                a16VarM4331p.m11056P();
                a16VarM4331p.m104c0(new uk0(a16VarM4331p, a16VarM4331p.m106e0(false), tm5Var, 20));
                break;
            default:
                AppMeasurementDynamiteService appMeasurementDynamiteService = this.f3267c;
                j46 j46Var = appMeasurementDynamiteService.f2453a.f6173x;
                gu5.m4321k(j46Var);
                gu5 gu5Var = appMeasurementDynamiteService.f2453a;
                if (gu5Var.f6158N != null && gu5Var.f6158N.booleanValue()) {
                    z = true;
                }
                j46Var.m6270G0(this.f3266b, z);
                break;
        }
    }
}
