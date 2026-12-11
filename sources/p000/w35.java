package p000;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w35 extends Binder implements IInterface {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18050a;

    public w35(String str, int i) {
        this.f18050a = i;
        switch (i) {
            case 2:
                attachInterface(this, str);
                break;
            default:
                attachInterface(this, str);
                break;
        }
    }

    /* JADX INFO: renamed from: Q */
    public abstract void mo10838Q(p45 p45Var);

    /* JADX INFO: renamed from: R */
    public abstract boolean mo2908R(int i, Parcel parcel, Parcel parcel2);

    /* JADX INFO: renamed from: S */
    public boolean mo3208S(int i, Parcel parcel, Parcel parcel2) {
        return false;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int i = this.f18050a;
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (this.f18050a) {
            case 0:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                switch (i) {
                    case 3:
                        v35.m10559b(parcel);
                        break;
                    case 4:
                        v35.m10559b(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        v35.m10559b(parcel);
                        break;
                    case 7:
                        v35.m10559b(parcel);
                        break;
                    case 8:
                        p45 p45Var = (p45) v35.m10558a(parcel, p45.CREATOR);
                        v35.m10559b(parcel);
                        mo10838Q(p45Var);
                        break;
                    case 9:
                        v35.m10559b(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
            case 1:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return mo2908R(i, parcel, parcel2);
            default:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return mo3208S(i, parcel, parcel2);
        }
    }

    public w35() {
        this.f18050a = 0;
        attachInterface(this, "com.google.android.gms.signin.internal.ISignInCallbacks");
    }
}
