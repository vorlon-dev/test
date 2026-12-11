package p000;

import android.content.Context;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class na2 implements cm1, fp1 {

    /* JADX INFO: renamed from: a */
    public final ck1 f11068a;

    /* JADX INFO: renamed from: b */
    public final am1 f11069b;

    /* JADX INFO: renamed from: c */
    public final bm1 f11070c;

    /* JADX INFO: renamed from: d */
    public final pa2 f11071d;

    /* JADX INFO: renamed from: e */
    public final lo1 f11072e;

    /* JADX INFO: renamed from: f */
    public boolean f11073f;

    public na2(ck1 ck1Var, am1 am1Var, bm1 bm1Var, pa2 pa2Var, lo1 lo1Var) {
        ck1Var.getClass();
        am1Var.getClass();
        bm1Var.getClass();
        pa2Var.getClass();
        lo1Var.getClass();
        this.f11068a = ck1Var;
        this.f11069b = am1Var;
        this.f11070c = bm1Var;
        this.f11071d = pa2Var;
        this.f11072e = lo1Var;
        Boolean bool = (Boolean) ((jf3) lo1Var).m6470a("OneSignal", "OS_LOCATION_SHARED", Boolean.TYPE, Boolean.FALSE);
        bool.getClass();
        this.f11073f = bool.booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: d */
    public static final Object m7708d(na2 na2Var, z80 z80Var) {
        ma2 ma2Var;
        na2Var.getClass();
        if (z80Var instanceof ma2) {
            ma2Var = (ma2) z80Var;
            int i = ma2Var.f10433c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ma2Var.f10433c = i - Integer.MIN_VALUE;
            } else {
                ma2Var = new ma2(na2Var, z80Var);
            }
        } else {
            ma2Var = new ma2(na2Var, z80Var);
        }
        Object objMo1571c = ma2Var.f10431a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = ma2Var.f10433c;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(objMo1571c);
                if (!na2Var.f11073f) {
                    return Unit.INSTANCE;
                }
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.DEBUG, "LocationManager.startGetLocation()", null);
                bm1 bm1Var = na2Var.f11070c;
                ma2Var.f10433c = 1;
                objMo1571c = bm1Var.mo1571c(ma2Var);
                if (objMo1571c == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(objMo1571c);
            }
            if (!((Boolean) objMo1571c).booleanValue()) {
                qd2.m9189d("LocationManager.startGetLocation: not possible, no location dependency found");
            }
        } catch (Throwable th) {
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.WARN, "LocationManager.startGetLocation: Location permission exists but there was an error initializing: ", th);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.cm1
    /* JADX INFO: renamed from: a */
    public final Object mo1573a(Continuation continuation) {
        ja2 ja2Var;
        yl3 yl3Var;
        if (continuation instanceof ja2) {
            ja2Var = (ja2) continuation;
            int i = ja2Var.f8300d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ja2Var.f8300d = i - Integer.MIN_VALUE;
            } else {
                ja2Var = new ja2(this, continuation);
            }
        } else {
            ja2Var = new ja2(this, continuation);
        }
        Object obj = ja2Var.f8298b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = ja2Var.f8300d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            qd2.m9187b(gc2.DEBUG, "LocationManager.requestPermission()");
            if (xd4.m11261c() == null) {
                qd2.m9188c(gc2.ERROR, "Could not prompt for location permission, the main thread is unavailable", null);
                return Boolean.FALSE;
            }
            yl3 yl3Var2 = new yl3();
            ka2 ka2Var = new ka2(this, yl3Var2, null);
            ja2Var.f8297a = yl3Var2;
            ja2Var.f8300d = 1;
            if (xd4.m11266h(ka2Var, ja2Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
            yl3Var = yl3Var2;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yl3Var = ja2Var.f8297a;
            AbstractC2425a.m6890b(obj);
        }
        return Boolean.valueOf(yl3Var.f19827a);
    }

    @Override // p000.cm1
    /* JADX INFO: renamed from: b */
    public final void mo1574b(boolean z) {
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "LocationManager.setIsShared(value: " + z + ')', null);
        ((jf3) this.f11072e).m6472c("OneSignal", "OS_LOCATION_SHARED", Boolean.valueOf(z));
        this.f11073f = z;
        if (z) {
            xd4.m11264f(true, new ia2(this, null));
        }
    }

    @Override // p000.cm1
    /* JADX INFO: renamed from: c */
    public final boolean mo1575c() {
        return this.f11073f;
    }

    @Override // p000.fp1
    public final void start() {
        this.f11071d.f13285e.mo237d(this);
        ab2 ab2Var = ab2.f188a;
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f11068a).f3046e;
        context.getClass();
        ab2Var.getClass();
        if (ym4.m11690e(context, "android.permission.ACCESS_FINE_LOCATION") == 0 || ym4.m11690e(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            xd4.m11264f(true, new la2(this, null));
        }
    }
}
