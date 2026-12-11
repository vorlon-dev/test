package p000;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y16 {

    /* JADX INFO: renamed from: a */
    public static final hn5 f19333a;

    /* JADX INFO: renamed from: b */
    public static final hn5 f19334b;

    /* JADX INFO: renamed from: c */
    public static volatile e95 f19335c;

    /* JADX INFO: renamed from: d */
    public static final Object f19336d;

    /* JADX INFO: renamed from: e */
    public static Context f19337e;

    static {
        new hn5(dv5.m3207V("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"), 0);
        new hn5(dv5.m3207V("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"), 1);
        new hn5(dv5.m3207V("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"), 2);
        new hn5(dv5.m3207V("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"), 3);
        f19333a = new hn5(dv5.m3207V("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"), 4);
        f19334b = new hn5(dv5.m3207V("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"), 5);
        f19336d = new Object();
    }

    /* JADX INFO: renamed from: a */
    public static void m11456a() {
        e95 i75Var;
        if (f19335c != null) {
            return;
        }
        lh0.m7228k(f19337e);
        synchronized (f19336d) {
            try {
                if (f19335c == null) {
                    IBinder iBinderM10098b = tp0.m10092c(f19337e, tp0.f16312d, "com.google.android.gms.googlecertificates").m10098b("com.google.android.gms.common.GoogleCertificatesImpl");
                    int i = l85.f9737b;
                    if (iBinderM10098b == null) {
                        i75Var = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderM10098b.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
                        i75Var = iInterfaceQueryLocalInterface instanceof e95 ? (e95) iInterfaceQueryLocalInterface : new i75(iBinderM10098b, "com.google.android.gms.common.internal.IGoogleCertificatesApi", 3);
                    }
                    f19335c = i75Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static pe6 m11457b(String str, lw5 lw5Var, boolean z, boolean z2) {
        try {
            m11456a();
            lh0.m7228k(f19337e);
            try {
                e95 e95Var = f19335c;
                o13 o13Var = new o13(f19337e.getPackageManager());
                i75 i75Var = (i75) e95Var;
                Parcel parcelM7045S = i75Var.m7045S();
                int i = bm5.f1639a;
                boolean z3 = true;
                parcelM7045S.writeInt(1);
                int iM10305v0 = u30.m10305v0(parcelM7045S, 20293);
                u30.m10277f0(parcelM7045S, 1, str);
                u30.m10267a0(parcelM7045S, 2, lw5Var);
                u30.m10303u0(parcelM7045S, 3, 4);
                parcelM7045S.writeInt(z ? 1 : 0);
                u30.m10303u0(parcelM7045S, 4, 4);
                parcelM7045S.writeInt(z2 ? 1 : 0);
                u30.m10313z0(parcelM7045S, iM10305v0);
                bm5.m1577b(parcelM7045S, o13Var);
                Parcel parcelM7043Q = i75Var.m7043Q(parcelM7045S, 5);
                if (parcelM7043Q.readInt() == 0) {
                    z3 = false;
                }
                parcelM7043Q.recycle();
                return z3 ? pe6.f13392d : new xc6(new kx5(z, str, lw5Var));
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                return pe6.m8889g("module call", e);
            }
        } catch (qp0 e2) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
            return pe6.m8889g("module init: ".concat(String.valueOf(e2.getMessage())), e2);
        }
    }
}
