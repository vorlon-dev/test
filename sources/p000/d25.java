package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d25 extends v15 {
    @Override // p000.v15
    /* JADX INFO: renamed from: a */
    public final boolean mo2863a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 2) {
            Parcelable.Creator creator = Bundle.CREATOR;
            Bundle bundle = (Bundle) w15.m10816a(parcel);
            w15.m10817b(parcel);
            mo2166e(bundle);
            return true;
        }
        if (i == 3) {
            Parcelable.Creator creator2 = Bundle.CREATOR;
            Bundle bundle2 = (Bundle) w15.m10816a(parcel);
            w15.m10817b(parcel);
            mo2164c(bundle2);
            return true;
        }
        if (i == 4) {
            Parcelable.Creator creator3 = Bundle.CREATOR;
            Bundle bundle3 = (Bundle) w15.m10816a(parcel);
            w15.m10817b(parcel);
            mo2165d(bundle3);
            return true;
        }
        if (i != 5) {
            return false;
        }
        Parcelable.Creator creator4 = Bundle.CREATOR;
        Bundle bundle4 = (Bundle) w15.m10816a(parcel);
        w15.m10817b(parcel);
        mo2163b(bundle4);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo2163b(Bundle bundle);

    /* JADX INFO: renamed from: c */
    public abstract void mo2164c(Bundle bundle);

    /* JADX INFO: renamed from: d */
    public abstract void mo2165d(Bundle bundle);

    /* JADX INFO: renamed from: e */
    public abstract void mo2166e(Bundle bundle);
}
