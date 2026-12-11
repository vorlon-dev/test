package p000;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class sp3 implements Parcelable {
    public static final Parcelable.Creator<sp3> CREATOR = new d65(13);
    final Handler mHandler;
    final boolean mLocal;
    yo1 mReceiver;

    public sp3(Parcel parcel) {
        this.mLocal = false;
        yo1 yo1Var = null;
        this.mHandler = null;
        IBinder strongBinder = parcel.readStrongBinder();
        int i = rp3.f14932b;
        if (strongBinder != null) {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(yo1.f19884m);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof yo1)) {
                xo1 xo1Var = new xo1();
                xo1Var.f19094a = strongBinder;
                yo1Var = xo1Var;
            } else {
                yo1Var = (yo1) iInterfaceQueryLocalInterface;
            }
        }
        this.mReceiver = yo1Var;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void send(int i, Bundle bundle) {
        if (this.mLocal) {
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.post(new RunnableC0517cc(i, this, 2, bundle));
                return;
            } else {
                onReceiveResult(i, bundle);
                return;
            }
        }
        yo1 yo1Var = this.mReceiver;
        if (yo1Var != null) {
            try {
                yo1Var.mo9627v(i, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            try {
                if (this.mReceiver == null) {
                    this.mReceiver = new rp3(this);
                }
                parcel.writeStrongBinder(this.mReceiver.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public sp3(Handler handler) {
        this.mLocal = true;
        this.mHandler = handler;
    }

    public void onReceiveResult(int i, Bundle bundle) {
    }
}
