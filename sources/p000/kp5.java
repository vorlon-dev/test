package p000;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kp5 extends wk5 implements an5 {

    /* JADX INFO: renamed from: a */
    public final fn5 f9397a;

    public kp5(fn5 fn5Var) {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
        this.f9397a = fn5Var;
    }

    @Override // p000.wk5
    /* JADX INFO: renamed from: b */
    public final boolean mo3494b(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            int iIdentityHashCode = System.identityHashCode(this.f9397a);
            parcel2.writeNoException();
            parcel2.writeInt(iIdentityHashCode);
            return true;
        }
        String string = parcel.readString();
        String string2 = parcel.readString();
        Bundle bundle = (Bundle) zk5.m12011a(parcel, Bundle.CREATOR);
        long j = parcel.readLong();
        zk5.m12014d(parcel);
        mo427d(string, string2, bundle, j);
        parcel2.writeNoException();
        return true;
    }

    @Override // p000.an5
    /* JADX INFO: renamed from: d */
    public final void mo427d(String str, String str2, Bundle bundle, long j) {
        this.f9397a.mo3705a(str, str2, bundle, j);
    }

    @Override // p000.an5
    public final int zzf() {
        return System.identityHashCode(this.f9397a);
    }
}
