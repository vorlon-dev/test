package p000;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jn5 extends w35 {

    /* JADX INFO: renamed from: b */
    public AbstractC3053yn f8581b;

    /* JADX INFO: renamed from: c */
    public final int f8582c;

    public jn5(AbstractC3053yn abstractC3053yn, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 2);
        this.f8581b = abstractC3053yn;
        this.f8582c = i;
    }

    @Override // p000.w35
    /* JADX INFO: renamed from: S */
    public final boolean mo3208S(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int i2 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) bm5.m1576a(parcel, Bundle.CREATOR);
            bm5.m1578c(parcel);
            lh0.m7229l(this.f8581b, "onPostInitComplete can be called only once per call to getRemoteService");
            AbstractC3053yn abstractC3053yn = this.f8581b;
            int i3 = this.f8582c;
            abstractC3053yn.getClass();
            rp5 rp5Var = new rp5(abstractC3053yn, i2, strongBinder, bundle);
            ek5 ek5Var = abstractC3053yn.f19863k;
            ek5Var.sendMessage(ek5Var.obtainMessage(1, i3, -1, rp5Var));
            this.f8581b = null;
        } else if (i == 2) {
            parcel.readInt();
            bm5.m1578c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int i4 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            ev5 ev5Var = (ev5) bm5.m1576a(parcel, ev5.CREATOR);
            bm5.m1578c(parcel);
            AbstractC3053yn abstractC3053yn2 = this.f8581b;
            lh0.m7229l(abstractC3053yn2, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            lh0.m7228k(ev5Var);
            abstractC3053yn2.f19851B = ev5Var;
            if (abstractC3053yn2.mo4431u()) {
                q60 q60Var = ev5Var.f4619d;
                gr3 gr3VarM4280u = gr3.m4280u();
                hr3 hr3Var = q60Var == null ? null : q60Var.f13872a;
                synchronized (gr3VarM4280u) {
                    try {
                        if (hr3Var == null) {
                            hr3Var = gr3.f6094d;
                        } else {
                            hr3 hr3Var2 = (hr3) gr3VarM4280u.f6099b;
                            if (hr3Var2 == null || hr3Var2.f6759a < hr3Var.f6759a) {
                            }
                        }
                        gr3VarM4280u.f6099b = hr3Var;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            Bundle bundle2 = ev5Var.f4616a;
            lh0.m7229l(this.f8581b, "onPostInitComplete can be called only once per call to getRemoteService");
            AbstractC3053yn abstractC3053yn3 = this.f8581b;
            int i5 = this.f8582c;
            abstractC3053yn3.getClass();
            rp5 rp5Var2 = new rp5(abstractC3053yn3, i4, strongBinder2, bundle2);
            ek5 ek5Var2 = abstractC3053yn3.f19863k;
            ek5Var2.sendMessage(ek5Var2.obtainMessage(1, i5, -1, rp5Var2));
            this.f8581b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
