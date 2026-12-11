package p000;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vp1 extends Binder implements wp1 {
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        up1 up1Var;
        String str = wp1.f18491q;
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
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            up1Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(up1.f17112p);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof up1)) {
                tp1 tp1Var = new tp1();
                tp1Var.f16324a = strongBinder;
                up1Var = tp1Var;
            } else {
                up1Var = (up1) iInterfaceQueryLocalInterface;
            }
        }
        xo4 xo4Var = (xo4) this;
        if (up1Var == null) {
            return true;
        }
        xo4Var.f19097a.isPermissionRevocationEnabled(new wo4());
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
