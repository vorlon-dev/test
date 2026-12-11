package io.grpc.android;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.util.Log;
import dev.fluttercommunity.plus.connectivity.ConnectivityBroadcastReceiver;
import p000.AbstractC2634oz;
import p000.C0447av;
import p000.C2595o8;
import p000.gf1;
import p000.of2;
import p000.sl2;
import p000.t45;
import p000.x60;

/* JADX INFO: renamed from: io.grpc.android.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1803b extends of2 {

    /* JADX INFO: renamed from: a */
    public final of2 f7391a;

    /* JADX INFO: renamed from: b */
    public final Context f7392b;

    /* JADX INFO: renamed from: c */
    public final ConnectivityManager f7393c;

    /* JADX INFO: renamed from: d */
    public final Object f7394d = new Object();

    /* JADX INFO: renamed from: e */
    public Runnable f7395e;

    public C1803b(of2 of2Var, Context context) {
        this.f7391a = of2Var;
        this.f7392b = context;
        if (context == null) {
            this.f7393c = null;
            return;
        }
        this.f7393c = (ConnectivityManager) context.getSystemService("connectivity");
        try {
            m5424n();
        } catch (SecurityException e) {
            Log.w("AndroidChannelBuilder", "Failed to configure network monitoring. Does app have ACCESS_NETWORK_STATE permission?", e);
        }
    }

    @Override // p000.AbstractC2489lw
    /* JADX INFO: renamed from: f */
    public final String mo1453f() {
        return this.f7391a.mo1453f();
    }

    @Override // p000.AbstractC2489lw
    /* JADX INFO: renamed from: g */
    public final AbstractC2634oz mo1454g(sl2 sl2Var, C0447av c0447av) {
        return this.f7391a.mo1454g(sl2Var, c0447av);
    }

    @Override // p000.of2
    /* JADX INFO: renamed from: h */
    public final boolean mo3387h(long j) {
        return this.f7391a.mo3387h(j);
    }

    @Override // p000.of2
    /* JADX INFO: renamed from: i */
    public final void mo3388i() {
        this.f7391a.mo3388i();
    }

    @Override // p000.of2
    /* JADX INFO: renamed from: j */
    public final x60 mo3389j() {
        return this.f7391a.mo3389j();
    }

    @Override // p000.of2
    /* JADX INFO: renamed from: k */
    public final void mo3390k(x60 x60Var, gf1 gf1Var) {
        this.f7391a.mo3390k(x60Var, gf1Var);
    }

    @Override // p000.of2
    /* JADX INFO: renamed from: l */
    public final of2 mo3391l() {
        synchronized (this.f7394d) {
            try {
                Runnable runnable = this.f7395e;
                if (runnable != null) {
                    runnable.run();
                    this.f7395e = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f7391a.mo3391l();
    }

    @Override // p000.of2
    /* JADX INFO: renamed from: m */
    public final of2 mo3392m() {
        synchronized (this.f7394d) {
            try {
                Runnable runnable = this.f7395e;
                if (runnable != null) {
                    runnable.run();
                    this.f7395e = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f7391a.mo3392m();
    }

    /* JADX INFO: renamed from: n */
    public final void m5424n() {
        ConnectivityManager connectivityManager = this.f7393c;
        if (connectivityManager != null) {
            C2595o8 c2595o8 = new C2595o8(this, 0);
            connectivityManager.registerDefaultNetworkCallback(c2595o8);
            this.f7395e = new t45(5, this, c2595o8);
        } else {
            AndroidChannelBuilder$AndroidChannel$NetworkReceiver androidChannelBuilder$AndroidChannel$NetworkReceiver = new AndroidChannelBuilder$AndroidChannel$NetworkReceiver(this);
            this.f7392b.registerReceiver(androidChannelBuilder$AndroidChannel$NetworkReceiver, new IntentFilter(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION));
            this.f7395e = new RunnableC1802a(this, androidChannelBuilder$AndroidChannel$NetworkReceiver);
        }
    }
}
