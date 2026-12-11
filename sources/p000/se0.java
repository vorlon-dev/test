package p000;

import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class se0 extends Binder implements zk1 {

    /* JADX INFO: renamed from: a */
    public final Handler f15393a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ zr0 f15394b;

    public se0(zr0 zr0Var) {
        this.f15394b = zr0Var;
        attachInterface(this, zk1.f20595j);
        this.f15393a = new Handler(Looper.getMainLooper());
    }

    @Override // p000.zk1
    public final void onGreatestScrollPercentageIncreased(int i, Bundle bundle) {
        this.f15393a.post(new z40(this.f15394b, i, 2, bundle));
    }

    @Override // p000.zk1
    public final void onSessionEnded(boolean z, Bundle bundle) {
        this.f15393a.post(new re0(this.f15394b, z, bundle, 0));
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = zk1.f20595j;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i == 2) {
            onVerticalScrollEvent(parcel.readInt() != 0, (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null));
            return true;
        }
        if (i == 3) {
            onGreatestScrollPercentageIncreased(parcel.readInt(), (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null));
            return true;
        }
        if (i != 4) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        onSessionEnded(parcel.readInt() != 0, (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null));
        return true;
    }

    @Override // p000.zk1
    public final void onVerticalScrollEvent(boolean z, Bundle bundle) {
        this.f15393a.post(new re0(this.f15394b, z, bundle, 1));
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
