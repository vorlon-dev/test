package p000;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ym5 extends l15 implements an5 {
    public ym5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy", 4);
    }

    @Override // p000.an5
    /* JADX INFO: renamed from: d */
    public final void mo427d(String str, String str2, Bundle bundle, long j) {
        Parcel parcelM7045S = m7045S();
        parcelM7045S.writeString(str);
        parcelM7045S.writeString(str2);
        zk5.m12012b(parcelM7045S, bundle);
        parcelM7045S.writeLong(j);
        m7046T(parcelM7045S, 1);
    }

    @Override // p000.an5
    public final int zzf() {
        Parcel parcelM7044R = m7044R(m7045S(), 2);
        int i = parcelM7044R.readInt();
        parcelM7044R.recycle();
        return i;
    }
}
