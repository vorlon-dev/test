package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class s55 extends od1 {

    /* JADX INFO: renamed from: F */
    public final C2659pg f15205F;

    public s55(Context context, Looper looper, kz0 kz0Var, C2659pg c2659pg, ee1 ee1Var, fe1 fe1Var) {
        super(context, looper, 68, kz0Var, ee1Var, fe1Var, 0);
        c2659pg = c2659pg == null ? C2659pg.f13413c : c2659pg;
        kx4 kx4Var = new kx4();
        kx4Var.f9527a = Boolean.FALSE;
        C2659pg c2659pg2 = C2659pg.f13413c;
        c2659pg.getClass();
        kx4Var.f9527a = Boolean.valueOf(c2659pg.f13414a);
        kx4Var.f9528b = c2659pg.f13415b;
        kx4Var.f9528b = i55.m4822a();
        this.f15205F = new C2659pg(kx4Var);
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: c */
    public final IInterface mo3291c(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return iInterfaceQueryLocalInterface instanceof u55 ? (u55) iInterfaceQueryLocalInterface : new u55(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", 2);
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: i */
    public final Bundle mo4430i() {
        C2659pg c2659pg = this.f15205F;
        c2659pg.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", c2659pg.f13414a);
        bundle.putString("log_session_id", c2659pg.f13415b);
        return bundle;
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: j */
    public final int mo3293j() {
        return 12800000;
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: n */
    public final String mo3294n() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: p */
    public final String mo3295p() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
