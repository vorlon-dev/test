package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i25 extends v15 {
    @Override // p000.v15
    /* JADX INFO: renamed from: a */
    public final boolean mo2863a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 2) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) w15.m10816a(parcel);
        w15.m10817b(parcel);
        mo2152b(bundle);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo2152b(Bundle bundle);
}
