package p000;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class r63 implements fp1, bk1 {

    /* JADX INFO: renamed from: a */
    public final ck1 f14612a;

    /* JADX INFO: renamed from: b */
    public final kk1 f14613b;

    /* JADX INFO: renamed from: c */
    public final co1 f14614c;

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f14615d;

    public r63(ck1 ck1Var, kk1 kk1Var, co1 co1Var) {
        ck1Var.getClass();
        kk1Var.getClass();
        co1Var.getClass();
        this.f14612a = ck1Var;
        this.f14613b = kk1Var;
        this.f14614c = co1Var;
        this.f14615d = new AtomicBoolean(false);
    }

    @Override // p000.fp1
    public final void start() {
        ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f14612a).m2605b(this);
    }

    @Override // p000.bk1
    /* JADX INFO: renamed from: z */
    public final void mo325z(boolean z) throws Exception {
        boolean z2 = false;
        if (this.f14615d.compareAndSet(false, true)) {
            q63 q63Var = new q63(this);
            try {
                Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ((v60) this.f14613b).f17483a).f3046e;
                context.getClass();
                Object systemService = context.getSystemService("connectivity");
                ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                if (connectivityManager != null) {
                    NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).build();
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                        z2 = true;
                    }
                    connectivityManager.registerNetworkCallback(networkRequestBuild, new v60.C2907a(z2, q63Var));
                }
            } catch (Throwable th) {
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.WARN, "ConnectivityMonitor: unable to register network callback", th);
            }
        }
        if (z) {
            return;
        }
        ((z53) this.f14614c).m11889g();
    }

    @Override // p000.bk1
    /* JADX INFO: renamed from: o */
    public final void mo324o() {
    }
}
