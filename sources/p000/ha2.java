package p000;

import android.location.Location;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.math.BigDecimal;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ha2 implements am1 {

    /* JADX INFO: renamed from: a */
    public final ck1 f6467a;

    /* JADX INFO: renamed from: b */
    public final dm1 f6468b;

    /* JADX INFO: renamed from: c */
    public final xg3 f6469c;

    /* JADX INFO: renamed from: d */
    public final bm1 f6470d;

    /* JADX INFO: renamed from: e */
    public boolean f6471e;

    public ha2(ck1 ck1Var, mp1 mp1Var, dm1 dm1Var, xg3 xg3Var, bm1 bm1Var) {
        ck1Var.getClass();
        mp1Var.getClass();
        dm1Var.getClass();
        xg3Var.getClass();
        bm1Var.getClass();
        this.f6467a = ck1Var;
        this.f6468b = dm1Var;
        this.f6469c = xg3Var;
        this.f6470d = bm1Var;
        bm1Var.mo237d(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m4457a(Location location) {
        ya2 ya2Var = new ya2();
        ya2Var.f19553c = Float.valueOf(location.getAccuracy());
        ya2Var.f19555e = Boolean.valueOf(!((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f6467a).m2608e());
        ya2Var.f19554d = this.f6471e ? 0 : 1;
        ya2Var.f19556f = Long.valueOf(location.getTime());
        if (this.f6471e) {
            BigDecimal bigDecimal = new BigDecimal(location.getLatitude());
            RoundingMode roundingMode = RoundingMode.HALF_UP;
            ya2Var.f19551a = Double.valueOf(bigDecimal.setScale(7, roundingMode).doubleValue());
            ya2Var.f19552b = Double.valueOf(new BigDecimal(location.getLongitude()).setScale(7, roundingMode).doubleValue());
        } else {
            ya2Var.f19551a = Double.valueOf(location.getLatitude());
            ya2Var.f19552b = Double.valueOf(location.getLongitude());
        }
        wg3 wg3Var = (wg3) this.f6469c.m10556a();
        fm2.m3677C(wg3Var, "locationLongitude", ya2Var.f19552b);
        fm2.m3677C(wg3Var, "locationLatitude", ya2Var.f19551a);
        wg3Var.m3700z("locationAccuracy", ya2Var.f19553c, "NORMAL", false);
        fm2.m3676B(wg3Var, "locationBackground", ya2Var.f19555e);
        wg3Var.m3700z("locationType", ya2Var.f19554d, "NORMAL", false);
        wg3Var.m3700z("locationTimestamp", ya2Var.f19556f, "NORMAL", false);
        ((jf3) ((za2) this.f6468b).f20400a).m6472c("OneSignal", "OS_LAST_LOCATION_TIME", Long.valueOf(System.currentTimeMillis()));
    }
}
