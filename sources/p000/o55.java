package p000;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class o55 extends BasePendingResult {

    /* JADX INFO: renamed from: m */
    public final C2647p9 f11629m;

    /* JADX INFO: renamed from: n */
    public final C2826t9 f11630n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ int f11631o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o55(GoogleApiClient googleApiClient, int i) {
        super(googleApiClient);
        this.f11631o = i;
        lh0.m7229l(googleApiClient, "GoogleApiClient must not be null");
        C2826t9 c2826t9 = AbstractC2702qg.f14132a;
        lh0.m7229l(c2826t9, "Api must not be null");
        this.f11629m = c2826t9.f15953b;
        this.f11630n = c2826t9;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ op3 mo1834c(Status status) {
        int i = this.f11631o;
        return status;
    }

    /* JADX INFO: renamed from: i */
    public final void m7962i(od1 od1Var) {
        switch (this.f11631o) {
            case 0:
                l55 l55Var = (l55) od1Var;
                t55 t55Var = (t55) l55Var.m11717m();
                m55 m55Var = new m55(this, 0);
                GoogleSignInOptions googleSignInOptions = l55Var.f9689F;
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(t55Var.f9617c);
                int i = k55.f8962a;
                parcelObtain.writeStrongBinder(m55Var);
                k55.m6689c(parcelObtain, googleSignInOptions);
                t55Var.m7050u(parcelObtain, 102);
                break;
            default:
                l55 l55Var2 = (l55) od1Var;
                t55 t55Var2 = (t55) l55Var2.m11717m();
                m55 m55Var2 = new m55(this, 1);
                GoogleSignInOptions googleSignInOptions2 = l55Var2.f9689F;
                Parcel parcelObtain2 = Parcel.obtain();
                parcelObtain2.writeInterfaceToken(t55Var2.f9617c);
                int i2 = k55.f8962a;
                parcelObtain2.writeStrongBinder(m55Var2);
                k55.m6689c(parcelObtain2, googleSignInOptions2);
                t55Var2.m7050u(parcelObtain2, 103);
                break;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m7963j(Status status) {
        lh0.m7222e("Failed result must not be success", !(status.f2424a <= 0));
        m2039f(mo1834c(status));
    }
}
