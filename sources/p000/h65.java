package p000;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class h65 implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f6394a;

    public h65(IBinder iBinder) {
        this.f6394a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f6394a;
    }

    /* JADX INFO: renamed from: b */
    public final void m4434b(jn5 jn5Var, ec1 ec1Var) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(jn5Var);
            parcelObtain.writeInt(1);
            gn5.m4237a(ec1Var, parcelObtain, 0);
            this.f6394a.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
