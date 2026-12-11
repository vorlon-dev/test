package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class z16 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final HashMap f20216a = new HashMap();

    /* JADX INFO: renamed from: b */
    public int f20217b = 2;

    /* JADX INFO: renamed from: c */
    public boolean f20218c;

    /* JADX INFO: renamed from: d */
    public IBinder f20219d;

    /* JADX INFO: renamed from: e */
    public final i06 f20220e;

    /* JADX INFO: renamed from: f */
    public ComponentName f20221f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ q46 f20222v;

    public z16(q46 q46Var, i06 i06Var) {
        this.f20222v = q46Var;
        this.f20220e = i06Var;
    }

    /* JADX INFO: renamed from: a */
    public final n60 m11861a(String str, Executor executor) {
        try {
            Intent intentM7468a = md5.m7468a(this.f20222v.f13846b, this.f20220e);
            this.f20217b = 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(xl5.m11350a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                q46 q46Var = this.f20222v;
                r60 r60Var = q46Var.f13848d;
                Context context = q46Var.f13846b;
                i06 i06Var = this.f20220e;
                boolean zM9469d = r60Var.m9469d(context, str, intentM7468a, this, 4225, executor);
                this.f20218c = zM9469d;
                if (zM9469d) {
                    q46Var.f13847c.sendMessageDelayed(q46Var.f13847c.obtainMessage(1, i06Var), q46Var.f13850f);
                    return n60.f10986f;
                }
                this.f20217b = 2;
                try {
                    q46Var.f13848d.m9468c(q46Var.f13846b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new n60(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (db5 e) {
            return e.f3573a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        q46 q46Var = this.f20222v;
        synchronized (q46Var.f13845a) {
            try {
                q46Var.f13847c.removeMessages(1, this.f20220e);
                this.f20219d = iBinder;
                this.f20221f = componentName;
                Iterator it = this.f20216a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f20217b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        q46 q46Var = this.f20222v;
        synchronized (q46Var.f13845a) {
            try {
                q46Var.f13847c.removeMessages(1, this.f20220e);
                this.f20219d = null;
                this.f20221f = componentName;
                Iterator it = this.f20216a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f20217b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
