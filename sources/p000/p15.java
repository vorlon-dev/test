package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p15 {

    /* JADX INFO: renamed from: o */
    public static final HashMap f13070o = new HashMap();

    /* JADX INFO: renamed from: a */
    public final Context f13071a;

    /* JADX INFO: renamed from: b */
    public final j25 f13072b;

    /* JADX INFO: renamed from: c */
    public final String f13073c;

    /* JADX INFO: renamed from: g */
    public boolean f13077g;

    /* JADX INFO: renamed from: h */
    public final Intent f13078h;

    /* JADX INFO: renamed from: i */
    public final n25 f13079i;

    /* JADX INFO: renamed from: m */
    public o15 f13083m;

    /* JADX INFO: renamed from: n */
    public IInterface f13084n;

    /* JADX INFO: renamed from: d */
    public final ArrayList f13074d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final HashSet f13075e = new HashSet();

    /* JADX INFO: renamed from: f */
    public final Object f13076f = new Object();

    /* JADX INFO: renamed from: k */
    public final l25 f13081k = new IBinder.DeathRecipient() { // from class: l25
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            p15 p15Var = this.f9623a;
            p15Var.f13072b.m6233b("reportBinderDeath", new Object[0]);
            if (p15Var.f13080j.get() != null) {
                xh2.m11303i();
                return;
            }
            p15Var.f13072b.m6233b("%s : Binder has died.", p15Var.f13073c);
            Iterator it = p15Var.f13074d.iterator();
            while (it.hasNext()) {
                ((k25) it.next()).mo2140a(new RemoteException(String.valueOf(p15Var.f13073c).concat(" : Binder has died.")));
            }
            p15Var.f13074d.clear();
            synchronized (p15Var.f13076f) {
                p15Var.m8721e();
            }
        }
    };

    /* JADX INFO: renamed from: l */
    public final AtomicInteger f13082l = new AtomicInteger(0);

    /* JADX INFO: renamed from: j */
    public final WeakReference f13080j = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [l25] */
    public p15(Context context, j25 j25Var, String str, Intent intent, n25 n25Var) {
        this.f13071a = context;
        this.f13072b = j25Var;
        this.f13073c = str;
        this.f13078h = intent;
        this.f13079i = n25Var;
    }

    /* JADX INFO: renamed from: b */
    public static void m8717b(p15 p15Var, k25 k25Var) {
        IInterface iInterface = p15Var.f13084n;
        j25 j25Var = p15Var.f13072b;
        ArrayList arrayList = p15Var.f13074d;
        if (iInterface != null || p15Var.f13077g) {
            if (!p15Var.f13077g) {
                k25Var.run();
                return;
            } else {
                j25Var.m6233b("Waiting to bind to the service.", new Object[0]);
                arrayList.add(k25Var);
                return;
            }
        }
        j25Var.m6233b("Initiate binding to the service.", new Object[0]);
        arrayList.add(k25Var);
        o15 o15Var = new o15(p15Var);
        p15Var.f13083m = o15Var;
        p15Var.f13077g = true;
        if (p15Var.f13071a.bindService(p15Var.f13078h, o15Var, 1)) {
            return;
        }
        j25Var.m6233b("Failed to bind to the service.", new Object[0]);
        p15Var.f13077g = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((k25) it.next()).mo2140a(new q15("Failed to bind to the service."));
        }
        arrayList.clear();
    }

    /* JADX INFO: renamed from: a */
    public final Handler m8718a() {
        Handler handler;
        HashMap map = f13070o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f13073c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f13073c, 10);
                    handlerThread.start();
                    map.put(this.f13073c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f13073c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    /* JADX INFO: renamed from: c */
    public final void m8719c(k25 k25Var, TaskCompletionSource taskCompletionSource) {
        m8718a().post(new m25(this, k25Var.m6676c(), taskCompletionSource, k25Var));
    }

    /* JADX INFO: renamed from: d */
    public final void m8720d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f13076f) {
            this.f13075e.remove(taskCompletionSource);
        }
        m8718a().post(new n15(this, 1));
    }

    /* JADX INFO: renamed from: e */
    public final void m8721e() {
        HashSet hashSet = this.f13075e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.f13073c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
