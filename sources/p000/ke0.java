package p000;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ke0 extends Binder implements pk1 {

    /* JADX INFO: renamed from: a */
    public final Handler f9134a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ee0 f9135b;

    public ke0(ee0 ee0Var) {
        this.f9135b = ee0Var;
        attachInterface(this, pk1.f13511h);
        this.f9134a = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: b */
    public static pk1 m6747b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(pk1.f13511h);
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof pk1)) {
            return (pk1) iInterfaceQueryLocalInterface;
        }
        ok1 ok1Var = new ok1();
        ok1Var.f11887a = iBinder;
        return ok1Var;
    }

    @Override // p000.pk1
    /* JADX INFO: renamed from: N */
    public final void mo6748N(String str, Bundle bundle) {
        if (this.f9135b == null) {
            return;
        }
        this.f9134a.post(new ge0(this, str, bundle, 1));
    }

    @Override // p000.pk1
    /* JADX INFO: renamed from: O */
    public final void mo6749O(Bundle bundle) {
        if (this.f9135b == null) {
            return;
        }
        this.f9134a.post(new fe0(this, bundle, 1));
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = pk1.f13511h;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        Handler handler = this.f9134a;
        ee0 ee0Var = this.f9135b;
        switch (i) {
            case 2:
                int i3 = parcel.readInt();
                Bundle bundle = (Bundle) pd6.m8858c(parcel, Bundle.CREATOR);
                if (ee0Var != null) {
                    handler.post(new RunnableC0517cc(i3, this, 1, bundle));
                    return true;
                }
                return true;
            case 3:
                String string = parcel.readString();
                Bundle bundle2 = (Bundle) pd6.m8858c(parcel, Bundle.CREATOR);
                if (ee0Var != null) {
                    handler.post(new ge0(this, string, bundle2, 0));
                    return true;
                }
                return true;
            case 4:
                mo6749O((Bundle) pd6.m8858c(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 5:
                mo6748N(parcel.readString(), (Bundle) pd6.m8858c(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 6:
                int i4 = parcel.readInt();
                Uri uri = (Uri) pd6.m8858c(parcel, Uri.CREATOR);
                boolean z = parcel.readInt() != 0;
                Bundle bundle3 = (Bundle) pd6.m8858c(parcel, Bundle.CREATOR);
                if (ee0Var != null) {
                    handler.post(new he0(this, i4, uri, z, bundle3));
                    return true;
                }
                return true;
            case 7:
                Bundle bundleExtraCallbackWithResult = ee0Var == null ? null : ee0Var.extraCallbackWithResult(parcel.readString(), (Bundle) pd6.m8858c(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                pd6.m8860d(parcel2, bundleExtraCallbackWithResult, 1);
                return true;
            case 8:
                int i5 = parcel.readInt();
                int i6 = parcel.readInt();
                Bundle bundle4 = (Bundle) pd6.m8858c(parcel, Bundle.CREATOR);
                if (ee0Var != null) {
                    handler.post(new ie0(this, i5, i6, bundle4));
                    return true;
                }
                return true;
            case 9:
                Bundle bundle5 = (Bundle) pd6.m8858c(parcel, Bundle.CREATOR);
                if (ee0Var != null) {
                    handler.post(new fe0(this, bundle5, 2));
                    return true;
                }
                return true;
            case 10:
                int i7 = parcel.readInt();
                int i8 = parcel.readInt();
                int i9 = parcel.readInt();
                int i10 = parcel.readInt();
                int i11 = parcel.readInt();
                Bundle bundle6 = (Bundle) pd6.m8858c(parcel, Bundle.CREATOR);
                if (ee0Var != null) {
                    handler.post(new je0(this, i7, i8, i9, i10, i11, bundle6));
                    return true;
                }
                return true;
            case 11:
                Bundle bundle7 = (Bundle) pd6.m8858c(parcel, Bundle.CREATOR);
                if (ee0Var != null) {
                    handler.post(new fe0(this, bundle7, 3));
                    return true;
                }
                return true;
            case 12:
                Bundle bundle8 = (Bundle) pd6.m8858c(parcel, Bundle.CREATOR);
                if (ee0Var != null) {
                    handler.post(new fe0(this, bundle8, 0));
                    return true;
                }
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
