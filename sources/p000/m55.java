package p000;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ChromeCustomTabsActivity;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class m55 extends w35 implements IInterface {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f10357b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ o55 f10358c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m55(o55 o55Var, int i) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", 1);
        this.f10357b = i;
        this.f10358c = o55Var;
    }

    @Override // p000.w35
    /* JADX INFO: renamed from: R */
    public final boolean mo2908R(int i, Parcel parcel, Parcel parcel2) {
        o55 o55Var = this.f10358c;
        int i2 = this.f10357b;
        switch (i) {
            case ChromeCustomTabsActivity.NO_HISTORY_CHROME_CUSTOM_TAB_REQUEST_CODE /* 101 */:
                k55.m6688b(parcel);
                qg1.m9196d();
                return false;
            case 102:
                Status status = (Status) k55.m6687a(parcel, Status.CREATOR);
                k55.m6688b(parcel);
                switch (i2) {
                    case 0:
                        o55Var.m2039f(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
                break;
            case 103:
                Status status2 = (Status) k55.m6687a(parcel, Status.CREATOR);
                k55.m6688b(parcel);
                switch (i2) {
                    case 1:
                        o55Var.m2039f(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
