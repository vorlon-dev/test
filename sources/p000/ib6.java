package p000;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ib6 extends od1 {
    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: c */
    public final /* synthetic */ IInterface mo3291c(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        return iInterfaceQueryLocalInterface instanceof ms5 ? (ms5) iInterfaceQueryLocalInterface : new ms5(iBinder);
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: g */
    public final sw0[] mo3292g() {
        return ym4.f19844d;
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: j */
    public final int mo3293j() {
        return 12451000;
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: n */
    public final String mo3294n() {
        return "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService";
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: p */
    public final String mo3295p() {
        return "com.google.android.gms.auth.api.phone.service.SmsRetrieverApiService.START";
    }
}
