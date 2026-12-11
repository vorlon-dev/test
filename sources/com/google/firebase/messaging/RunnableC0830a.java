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
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p000.by3;
import p000.pr2;

/* JADX INFO: renamed from: com.google.firebase.messaging.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0830a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final long f2902a;

    /* JADX INFO: renamed from: b */
    public final PowerManager.WakeLock f2903b;

    /* JADX INFO: renamed from: c */
    public final FirebaseMessaging f2904c;

    /* JADX INFO: renamed from: d */
    public final ThreadPoolExecutor f2905d = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new pr2("firebase-iid-executor"));

    public RunnableC0830a(FirebaseMessaging firebaseMessaging, long j) {
        this.f2904c = firebaseMessaging;
        this.f2902a = j;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) firebaseMessaging.f2892b.getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f2903b = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2572a() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f2904c.f2892b.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m2573b() throws IOException {
        try {
            if (this.f2904c.m2563a(false) == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            if (!Log.isLoggable("FirebaseMessaging", 3)) {
                return true;
            }
            Log.d("FirebaseMessaging", "Token successfully retrieved");
            return true;
        } catch (IOException e) {
            String message = e.getMessage();
            if (!"SERVICE_NOT_AVAILABLE".equals(message) && !"INTERNAL_SERVER_ERROR".equals(message) && !"InternalServerError".equals(message)) {
                if (e.getMessage() != null) {
                    throw e;
                }
                Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            }
            Log.w("FirebaseMessaging", "Token retrieval failed: " + e.getMessage() + ". Will retry token retrieval");
            return false;
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r4v10, types: [com.google.firebase.messaging.SyncTask$ConnectivityChangeReceiver] */
    @Override // java.lang.Runnable
    public final void run() {
        PowerManager.WakeLock wakeLock = this.f2903b;
        by3 by3VarM1681k = by3.m1681k();
        FirebaseMessaging firebaseMessaging = this.f2904c;
        if (by3VarM1681k.m1697n(firebaseMessaging.f2892b)) {
            wakeLock.acquire();
        }
        try {
            try {
                synchronized (firebaseMessaging) {
                    firebaseMessaging.f2901k = true;
                }
                if (!firebaseMessaging.f2899i.m11182h()) {
                    synchronized (firebaseMessaging) {
                        firebaseMessaging.f2901k = false;
                    }
                    if (by3.m1681k().m1697n(firebaseMessaging.f2892b)) {
                        wakeLock.release();
                        return;
                    }
                    return;
                }
                if (by3.m1681k().m1696l(firebaseMessaging.f2892b) && !m2572a()) {
                    new BroadcastReceiver(this) { // from class: com.google.firebase.messaging.SyncTask$ConnectivityChangeReceiver
                        private Context receiverContext;
                        private RunnableC0830a task;

                        {
                            this.task = this;
                        }

                        @Override // android.content.BroadcastReceiver
                        public void onReceive(Context context, Intent intent) {
                            RunnableC0830a runnableC0830a = this.task;
                            if (runnableC0830a != null && runnableC0830a.m2572a()) {
                                if (Log.isLoggable("FirebaseMessaging", 3)) {
                                    Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                                }
                                RunnableC0830a runnableC0830a2 = this.task;
                                runnableC0830a2.f2904c.getClass();
                                FirebaseMessaging.m2561b(runnableC0830a2, 0L);
                                Context context2 = this.receiverContext;
                                if (context2 != null) {
                                    context2.unregisterReceiver(this);
                                }
                                this.task = null;
                            }
                        }

                        public void registerReceiver() {
                            if (Log.isLoggable("FirebaseMessaging", 3)) {
                                Log.d("FirebaseMessaging", "Connectivity change received registered");
                            }
                            IntentFilter intentFilter = new IntentFilter(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION);
                            RunnableC0830a runnableC0830a = this.task;
                            if (runnableC0830a != null) {
                                Context context = runnableC0830a.f2904c.f2892b;
                                this.receiverContext = context;
                                context.registerReceiver(this, intentFilter);
                            }
                        }
                    }.registerReceiver();
                    if (by3.m1681k().m1697n(firebaseMessaging.f2892b)) {
                        wakeLock.release();
                        return;
                    }
                    return;
                }
                if (m2573b()) {
                    synchronized (firebaseMessaging) {
                        firebaseMessaging.f2901k = false;
                    }
                } else {
                    firebaseMessaging.m2569i(this.f2902a);
                }
                if (by3.m1681k().m1697n(firebaseMessaging.f2892b)) {
                    wakeLock.release();
                }
            } catch (IOException e) {
                Log.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + e.getMessage() + ". Won't retry the operation.");
                synchronized (firebaseMessaging) {
                    firebaseMessaging.f2901k = false;
                    if (by3.m1681k().m1697n(firebaseMessaging.f2892b)) {
                        wakeLock.release();
                    }
                }
            }
        } catch (Throwable th) {
            if (by3.m1681k().m1697n(firebaseMessaging.f2892b)) {
                wakeLock.release();
            }
            throw th;
        }
    }
}
