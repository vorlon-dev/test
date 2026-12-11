package p000;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l15 implements IInterface {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9615a;

    /* JADX INFO: renamed from: b */
    public final IBinder f9616b;

    /* JADX INFO: renamed from: c */
    public final String f9617c;

    public /* synthetic */ l15(IBinder iBinder, String str, int i) {
        this.f9615a = i;
        this.f9616b = iBinder;
        this.f9617c = str;
    }

    /* JADX INFO: renamed from: Q */
    public Parcel m7043Q(Parcel parcel, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f9616b.transact(i, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e) {
                parcelObtain.recycle();
                throw e;
            }
        } catch (Throwable th) {
            parcel.recycle();
            throw th;
        }
    }

    /* JADX INFO: renamed from: R */
    public Parcel m7044R(Parcel parcel, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f9616b.transact(i, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e) {
                parcelObtain.recycle();
                throw e;
            }
        } catch (Throwable th) {
            parcel.recycle();
            throw th;
        }
    }

    /* JADX INFO: renamed from: S */
    public Parcel m7045S() {
        int i = this.f9615a;
        String str = this.f9617c;
        switch (i) {
            case 3:
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(str);
                return parcelObtain;
            default:
                Parcel parcelObtain2 = Parcel.obtain();
                parcelObtain2.writeInterfaceToken(str);
                return parcelObtain2;
        }
    }

    /* JADX INFO: renamed from: T */
    public void m7046T(Parcel parcel, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f9616b.transact(i, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: U */
    public void m7047U(Parcel parcel) {
        try {
            this.f9616b.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        switch (this.f9615a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return this.f9616b;
    }

    /* JADX INFO: renamed from: b */
    public void m7048b(Parcel parcel, int i) {
        try {
            this.f9616b.transact(i, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m7049c(Parcel parcel, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f9616b.transact(i, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m7050u(Parcel parcel, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f9616b.transact(i, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
