package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class w55 extends od1 {

    /* JADX INFO: renamed from: F */
    public final Bundle f18071F;

    public w55(Context context, Looper looper, kz0 kz0Var, ee1 ee1Var, fe1 fe1Var) {
        super(context, looper, 223, kz0Var, ee1Var, fe1Var, 0);
        this.f18071F = new Bundle();
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: c */
    public final IInterface mo3291c(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ICredentialSavingService");
        return iInterfaceQueryLocalInterface instanceof b55 ? (b55) iInterfaceQueryLocalInterface : new b55(iBinder, "com.google.android.gms.auth.api.identity.internal.ICredentialSavingService", 2);
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: g */
    public final sw0[] mo3292g() {
        return tx3.f16551f;
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: i */
    public final Bundle mo4430i() {
        return this.f18071F;
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: j */
    public final int mo3293j() {
        return 17895000;
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: n */
    public final String mo3294n() {
        return "com.google.android.gms.auth.api.identity.internal.ICredentialSavingService";
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: p */
    public final String mo3295p() {
        return "com.google.android.gms.auth.api.identity.service.credentialsaving.START";
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: q */
    public final boolean mo3296q() {
        return true;
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: u */
    public final boolean mo4431u() {
        return true;
    }
}
