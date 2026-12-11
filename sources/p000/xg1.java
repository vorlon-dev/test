package p000;

import android.location.Location;
import android.os.Handler;
import android.os.HandlerThread;
import com.huawei.hms.location.FusedLocationProviderClient;
import com.huawei.hms.location.LocationCallback;
import com.huawei.hms.location.LocationRequest;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.io.Closeable;
import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xg1 implements bm1 {

    /* JADX INFO: renamed from: a */
    public final ck1 f18949a;

    /* JADX INFO: renamed from: b */
    public final HandlerThreadC3000a f18950b;

    /* JADX INFO: renamed from: c */
    public final fr2 f18951c;

    /* JADX INFO: renamed from: d */
    public final qt0 f18952d;

    /* JADX INFO: renamed from: e */
    public FusedLocationProviderClient f18953e;

    /* JADX INFO: renamed from: xg1$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class HandlerThreadC3000a extends HandlerThread {
        public HandlerThreadC3000a() {
            super("OSH_LocationHandlerThread");
            start();
            new Handler(getLooper());
        }
    }

    /* JADX INFO: renamed from: xg1$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3001b extends LocationCallback implements bk1, Closeable {

        /* JADX INFO: renamed from: a */
        public final xg1 f18954a;

        /* JADX INFO: renamed from: b */
        public final ck1 f18955b;

        /* JADX INFO: renamed from: c */
        public final FusedLocationProviderClient f18956c;

        /* JADX INFO: renamed from: d */
        public boolean f18957d;

        public C3001b(xg1 xg1Var, ck1 ck1Var, FusedLocationProviderClient fusedLocationProviderClient) {
            xg1Var.getClass();
            ck1Var.getClass();
            fusedLocationProviderClient.getClass();
            this.f18954a = xg1Var;
            this.f18955b = ck1Var;
            this.f18956c = fusedLocationProviderClient;
            ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var).m2605b(this);
            m11291b();
        }

        /* JADX INFO: renamed from: b */
        public final void m11291b() {
            if (this.f18957d) {
                this.f18956c.removeLocationUpdates(this);
            }
            long j = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f18955b).m2608e() ? 270000L : 570000L;
            LocationRequest priority = LocationRequest.create().setFastestInterval(j).setInterval(j).setMaxWaitTime((long) (j * 1.5d)).setPriority(102);
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, "HMSLocationController Huawei LocationServices requestLocationUpdates!", null);
            this.f18956c.requestLocationUpdates(priority, this, this.f18954a.f18950b.getLooper());
            this.f18957d = true;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            ViewTreeObserverOnGlobalLayoutListenerC1093a viewTreeObserverOnGlobalLayoutListenerC1093a = (ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f18955b;
            viewTreeObserverOnGlobalLayoutListenerC1093a.getClass();
            viewTreeObserverOnGlobalLayoutListenerC1093a.f3043b.m9400e(this);
            if (this.f18957d) {
                this.f18956c.removeLocationUpdates(this);
            }
        }

        @Override // p000.bk1
        /* JADX INFO: renamed from: o */
        public final void mo324o() {
            qd2.m9187b(gc2.DEBUG, "LocationUpdateListener.onUnfocused()");
            m11291b();
        }

        @Override // p000.bk1
        /* JADX INFO: renamed from: z */
        public final void mo325z(boolean z) {
            qd2.m9187b(gc2.DEBUG, "LocationUpdateListener.onFocus()");
            m11291b();
        }
    }

    public xg1(ck1 ck1Var) {
        ck1Var.getClass();
        this.f18949a = ck1Var;
        this.f18950b = new HandlerThreadC3000a();
        this.f18951c = new fr2();
        this.f18952d = new qt0();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.bm1
    /* JADX INFO: renamed from: c */
    public final Object mo1571c(Continuation continuation) {
        bh1 bh1Var;
        yl3 yl3Var;
        if (continuation instanceof bh1) {
            bh1Var = (bh1) continuation;
            int i = bh1Var.f1541d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bh1Var.f1541d = i - Integer.MIN_VALUE;
            } else {
                bh1Var = new bh1(this, continuation);
            }
        } else {
            bh1Var = new bh1(this, continuation);
        }
        Object obj = bh1Var.f1539b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = bh1Var.f1541d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            bm3 bm3Var = new bm3();
            bm3Var.f1638a = this;
            yl3 yl3Var2 = new yl3();
            kj0 kj0Var = in0.f7320a;
            cj0 cj0Var = cj0.f2297b;
            dh1 dh1Var = new dh1(this, yl3Var2, bm3Var, null);
            bh1Var.f1538a = yl3Var2;
            bh1Var.f1541d = 1;
            if (ym4.m11678K(cj0Var, dh1Var, bh1Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
            yl3Var = yl3Var2;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yl3Var = bh1Var.f1538a;
            AbstractC2425a.m6890b(obj);
        }
        return Boolean.valueOf(yl3Var.f19827a);
    }

    @Override // p000.al1
    /* JADX INFO: renamed from: d */
    public final void mo237d(Object obj) {
        this.f18952d.mo237d((ha2) obj);
    }

    @Override // p000.bm1
    /* JADX INFO: renamed from: h */
    public final Location mo1572h() {
        FusedLocationProviderClient fusedLocationProviderClient = this.f18953e;
        if (fusedLocationProviderClient == null) {
            return null;
        }
        bm3 bm3Var = new bm3();
        xd4.m11264f(true, new ah1(fusedLocationProviderClient, bm3Var, null));
        return (Location) bm3Var.f1638a;
    }
}
