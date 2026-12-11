package p000;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class v25 extends g35 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f17435b = 0;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f17436c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f17437d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v25(w25 w25Var, f35 f35Var, n60 n60Var) {
        super(f35Var);
        this.f17436c = n60Var;
        this.f17437d = w25Var;
    }

    @Override // p000.g35
    /* JADX INFO: renamed from: a */
    public final void mo4011a() {
        xj1 j76Var;
        int i = this.f17435b;
        Object obj = this.f17437d;
        Object obj2 = this.f17436c;
        switch (i) {
            case 0:
                ((w25) obj).f18037d.m11874h((n60) obj2);
                break;
            default:
                z25 z25Var = (z25) obj2;
                p45 p45Var = (p45) obj;
                if (z25Var.m11876j(0)) {
                    n60 n60Var = p45Var.f13138b;
                    if (n60Var.m7672j()) {
                        a55 a55Var = p45Var.f13139c;
                        lh0.m7228k(a55Var);
                        n60 n60Var2 = a55Var.f101c;
                        if (!n60Var2.m7672j()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(n60Var2)), new Exception());
                            z25Var.m11874h(n60Var2);
                        } else {
                            z25Var.f20239C = true;
                            IBinder iBinder = a55Var.f100b;
                            if (iBinder == null) {
                                j76Var = null;
                            } else {
                                int i2 = AbstractBinderC2351j3.f8135b;
                                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                j76Var = iInterfaceQueryLocalInterface instanceof xj1 ? (xj1) iInterfaceQueryLocalInterface : new j76(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 3);
                            }
                            lh0.m7228k(j76Var);
                            z25Var.f20240D = j76Var;
                            z25Var.f20241E = a55Var.f102d;
                            z25Var.f20242F = a55Var.f103e;
                            z25Var.m11870c();
                        }
                    } else if (z25Var.f20237A && !n60Var.m7671i()) {
                        z25Var.m11873g();
                        z25Var.m11870c();
                    } else {
                        z25Var.m11874h(n60Var);
                    }
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v25(x25 x25Var, z25 z25Var, z25 z25Var2, p45 p45Var) {
        super(z25Var);
        this.f17436c = z25Var2;
        this.f17437d = p45Var;
    }
}
