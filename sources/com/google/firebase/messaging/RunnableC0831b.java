package com.google.firebase.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import dev.fluttercommunity.plus.connectivity.ConnectivityBroadcastReceiver;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import p000.qj4;
import p000.x70;

/* JADX INFO: renamed from: com.google.firebase.messaging.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0831b implements Runnable {

    /* JADX INFO: renamed from: f */
    public static final Object f2906f = new Object();

    /* JADX INFO: renamed from: v */
    public static Boolean f2907v;

    /* JADX INFO: renamed from: w */
    public static Boolean f2908w;

    /* JADX INFO: renamed from: a */
    public final Context f2909a;

    /* JADX INFO: renamed from: b */
    public final x70 f2910b;

    /* JADX INFO: renamed from: c */
    public final PowerManager.WakeLock f2911c;

    /* JADX INFO: renamed from: d */
    public final qj4 f2912d;

    /* JADX INFO: renamed from: e */
    public final long f2913e;

    public RunnableC0831b(qj4 qj4Var, Context context, x70 x70Var, long j) {
        this.f2912d = qj4Var;
        this.f2909a = context;
        this.f2913e = j;
        this.f2910b = x70Var;
        this.f2911c = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m2574a(Context context) {
        boolean zBooleanValue;
        synchronized (f2906f) {
            try {
                Boolean bool = f2908w;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? m2575b(context, "android.permission.ACCESS_NETWORK_STATE", bool) : bool.booleanValue());
                f2908w = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m2575b(Context context, String str, Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = context.checkCallingOrSelfPermission(str) == 0;
        if (!z && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: " + str + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return z;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m2576c(Context context) {
        boolean zBooleanValue;
        synchronized (f2906f) {
            try {
                Boolean bool = f2907v;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? m2575b(context, "android.permission.WAKE_LOCK", bool) : bool.booleanValue());
                f2907v = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized boolean m2577d() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f2909a.getSystemService("connectivity");
            activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        } catch (Throwable th) {
            throw th;
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX WARN: Type inference failed for: r5v8, types: [com.google.firebase.messaging.TopicsSyncTask$ConnectivityChangeReceiver] */
    @Override // java.lang.Runnable
    public final void run() {
        qj4 qj4Var = this.f2912d;
        Context context = this.f2909a;
        boolean zM2576c = m2576c(context);
        PowerManager.WakeLock wakeLock = this.f2911c;
        if (zM2576c) {
            wakeLock.acquire(180000L);
        }
        try {
            try {
                try {
                    qj4Var.m9226a(true);
                    if (!this.f2910b.m11182h()) {
                        qj4Var.m9226a(false);
                        if (m2576c(context)) {
                            try {
                                wakeLock.release();
                                return;
                            } catch (RuntimeException unused) {
                                Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                                return;
                            }
                        }
                        return;
                    }
                    if (!m2574a(context) || m2577d()) {
                        if (qj4Var.m9227b()) {
                            qj4Var.m9226a(false);
                        } else {
                            qj4Var.m9228c(this.f2913e);
                        }
                        if (m2576c(context)) {
                            wakeLock.release();
                            return;
                        }
                        return;
                    }
                    new BroadcastReceiver(this) { // from class: com.google.firebase.messaging.TopicsSyncTask$ConnectivityChangeReceiver
                        private RunnableC0831b task;

                        {
                            this.task = this;
                        }

                        @Override // android.content.BroadcastReceiver
                        public synchronized void onReceive(Context context2, Intent intent) {
                            try {
                                RunnableC0831b runnableC0831b = this.task;
                                if (runnableC0831b == null) {
                                    return;
                                }
                                if (runnableC0831b.m2577d()) {
                                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                                        Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                                    }
                                    RunnableC0831b runnableC0831b2 = this.task;
                                    runnableC0831b2.f2912d.f14198e.schedule(runnableC0831b2, 0L, TimeUnit.SECONDS);
                                    context2.unregisterReceiver(this);
                                    this.task = null;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }

                        public void registerReceiver() {
                            if (Log.isLoggable("FirebaseMessaging", 3)) {
                                Log.d("FirebaseMessaging", "Connectivity change received registered");
                            }
                            this.this$0.f2909a.registerReceiver(this, new IntentFilter(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION));
                        }
                    }.registerReceiver();
                    if (m2576c(context)) {
                        try {
                            wakeLock.release();
                        } catch (RuntimeException unused2) {
                            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                        }
                    }
                } catch (RuntimeException unused3) {
                    Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                }
            } catch (IOException e) {
                Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e.getMessage());
                qj4Var.m9226a(false);
                if (m2576c(context)) {
                    wakeLock.release();
                }
            }
        } catch (Throwable th) {
            if (m2576c(context)) {
                try {
                    wakeLock.release();
                } catch (RuntimeException unused4) {
                    Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                }
            }
            throw th;
        }
    }
}
