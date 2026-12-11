package p000;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ec1 extends AbstractC1554i2 {
    public static final Parcelable.Creator<ec1> CREATOR = new gn5(19);

    /* JADX INFO: renamed from: D */
    public static final Scope[] f4231D = new Scope[0];

    /* JADX INFO: renamed from: E */
    public static final sw0[] f4232E = new sw0[0];

    /* JADX INFO: renamed from: A */
    public final int f4233A;

    /* JADX INFO: renamed from: B */
    public boolean f4234B;

    /* JADX INFO: renamed from: C */
    public final String f4235C;

    /* JADX INFO: renamed from: a */
    public final int f4236a;

    /* JADX INFO: renamed from: b */
    public final int f4237b;

    /* JADX INFO: renamed from: c */
    public final int f4238c;

    /* JADX INFO: renamed from: d */
    public String f4239d;

    /* JADX INFO: renamed from: e */
    public IBinder f4240e;

    /* JADX INFO: renamed from: f */
    public Scope[] f4241f;

    /* JADX INFO: renamed from: v */
    public Bundle f4242v;

    /* JADX INFO: renamed from: w */
    public Account f4243w;

    /* JADX INFO: renamed from: x */
    public sw0[] f4244x;

    /* JADX INFO: renamed from: y */
    public sw0[] f4245y;

    /* JADX INFO: renamed from: z */
    public final boolean f4246z;

    public ec1(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, sw0[] sw0VarArr, sw0[] sw0VarArr2, boolean z, int i4, boolean z2, String str2) {
        Account account2;
        Scope[] scopeArr2 = scopeArr == null ? f4231D : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        sw0[] sw0VarArr3 = f4232E;
        sw0[] sw0VarArr4 = sw0VarArr == null ? sw0VarArr3 : sw0VarArr;
        sw0VarArr3 = sw0VarArr2 != null ? sw0VarArr2 : sw0VarArr3;
        this.f4236a = i;
        this.f4237b = i2;
        this.f4238c = i3;
        if ("com.google.android.gms".equals(str)) {
            this.f4239d = "com.google.android.gms";
        } else {
            this.f4239d = str;
        }
        if (i < 2) {
            account2 = null;
            if (iBinder != null) {
                int i5 = AbstractBinderC2351j3.f8135b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                IInterface j76Var = iInterfaceQueryLocalInterface instanceof xj1 ? (xj1) iInterfaceQueryLocalInterface : new j76(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 3);
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    try {
                        j76 j76Var2 = (j76) j76Var;
                        Parcel parcelM7043Q = j76Var2.m7043Q(j76Var2.m7045S(), 2);
                        Account account3 = (Account) bm5.m1576a(parcelM7043Q, Account.CREATOR);
                        parcelM7043Q.recycle();
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        account2 = account3;
                    } catch (RemoteException unused) {
                        Log.w("AccountAccessor", "Remote account accessor probably died");
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    }
                } catch (Throwable th) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    throw th;
                }
            }
        } else {
            this.f4240e = iBinder;
            account2 = account;
        }
        this.f4243w = account2;
        this.f4241f = scopeArr2;
        this.f4242v = bundle2;
        this.f4244x = sw0VarArr4;
        this.f4245y = sw0VarArr3;
        this.f4246z = z;
        this.f4233A = i4;
        this.f4234B = z2;
        this.f4235C = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        gn5.m4237a(this, parcel, i);
    }
}
