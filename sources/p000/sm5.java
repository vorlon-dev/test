package p000;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sm5 extends l15 implements tm5 {
    public sm5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver", 4);
    }

    @Override // p000.tm5
    /* JADX INFO: renamed from: J */
    public final void mo7538J(Bundle bundle) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, bundle);
        m7046T(parcelM7045S, 1);
    }
}
