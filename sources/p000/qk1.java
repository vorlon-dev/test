package p000;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qk1 implements sk1 {

    /* JADX INFO: renamed from: a */
    public IBinder f14223a;

    @Override // p000.sk1
    /* JADX INFO: renamed from: F */
    public final boolean mo486F(pk1 pk1Var, IBinder iBinder, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(sk1.f15500i);
            parcelObtain.writeStrongInterface(pk1Var);
            parcelObtain.writeStrongBinder(iBinder);
            u30.m10285j0(parcelObtain, bundle, 0);
            this.f14223a.transact(14, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // p000.sk1
    /* JADX INFO: renamed from: H */
    public final boolean mo487H(pk1 pk1Var, Uri uri) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(sk1.f15500i);
            parcelObtain.writeStrongInterface(pk1Var);
            u30.m10285j0(parcelObtain, uri, 0);
            this.f14223a.transact(7, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // p000.sk1
    /* JADX INFO: renamed from: I */
    public final boolean mo488I(pk1 pk1Var, Uri uri, Bundle bundle, List list) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(sk1.f15500i);
            parcelObtain.writeStrongInterface(pk1Var);
            u30.m10285j0(parcelObtain, uri, 0);
            u30.m10285j0(parcelObtain, bundle, 0);
            if (list == null) {
                parcelObtain.writeInt(-1);
            } else {
                int size = list.size();
                parcelObtain.writeInt(size);
                for (int i = 0; i < size; i++) {
                    u30.m10285j0(parcelObtain, (Parcelable) list.get(i), 0);
                }
            }
            this.f14223a.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // p000.sk1
    /* JADX INFO: renamed from: L */
    public final boolean mo489L(pk1 pk1Var, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(sk1.f15500i);
            parcelObtain.writeStrongInterface(pk1Var);
            u30.m10285j0(parcelObtain, bundle, 0);
            this.f14223a.transact(13, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // p000.sk1
    /* JADX INFO: renamed from: P */
    public final boolean mo490P() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(sk1.f15500i);
            parcelObtain.writeLong(0L);
            this.f14223a.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f14223a;
    }

    @Override // p000.sk1
    /* JADX INFO: renamed from: n */
    public final boolean mo492n(ke0 ke0Var) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(sk1.f15500i);
            parcelObtain.writeStrongInterface(ke0Var);
            this.f14223a.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // p000.sk1
    /* JADX INFO: renamed from: q */
    public final boolean mo493q(pk1 pk1Var, int i, Uri uri, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(sk1.f15500i);
            parcelObtain.writeStrongInterface(pk1Var);
            parcelObtain.writeInt(i);
            u30.m10285j0(parcelObtain, uri, 0);
            u30.m10285j0(parcelObtain, bundle, 0);
            this.f14223a.transact(9, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // p000.sk1
    /* JADX INFO: renamed from: t */
    public final boolean mo494t(pk1 pk1Var, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(sk1.f15500i);
            parcelObtain.writeStrongInterface(pk1Var);
            u30.m10285j0(parcelObtain, bundle, 0);
            this.f14223a.transact(6, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // p000.sk1
    /* JADX INFO: renamed from: w */
    public final boolean mo496w(pk1 pk1Var, Uri uri, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(sk1.f15500i);
            parcelObtain.writeStrongInterface(pk1Var);
            u30.m10285j0(parcelObtain, uri, 0);
            u30.m10285j0(parcelObtain, bundle, 0);
            this.f14223a.transact(11, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // p000.sk1
    /* JADX INFO: renamed from: y */
    public final int mo497y(pk1 pk1Var, String str, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(sk1.f15500i);
            parcelObtain.writeStrongInterface(pk1Var);
            parcelObtain.writeString(str);
            u30.m10285j0(parcelObtain, bundle, 0);
            this.f14223a.transact(8, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
