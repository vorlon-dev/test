package p000;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class t24 extends od1 {

    /* JADX INFO: renamed from: F */
    public final boolean f15810F;

    /* JADX INFO: renamed from: G */
    public final kz0 f15811G;

    /* JADX INFO: renamed from: H */
    public final Bundle f15812H;

    /* JADX INFO: renamed from: I */
    public final Integer f15813I;

    public t24(Context context, Looper looper, kz0 kz0Var, Bundle bundle, ee1 ee1Var, fe1 fe1Var) {
        super(context, looper, 44, kz0Var, ee1Var, fe1Var, 0);
        this.f15810F = true;
        this.f15811G = kz0Var;
        this.f15812H = bundle;
        this.f15813I = (Integer) kz0Var.f9550v;
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: c */
    public final IInterface mo3291c(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof g45 ? (g45) iInterfaceQueryLocalInterface : new g45(iBinder, "com.google.android.gms.signin.internal.ISignInService", 1);
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: i */
    public final Bundle mo4430i() {
        kz0 kz0Var = this.f15811G;
        boolean zEquals = this.f19860h.getPackageName().equals((String) kz0Var.f9544a);
        Bundle bundle = this.f15812H;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) kz0Var.f9544a);
        }
        return bundle;
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: j */
    public final int mo3293j() {
        return 12451000;
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: n */
    public final String mo3294n() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: p */
    public final String mo3295p() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // p000.AbstractC3053yn
    /* JADX INFO: renamed from: t */
    public final boolean mo9928t() {
        return this.f15810F;
    }

    /* JADX INFO: renamed from: x */
    public final void m9929x(w35 w35Var) {
        try {
            this.f15811G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount googleSignInAccountM9057b = "<<default account>>".equals(account.name) ? q64.m9055a(this.f19860h).m9057b() : null;
            Integer num = this.f15813I;
            lh0.m7228k(num);
            y45 y45Var = new y45(2, account, num.intValue(), googleSignInAccountM9057b);
            g45 g45Var = (g45) m11717m();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(g45Var.f9617c);
            int i = v35.f17451a;
            parcelObtain.writeInt(1);
            int iM10305v0 = u30.m10305v0(parcelObtain, 20293);
            u30.m10303u0(parcelObtain, 1, 4);
            parcelObtain.writeInt(1);
            u30.m10275e0(parcelObtain, 2, y45Var, 0);
            u30.m10313z0(parcelObtain, iM10305v0);
            parcelObtain.writeStrongBinder(w35Var);
            g45Var.m7049c(parcelObtain, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                w35Var.mo10838Q(new p45(1, new n60(8, null, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }
}
