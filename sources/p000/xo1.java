package p000;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xo1 implements yo1 {

    /* JADX INFO: renamed from: a */
    public IBinder f19094a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f19094a;
    }

    @Override // p000.yo1
    /* JADX INFO: renamed from: v */
    public final void mo9627v(int i, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(yo1.f19884m);
            parcelObtain.writeInt(i);
            parcelObtain.writeTypedObject(bundle, 0);
            this.f19094a.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
