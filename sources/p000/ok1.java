package p000;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ok1 implements pk1 {

    /* JADX INFO: renamed from: a */
    public IBinder f11887a;

    @Override // p000.pk1
    /* JADX INFO: renamed from: N */
    public final void mo6748N(String str, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(pk1.f13511h);
            parcelObtain.writeString(str);
            pd6.m8860d(parcelObtain, bundle, 0);
            this.f11887a.transact(5, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // p000.pk1
    /* JADX INFO: renamed from: O */
    public final void mo6749O(Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(pk1.f13511h);
            pd6.m8860d(parcelObtain, bundle, 0);
            this.f11887a.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f11887a;
    }
}
