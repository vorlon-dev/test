package p000;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import androidx.appcompat.app.AbstractC0073a;
import java.util.Calendar;

/* JADX INFO: renamed from: va */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2911va extends AbstractC0073a {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f17555c = 0;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ LayoutInflaterFactory2C3039ya f17556d;

    /* JADX INFO: renamed from: e */
    public final Object f17557e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2911va(LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya, Context context) {
        super(layoutInflaterFactory2C3039ya);
        this.f17556d = layoutInflaterFactory2C3039ya;
        this.f17557e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // androidx.appcompat.app.AbstractC0073a
    /* JADX INFO: renamed from: b */
    public final IntentFilter mo429b() {
        switch (this.f17555c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override // androidx.appcompat.app.AbstractC0073a
    /* JADX INFO: renamed from: c */
    public final int mo430c() {
        Location location;
        boolean z;
        long j;
        Location lastKnownLocation;
        int i = this.f17555c;
        Object obj = this.f17557e;
        switch (i) {
            case 0:
                return AbstractC2695qa.m9175a((PowerManager) obj) ? 2 : 1;
            default:
                jf4 jf4Var = (jf4) obj;
                eq3 eq3Var = (eq3) jf4Var.f8405d;
                LocationManager locationManager = (LocationManager) jf4Var.f8404c;
                if (eq3Var.f4535b <= System.currentTimeMillis()) {
                    Context context = (Context) jf4Var.f8403b;
                    Location lastKnownLocation2 = null;
                    if (rl5.m9586a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                            lastKnownLocation = locationManager.isProviderEnabled("network") ? locationManager.getLastKnownLocation("network") : null;
                        } catch (Exception e) {
                            Log.d("TwilightManager", "Failed to get last known location", e);
                        }
                        location = lastKnownLocation;
                    } else {
                        location = null;
                    }
                    if (rl5.m9586a(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e2) {
                            Log.d("TwilightManager", "Failed to get last known location", e2);
                        }
                    }
                    if (lastKnownLocation2 == null || location == null ? lastKnownLocation2 != null : lastKnownLocation2.getTime() > location.getTime()) {
                        location = lastKnownLocation2;
                    }
                    z = false;
                    if (location != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (yl4.f19828d == null) {
                            yl4.f19828d = new yl4();
                        }
                        yl4 yl4Var = yl4.f19828d;
                        yl4Var.m11664a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
                        yl4Var.m11664a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
                        z = yl4Var.f19831c == 1;
                        long j2 = yl4Var.f19830b;
                        long j3 = yl4Var.f19829a;
                        yl4Var.m11664a(86400000 + jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
                        long j4 = yl4Var.f19830b;
                        if (j2 == -1 || j3 == -1) {
                            j = jCurrentTimeMillis + 43200000;
                        } else {
                            if (jCurrentTimeMillis > j3) {
                                j2 = j4;
                            } else if (jCurrentTimeMillis > j2) {
                                j2 = j3;
                            }
                            j = j2 + 60000;
                        }
                        eq3Var.f4534a = z;
                        eq3Var.f4535b = j;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i2 = Calendar.getInstance().get(11);
                        if (i2 < 6 || i2 >= 22) {
                            z = true;
                        }
                    }
                    break;
                } else {
                    z = eq3Var.f4534a;
                }
                return z ? 2 : 1;
        }
    }

    @Override // androidx.appcompat.app.AbstractC0073a
    /* JADX INFO: renamed from: d */
    public final void mo431d() throws IllegalAccessException {
        int i = this.f17555c;
        LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = this.f17556d;
        switch (i) {
            case 0:
                layoutInflaterFactory2C3039ya.m11559o(true, true);
                break;
            default:
                layoutInflaterFactory2C3039ya.m11559o(true, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2911va(LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya, jf4 jf4Var) {
        super(layoutInflaterFactory2C3039ya);
        this.f17556d = layoutInflaterFactory2C3039ya;
        this.f17557e = jf4Var;
    }
}
