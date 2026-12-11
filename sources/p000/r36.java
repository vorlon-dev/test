package p000;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class r36 extends od1 {
    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: c */
    public final IInterface mo3291c(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.fido.fido2.internal.regular.IFido2AppService");
        return iInterfaceQueryLocalInterface instanceof p66 ? (p66) iInterfaceQueryLocalInterface : new p66(iBinder, "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService");
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: g */
    public final sw0[] mo3292g() {
        return new sw0[]{im4.f7314e, im4.f7313d};
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: i */
    public final Bundle mo4430i() {
        Bundle bundle = new Bundle();
        bundle.putString("FIDO2_ACTION_START_SERVICE", "com.google.android.gms.fido.fido2.regular.START");
        return bundle;
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: j */
    public final int mo3293j() {
        return 13000000;
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: n */
    public final String mo3294n() {
        return "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService";
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: p */
    public final String mo3295p() {
        return "com.google.android.gms.fido.fido2.regular.START";
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: u */
    public final boolean mo4431u() {
        return true;
    }
}
