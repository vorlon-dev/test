package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class yw4 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final Context f20094a;

    /* JADX INFO: renamed from: b */
    public final Intent f20095b;

    /* JADX INFO: renamed from: c */
    public final ScheduledThreadPoolExecutor f20096c;

    /* JADX INFO: renamed from: d */
    public final ArrayDeque f20097d;

    /* JADX INFO: renamed from: e */
    public ww4 f20098e;

    /* JADX INFO: renamed from: f */
    public boolean f20099f;

    public yw4(Context context) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new pr2("Firebase-FirebaseInstanceIdServiceConnection"));
        scheduledThreadPoolExecutor.setKeepAliveTime(40L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f20097d = new ArrayDeque();
        this.f20099f = false;
        Context applicationContext = context.getApplicationContext();
        this.f20094a = applicationContext;
        this.f20095b = new Intent("com.google.firebase.MESSAGING_EVENT").setPackage(applicationContext.getPackageName());
        this.f20096c = scheduledThreadPoolExecutor;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m11799a() {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "flush queue called");
            }
            while (!this.f20097d.isEmpty()) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "found intent to be delivered");
                }
                ww4 ww4Var = this.f20098e;
                if (ww4Var == null || !ww4Var.isBinderAlive()) {
                    m11801c();
                    return;
                }
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "binder is alive, sending the intent.");
                }
                this.f20098e.m11104a((xw4) this.f20097d.poll());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized Task m11800b(Intent intent) {
        xw4 xw4Var;
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "new intent queued in the bind-strategy delivery");
            }
            xw4Var = new xw4(intent);
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f20096c;
            xw4Var.f19249b.getTask().addOnCompleteListener(scheduledThreadPoolExecutor, new eh1(scheduledThreadPoolExecutor.schedule(new vl2(xw4Var, 22), 20L, TimeUnit.SECONDS), 26));
            this.f20097d.add(xw4Var);
            m11799a();
        } catch (Throwable th) {
            throw th;
        }
        return xw4Var.f19249b.getTask();
    }

    /* JADX INFO: renamed from: c */
    public final void m11801c() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            StringBuilder sb = new StringBuilder("binder is dead. start connection? ");
            sb.append(!this.f20099f);
            Log.d("FirebaseMessaging", sb.toString());
        }
        if (this.f20099f) {
            return;
        }
        this.f20099f = true;
        try {
            if (r60.m9466b().m9467a(this.f20094a, this.f20095b, this, 65)) {
                return;
            } else {
                Log.e("FirebaseMessaging", "binding to the service failed");
            }
            while (true) {
                ArrayDeque arrayDeque = this.f20097d;
                if (arrayDeque.isEmpty()) {
                    return;
                } else {
                    ((xw4) arrayDeque.poll()).f19249b.trySetResult(null);
                }
            }
        } catch (SecurityException e) {
            Log.e("FirebaseMessaging", "Exception while binding the service", e);
        }
        this.f20099f = false;
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "onServiceConnected: " + componentName);
            }
            this.f20099f = false;
            if (iBinder instanceof ww4) {
                this.f20098e = (ww4) iBinder;
                m11799a();
                return;
            }
            Log.e("FirebaseMessaging", "Invalid service connection: " + iBinder);
            ArrayDeque arrayDeque = this.f20097d;
            while (!arrayDeque.isEmpty()) {
                ((xw4) arrayDeque.poll()).f19249b.trySetResult(null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "onServiceDisconnected: " + componentName);
        }
        m11799a();
    }
}
