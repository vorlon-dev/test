package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class s36 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public int f15172a = 0;

    /* JADX INFO: renamed from: b */
    public final Messenger f15173b;

    /* JADX INFO: renamed from: c */
    public se3 f15174c;

    /* JADX INFO: renamed from: d */
    public final ArrayDeque f15175d;

    /* JADX INFO: renamed from: e */
    public final SparseArray f15176e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ u96 f15177f;

    public s36(u96 u96Var) {
        this.f15177f = u96Var;
        pm2 pm2Var = new pm2(Looper.getMainLooper(), new c26(this, 0), 5);
        Looper.getMainLooper();
        this.f15173b = new Messenger(pm2Var);
        this.f15175d = new ArrayDeque();
        this.f15176e = new SparseArray();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m9734a(v56 v56Var) {
        int i = this.f15172a;
        int i2 = 0;
        int i3 = 1;
        if (i != 0) {
            if (i == 1) {
                this.f15175d.add(v56Var);
                return true;
            }
            if (i != 2) {
                return false;
            }
            this.f15175d.add(v56Var);
            ((ScheduledExecutorService) this.f15177f.f16850d).execute(new gv5(this, i3));
            return true;
        }
        this.f15175d.add(v56Var);
        lh0.m7230m(this.f15172a == 0);
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Starting bind to GmsCore");
        }
        this.f15172a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            r60 r60VarM9466b = r60.m9466b();
            u96 u96Var = this.f15177f;
            if (r60VarM9466b.m9467a((Context) u96Var.f16849c, intent, this, 1)) {
                ((ScheduledExecutorService) u96Var.f16850d).schedule(new gv5(this, i2), 30L, TimeUnit.SECONDS);
            } else {
                m9735b("Unable to bind to service");
            }
        } catch (SecurityException e) {
            m9736c("Unable to bind to service", e);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m9735b(String str) {
        m9736c(str, null);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m9736c(String str, SecurityException securityException) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
            }
            int i = this.f15172a;
            if (i == 0) {
                throw new IllegalStateException();
            }
            if (i != 1 && i != 2) {
                if (i != 3) {
                    return;
                }
                this.f15172a = 4;
                return;
            }
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.f15172a = 4;
            r60.m9466b().m9468c((Context) this.f15177f.f16849c, this);
            ow3 ow3Var = new ow3(str, securityException);
            ArrayDeque arrayDeque = this.f15175d;
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                ((v56) it.next()).m10586c(ow3Var);
            }
            arrayDeque.clear();
            int i2 = 0;
            while (true) {
                SparseArray sparseArray = this.f15176e;
                if (i2 >= sparseArray.size()) {
                    sparseArray.clear();
                    return;
                } else {
                    ((v56) sparseArray.valueAt(i2)).m10586c(ow3Var);
                    i2++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m9737d() {
        try {
            if (this.f15172a == 2 && this.f15175d.isEmpty() && this.f15176e.size() == 0) {
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.f15172a = 3;
                r60.m9466b().m9468c((Context) this.f15177f.f16849c, this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f15177f.f16850d).execute(new eo3(25, this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f15177f.f16850d).execute(new gv5(this, 2));
    }
}
