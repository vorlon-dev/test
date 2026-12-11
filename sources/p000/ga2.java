package p000;

import android.content.Context;
import android.location.Location;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ga2 implements gk1 {

    /* JADX INFO: renamed from: a */
    public final ck1 f5717a;

    /* JADX INFO: renamed from: b */
    public final cm1 f5718b;

    /* JADX INFO: renamed from: c */
    public final dm1 f5719c;

    /* JADX INFO: renamed from: d */
    public final am1 f5720d;

    public ga2(ck1 ck1Var, cm1 cm1Var, dm1 dm1Var, am1 am1Var, mp1 mp1Var) {
        ck1Var.getClass();
        cm1Var.getClass();
        dm1Var.getClass();
        am1Var.getClass();
        mp1Var.getClass();
        this.f5717a = ck1Var;
        this.f5718b = cm1Var;
        this.f5719c = dm1Var;
        this.f5720d = am1Var;
    }

    @Override // p000.gk1
    /* JADX INFO: renamed from: a */
    public final Long mo4084a() {
        if (!this.f5718b.mo1575c()) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, "LocationController scheduleUpdate not possible, location shared not enabled", null);
            return null;
        }
        ab2 ab2Var = ab2.f188a;
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f5717a).f3046e;
        context.getClass();
        ab2Var.getClass();
        if (ym4.m11690e(context, "android.permission.ACCESS_FINE_LOCATION") != 0 && ym4.m11690e(context, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, "LocationController scheduleUpdate not possible, location permission not enabled", null);
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = (Long) ((jf3) ((za2) this.f5719c).f20400a).m6470a("OneSignal", "OS_LAST_LOCATION_TIME", Long.TYPE, -600000L);
        l.getClass();
        return Long.valueOf(600000 - (jCurrentTimeMillis - l.longValue()));
    }

    @Override // p000.gk1
    /* JADX INFO: renamed from: b */
    public final Unit mo4085b() {
        ha2 ha2Var = (ha2) this.f5720d;
        Location locationMo1572h = ha2Var.f6470d.mo1572h();
        if (locationMo1572h != null) {
            ha2Var.m4457a(locationMo1572h);
        } else {
            dm1 dm1Var = ha2Var.f6468b;
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((jf3) ((za2) dm1Var).f20400a).m6472c("OneSignal", "OS_LAST_LOCATION_TIME", Long.valueOf(jCurrentTimeMillis));
        }
        return Unit.INSTANCE;
    }
}
