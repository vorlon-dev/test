package p000;

import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rp3 extends Binder implements yo1 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f14932b = 0;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ sp3 f14933a;

    public rp3(sp3 sp3Var) {
        this.f14933a = sp3Var;
        attachInterface(this, yo1.f19884m);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = yo1.f19884m;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        mo9627v(parcel.readInt(), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
        return true;
    }

    @Override // p000.yo1
    /* JADX INFO: renamed from: v */
    public final void mo9627v(int i, Bundle bundle) {
        sp3 sp3Var = this.f14933a;
        Handler handler = sp3Var.mHandler;
        if (handler != null) {
            handler.post(new RunnableC0517cc(i, sp3Var, 2, bundle));
        } else {
            sp3Var.onReceiveResult(i, bundle);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
