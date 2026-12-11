package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class x45 extends od1 {

    /* JADX INFO: renamed from: F */
    public final uc4 f18713F;

    public x45(Context context, Looper looper, kz0 kz0Var, uc4 uc4Var, ee1 ee1Var, fe1 fe1Var) {
        super(context, looper, 270, kz0Var, ee1Var, fe1Var, 0);
        this.f18713F = uc4Var;
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: c */
    public final IInterface mo3291c(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof n45 ? (n45) iInterfaceQueryLocalInterface : new n45(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", 1);
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: g */
    public final sw0[] mo3292g() {
        return yk3.f19812f;
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: i */
    public final Bundle mo4430i() {
        uc4 uc4Var = this.f18713F;
        uc4Var.getClass();
        Bundle bundle = new Bundle();
        String str = uc4Var.f16894a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: j */
    public final int mo3293j() {
        return 203400000;
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: n */
    public final String mo3294n() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: p */
    public final String mo3295p() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: q */
    public final boolean mo3296q() {
        return true;
    }
}
