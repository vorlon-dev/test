package p000;

import android.location.Location;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.LocationServices;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qa1 implements gl1 {
    /* JADX INFO: renamed from: a */
    public final void m9176a(GoogleApiClient googleApiClient) {
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final Location m9177b(GoogleApiClient googleApiClient) {
        try {
            if (googleApiClient.mo1816b()) {
                return LocationServices.FusedLocationApi.getLastLocation(googleApiClient);
            }
            return null;
        } catch (Throwable th) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.WARN, "FusedLocationApi.getLastLocation failed!", th);
            return null;
        }
    }
}
