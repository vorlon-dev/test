package p000;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.browser.customtabs.BinderC0074a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rk1 extends Binder implements sk1 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f14831a = 0;

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = sk1.f15500i;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        ek1 ek1Var = null;
        switch (i) {
            case 2:
                boolean zWarmup = ((BinderC0074a) this).f621b.warmup(parcel.readLong());
                parcel2.writeNoException();
                parcel2.writeInt(zWarmup ? 1 : 0);
                return true;
            case 3:
                boolean zM495u = ((BinderC0074a) this).m495u(ke0.m6747b(parcel.readStrongBinder()), null);
                parcel2.writeNoException();
                parcel2.writeInt(zM495u ? 1 : 0);
                return true;
            case 4:
                pk1 pk1VarM6747b = ke0.m6747b(parcel.readStrongBinder());
                Uri uri = (Uri) u30.m10278g(parcel, Uri.CREATOR);
                Parcelable.Creator creator = Bundle.CREATOR;
                boolean zMo488I = ((BinderC0074a) this).mo488I(pk1VarM6747b, uri, (Bundle) u30.m10278g(parcel, creator), parcel.createTypedArrayList(creator));
                parcel2.writeNoException();
                parcel2.writeInt(zMo488I ? 1 : 0);
                return true;
            case 5:
                Bundle bundleExtraCommand = ((BinderC0074a) this).f621b.extraCommand(parcel.readString(), (Bundle) u30.m10278g(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                u30.m10285j0(parcel2, bundleExtraCommand, 1);
                return true;
            case 6:
                boolean zMo494t = ((BinderC0074a) this).mo494t(ke0.m6747b(parcel.readStrongBinder()), (Bundle) u30.m10278g(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(zMo494t ? 1 : 0);
                return true;
            case 7:
                boolean zMo487H = ((BinderC0074a) this).mo487H(ke0.m6747b(parcel.readStrongBinder()), (Uri) u30.m10278g(parcel, Uri.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(zMo487H ? 1 : 0);
                return true;
            case 8:
                int iMo497y = ((BinderC0074a) this).mo497y(ke0.m6747b(parcel.readStrongBinder()), parcel.readString(), (Bundle) u30.m10278g(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(iMo497y);
                return true;
            case 9:
                boolean zMo493q = ((BinderC0074a) this).mo493q(ke0.m6747b(parcel.readStrongBinder()), parcel.readInt(), (Uri) u30.m10278g(parcel, Uri.CREATOR), (Bundle) u30.m10278g(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(zMo493q ? 1 : 0);
                return true;
            case 10:
                boolean zM495u2 = ((BinderC0074a) this).m495u(ke0.m6747b(parcel.readStrongBinder()), BinderC0074a.m485b((Bundle) u30.m10278g(parcel, Bundle.CREATOR)));
                parcel2.writeNoException();
                parcel2.writeInt(zM495u2 ? 1 : 0);
                return true;
            case 11:
                boolean zMo496w = ((BinderC0074a) this).mo496w(ke0.m6747b(parcel.readStrongBinder()), (Uri) u30.m10278g(parcel, Uri.CREATOR), (Bundle) u30.m10278g(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(zMo496w ? 1 : 0);
                return true;
            case 12:
                pk1 pk1VarM6747b2 = ke0.m6747b(parcel.readStrongBinder());
                Uri uri2 = (Uri) u30.m10278g(parcel, Uri.CREATOR);
                int i3 = parcel.readInt();
                Bundle bundle = (Bundle) u30.m10278g(parcel, Bundle.CREATOR);
                boolean zReceiveFile = ((BinderC0074a) this).f621b.receiveFile(new ue0(pk1VarM6747b2, BinderC0074a.m485b(bundle)), uri2, i3, bundle);
                parcel2.writeNoException();
                parcel2.writeInt(zReceiveFile ? 1 : 0);
                return true;
            case 13:
                boolean zMo489L = ((BinderC0074a) this).mo489L(ke0.m6747b(parcel.readStrongBinder()), (Bundle) u30.m10278g(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(zMo489L ? 1 : 0);
                return true;
            case 14:
                boolean zMo486F = ((BinderC0074a) this).mo486F(ke0.m6747b(parcel.readStrongBinder()), parcel.readStrongBinder(), (Bundle) u30.m10278g(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(zMo486F ? 1 : 0);
                return true;
            case 15:
                pk1 pk1VarM6747b3 = ke0.m6747b(parcel.readStrongBinder());
                Uri uri3 = (Uri) u30.m10278g(parcel, Uri.CREATOR);
                Bundle bundle2 = (Bundle) u30.m10278g(parcel, Bundle.CREATOR);
                ue0 ue0Var = new ue0(pk1VarM6747b3, BinderC0074a.m485b(bundle2));
                Object[] objArr = {uri3};
                ArrayList arrayList = new ArrayList(1);
                Object obj = objArr[0];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
                ((BinderC0074a) this).f621b.prefetch(ue0Var, Collections.unmodifiableList(arrayList), lf3.m7190a(bundle2));
                parcel2.writeNoException();
                return true;
            case 16:
                pk1 pk1VarM6747b4 = ke0.m6747b(parcel.readStrongBinder());
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Uri.CREATOR);
                Bundle bundle3 = (Bundle) u30.m10278g(parcel, Bundle.CREATOR);
                ((BinderC0074a) this).f621b.prefetch(new ue0(pk1VarM6747b4, BinderC0074a.m485b(bundle3)), arrayListCreateTypedArrayList, lf3.m7190a(bundle3));
                parcel2.writeNoException();
                return true;
            case 17:
            default:
                return super.onTransact(i, parcel, parcel2, i2);
            case 18:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(ek1.f4452g);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ek1)) {
                        dk1 dk1Var = new dk1();
                        dk1Var.f3753a = strongBinder;
                        ek1Var = dk1Var;
                    } else {
                        ek1Var = (ek1) iInterfaceQueryLocalInterface;
                    }
                }
                boolean zM491c = ((BinderC0074a) this).m491c(ek1Var, (Bundle) u30.m10278g(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(zM491c ? 1 : 0);
                return true;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
