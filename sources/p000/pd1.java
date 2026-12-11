package p000;

import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.location.LocationRequest;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.io.Closeable;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pd1 implements bm1 {
    public static final C2653a Companion = new C2653a(null);

    /* JADX INFO: renamed from: x */
    public static final int f13342x = 30000;

    /* JADX INFO: renamed from: a */
    public final ck1 f13343a;

    /* JADX INFO: renamed from: b */
    public final gl1 f13344b;

    /* JADX INFO: renamed from: c */
    public final HandlerThreadC2655c f13345c;

    /* JADX INFO: renamed from: d */
    public final fr2 f13346d;

    /* JADX INFO: renamed from: e */
    public final qt0 f13347e;

    /* JADX INFO: renamed from: f */
    public ge1 f13348f;

    /* JADX INFO: renamed from: v */
    public C2656d f13349v;

    /* JADX INFO: renamed from: w */
    public Location f13350w;

    /* JADX INFO: renamed from: pd1$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2654b implements ee1, fe1 {

        /* JADX INFO: renamed from: a */
        public final pd1 f13351a;

        public C2654b(pd1 pd1Var) {
            pd1Var.getClass();
            this.f13351a = pd1Var;
        }

        @Override // p000.fe1
        /* JADX INFO: renamed from: b */
        public final void mo3602b(n60 n60Var) {
            n60Var.getClass();
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, "GMSLocationController GoogleApiClientListener onConnectionSuspended connectionResult: " + n60Var, null);
            xd4.m11264f(true, new qd1(this, null));
        }

        @Override // p000.ee1
        /* JADX INFO: renamed from: c */
        public final void mo3371c(int i) {
            String strM7629e = n32.m7629e(i, "GMSLocationController GoogleApiClientListener onConnectionSuspended i: ");
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, strM7629e, null);
        }

        @Override // p000.ee1
        /* JADX INFO: renamed from: u */
        public final void mo3372u(Bundle bundle) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, "GMSLocationController GoogleApiClientListener onConnected", null);
        }
    }

    /* JADX INFO: renamed from: pd1$c */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class HandlerThreadC2655c extends HandlerThread {

        /* JADX INFO: renamed from: a */
        public final Handler f13352a;

        public HandlerThreadC2655c() {
            super("OSH_LocationHandlerThread");
            start();
            this.f13352a = new Handler(getLooper());
        }
    }

    /* JADX INFO: renamed from: pd1$d */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2656d implements LocationListener, bk1, Closeable {

        /* JADX INFO: renamed from: a */
        public final ck1 f13353a;

        /* JADX INFO: renamed from: b */
        public final GoogleApiClient f13354b;

        /* JADX INFO: renamed from: c */
        public final gl1 f13355c;

        /* JADX INFO: renamed from: d */
        public final Object f13356d;

        public C2656d(ck1 ck1Var, pd1 pd1Var, GoogleApiClient googleApiClient, gl1 gl1Var) throws Exception {
            ck1Var.getClass();
            pd1Var.getClass();
            googleApiClient.getClass();
            gl1Var.getClass();
            this.f13353a = ck1Var;
            this.f13354b = googleApiClient;
            this.f13355c = gl1Var;
            this.f13356d = new Object();
            if (!googleApiClient.mo1816b()) {
                throw new Exception("googleApiClient not connected, cannot listen!");
            }
            ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var).m2605b(this);
            m8832b(false);
        }

        /* JADX INFO: renamed from: b */
        public final void m8832b(boolean z) {
            if (!this.f13354b.mo1816b()) {
                qd2.m9189d("Attempt to refresh location request but not currently connected!");
                return;
            }
            long j = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f13353a).m2608e() ? 270000L : 570000L;
            LocationRequest priority = LocationRequest.create().setFastestInterval(j).setInterval(j).setMaxWaitTime((long) (j * 1.5d)).setPriority(102);
            synchronized (this.f13356d) {
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.DEBUG, "GMSLocationController GoogleApiClient requestLocationUpdates!", null);
                priority.getClass();
                C2656d c2656d = this;
                throw null;
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f13353a).f3043b.m9400e(this);
            synchronized (this.f13356d) {
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // p000.bk1
        /* JADX INFO: renamed from: o */
        public final void mo324o() {
            qd2.m9187b(gc2.DEBUG, "LocationUpdateListener.onUnfocused()");
            m8832b(false);
        }

        @Override // p000.bk1
        /* JADX INFO: renamed from: z */
        public final void mo325z(boolean z) {
            qd2.m9187b(gc2.DEBUG, "LocationUpdateListener.onFocus()");
            m8832b(false);
        }
    }

    public pd1(ck1 ck1Var, gl1 gl1Var) {
        ck1Var.getClass();
        gl1Var.getClass();
        this.f13343a = ck1Var;
        this.f13344b = gl1Var;
        this.f13345c = new HandlerThreadC2655c();
        this.f13346d = new fr2();
        this.f13347e = new qt0();
    }

    /* JADX INFO: renamed from: a */
    public static final void m8830a(pd1 pd1Var, Location location) {
        String str = "GMSLocationController lastLocation: " + pd1Var.f13350w;
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, str, null);
        pd1Var.f13350w = location;
        pd1Var.f13347e.m9398a(new rd1(location));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m8831b(z80 z80Var) {
        wd1 wd1Var;
        fr2 fr2Var;
        if (z80Var instanceof wd1) {
            wd1Var = (wd1) z80Var;
            int i = wd1Var.f18241e;
            if ((i & Integer.MIN_VALUE) != 0) {
                wd1Var.f18241e = i - Integer.MIN_VALUE;
            } else {
                wd1Var = new wd1(this, z80Var);
            }
        } else {
            wd1Var = new wd1(this, z80Var);
        }
        Object obj = wd1Var.f18239c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = wd1Var.f18241e;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            wd1Var.f18237a = this;
            fr2Var = this.f13346d;
            wd1Var.f18238b = fr2Var;
            wd1Var.f18241e = 1;
            if (fr2Var.m3855d(wd1Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fr2 fr2Var2 = wd1Var.f18238b;
            pd1 pd1Var = wd1Var.f18237a;
            AbstractC2425a.m6890b(obj);
            fr2Var = fr2Var2;
            this = pd1Var;
        }
        try {
            C2656d c2656d = this.f13349v;
            if (c2656d != null) {
                c2656d.close();
                this.f13349v = null;
            }
            ge1 ge1Var = this.f13348f;
            if (ge1Var != null) {
                try {
                    ge1Var.f5821b.getMethod("disconnect", null).invoke(ge1Var.f5820a, null);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                this.f13348f = null;
            }
            this.f13350w = null;
            Unit unit = Unit.INSTANCE;
            fr2Var.m3857f(null);
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            fr2Var.m3857f(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.bm1
    /* JADX INFO: renamed from: c */
    public final Object mo1571c(Continuation continuation) {
        sd1 sd1Var;
        yl3 yl3Var;
        if (continuation instanceof sd1) {
            sd1Var = (sd1) continuation;
            int i = sd1Var.f15371d;
            if ((i & Integer.MIN_VALUE) != 0) {
                sd1Var.f15371d = i - Integer.MIN_VALUE;
            } else {
                sd1Var = new sd1(this, continuation);
            }
        } else {
            sd1Var = new sd1(this, continuation);
        }
        Object obj = sd1Var.f15369b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = sd1Var.f15371d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            bm3 bm3Var = new bm3();
            bm3Var.f1638a = this;
            yl3 yl3Var2 = new yl3();
            kj0 kj0Var = in0.f7320a;
            cj0 cj0Var = cj0.f2297b;
            vd1 vd1Var = new vd1(this, yl3Var2, bm3Var, null);
            sd1Var.f15368a = yl3Var2;
            sd1Var.f15371d = 1;
            if (ym4.m11678K(cj0Var, vd1Var, sd1Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
            yl3Var = yl3Var2;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yl3Var = sd1Var.f15368a;
            AbstractC2425a.m6890b(obj);
        }
        return Boolean.valueOf(yl3Var.f19827a);
    }

    @Override // p000.al1
    /* JADX INFO: renamed from: d */
    public final void mo237d(Object obj) {
        this.f13347e.mo237d((ha2) obj);
    }

    @Override // p000.bm1
    /* JADX INFO: renamed from: h */
    public final Location mo1572h() {
        ge1 ge1Var = this.f13348f;
        if (ge1Var == null) {
            return null;
        }
        return ((qa1) this.f13344b).m9177b(ge1Var.f5820a);
    }

    /* JADX INFO: renamed from: pd1$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2653a {
        public /* synthetic */ C2653a(si0 si0Var) {
            this();
        }

        private C2653a() {
        }
    }
}
