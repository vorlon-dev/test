package p000;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class t46 implements zv5 {

    /* JADX INFO: renamed from: a */
    public final an5 f15866a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AppMeasurementDynamiteService f15867b;

    public t46(AppMeasurementDynamiteService appMeasurementDynamiteService, an5 an5Var) {
        this.f15867b = appMeasurementDynamiteService;
        this.f15866a = an5Var;
    }

    @Override // p000.zv5
    /* JADX INFO: renamed from: a */
    public final void mo3705a(String str, String str2, Bundle bundle, long j) {
        try {
            this.f15866a.mo427d(str, str2, bundle, j);
        } catch (RemoteException e) {
            gu5 gu5Var = this.f15867b.f2453a;
            if (gu5Var != null) {
                cs5 cs5Var = gu5Var.f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3251x.m12036b(e, "Event listener threw exception");
            }
        }
    }
}
