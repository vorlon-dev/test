package p000;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class q46 {

    /* JADX INFO: renamed from: g */
    public static final Object f13842g = new Object();

    /* JADX INFO: renamed from: h */
    public static q46 f13843h;

    /* JADX INFO: renamed from: i */
    public static HandlerThread f13844i;

    /* JADX INFO: renamed from: a */
    public final HashMap f13845a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final Context f13846b;

    /* JADX INFO: renamed from: c */
    public volatile pm2 f13847c;

    /* JADX INFO: renamed from: d */
    public final r60 f13848d;

    /* JADX INFO: renamed from: e */
    public final long f13849e;

    /* JADX INFO: renamed from: f */
    public final long f13850f;

    public q46(Context context, Looper looper) {
        c26 c26Var = new c26(this, 1);
        this.f13846b = context.getApplicationContext();
        pm2 pm2Var = new pm2(looper, c26Var, 4);
        Looper.getMainLooper();
        this.f13847c = pm2Var;
        this.f13848d = r60.m9466b();
        this.f13849e = 5000L;
        this.f13850f = 300000L;
    }

    /* JADX INFO: renamed from: a */
    public static q46 m9033a(Context context) {
        synchronized (f13842g) {
            try {
                if (f13843h == null) {
                    f13843h = new q46(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f13843h;
    }

    /* JADX INFO: renamed from: b */
    public final n60 m9034b(i06 i06Var, to5 to5Var, String str, Executor executor) {
        n60 n60VarM11861a;
        HashMap map = this.f13845a;
        synchronized (map) {
            try {
                z16 z16Var = (z16) map.get(i06Var);
                if (executor == null) {
                    executor = null;
                }
                if (z16Var == null) {
                    z16Var = new z16(this, i06Var);
                    z16Var.f20216a.put(to5Var, to5Var);
                    n60VarM11861a = z16Var.m11861a(str, executor);
                    map.put(i06Var, z16Var);
                } else {
                    this.f13847c.removeMessages(0, i06Var);
                    if (z16Var.f20216a.containsKey(to5Var)) {
                        String string = i06Var.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 81);
                        sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb.append(string);
                        throw new IllegalStateException(sb.toString());
                    }
                    z16Var.f20216a.put(to5Var, to5Var);
                    int i = z16Var.f20217b;
                    if (i == 1) {
                        to5Var.onServiceConnected(z16Var.f20221f, z16Var.f20219d);
                    } else if (i == 2) {
                        n60VarM11861a = z16Var.m11861a(str, executor);
                    }
                    n60VarM11861a = null;
                }
                if (z16Var.f20218c) {
                    return n60.f10986f;
                }
                if (n60VarM11861a == null) {
                    n60VarM11861a = new n60(-1, null, null);
                }
                return n60VarM11861a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m9035c(String str, ServiceConnection serviceConnection, boolean z) {
        i06 i06Var = new i06(str, z);
        lh0.m7229l(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.f13845a;
        synchronized (map) {
            try {
                z16 z16Var = (z16) map.get(i06Var);
                if (z16Var == null) {
                    String string = i06Var.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 50);
                    sb.append("Nonexistent connection status for service config: ");
                    sb.append(string);
                    throw new IllegalStateException(sb.toString());
                }
                if (!z16Var.f20216a.containsKey(serviceConnection)) {
                    String string2 = i06Var.toString();
                    StringBuilder sb2 = new StringBuilder(string2.length() + 76);
                    sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb2.append(string2);
                    throw new IllegalStateException(sb2.toString());
                }
                z16Var.f20216a.remove(serviceConnection);
                if (z16Var.f20216a.isEmpty()) {
                    this.f13847c.sendMessageDelayed(this.f13847c.obtainMessage(0, i06Var), this.f13849e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
