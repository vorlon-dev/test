package com.google.firebase.messaging;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.C0618a;
import com.google.firebase.messaging.FirebaseMessaging;
import io.flutter.plugins.firebase.auth.Constants;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p000.AbstractC3041yc;
import p000.C0017ab;
import p000.C1478ge;
import p000.C2511m7;
import p000.C2608og;
import p000.InterfaceC1430f8;
import p000.i50;
import p000.i84;
import p000.ik0;
import p000.kd1;
import p000.kx4;
import p000.l11;
import p000.lh0;
import p000.m11;
import p000.p11;
import p000.pr2;
import p000.q11;
import p000.q65;
import p000.qb4;
import p000.qr3;
import p000.rw0;
import p000.s11;
import p000.se3;
import p000.t64;
import p000.u11;
import p000.u96;
import p000.uh3;
import p000.v56;
import p000.w92;
import p000.wm0;
import p000.x70;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessaging {

    /* JADX INFO: renamed from: l */
    public static kd1 f2888l;

    /* JADX INFO: renamed from: m */
    public static uh3 f2889m = new i50(5);

    /* JADX INFO: renamed from: n */
    public static ScheduledThreadPoolExecutor f2890n;

    /* JADX INFO: renamed from: a */
    public final C0618a f2891a;

    /* JADX INFO: renamed from: b */
    public final Context f2892b;

    /* JADX INFO: renamed from: c */
    public final C0017ab f2893c;

    /* JADX INFO: renamed from: d */
    public final w92 f2894d;

    /* JADX INFO: renamed from: e */
    public final kx4 f2895e;

    /* JADX INFO: renamed from: f */
    public final u11 f2896f;

    /* JADX INFO: renamed from: g */
    public final ScheduledThreadPoolExecutor f2897g;

    /* JADX INFO: renamed from: h */
    public final ThreadPoolExecutor f2898h;

    /* JADX INFO: renamed from: i */
    public final x70 f2899i;

    /* JADX INFO: renamed from: j */
    public final m11 f2900j;

    /* JADX INFO: renamed from: k */
    public boolean f2901k;

    public FirebaseMessaging(final C0618a c0618a, uh3 uh3Var, uh3 uh3Var2, final m11 m11Var, uh3 uh3Var3, i84 i84Var) {
        c0618a.m2200a();
        final x70 x70Var = new x70(c0618a.f2641a);
        c0618a.m2200a();
        qr3 qr3Var = new qr3(c0618a.f2641a);
        C0017ab c0017ab = new C0017ab();
        c0017ab.f179a = c0618a;
        c0017ab.f180b = x70Var;
        c0017ab.f181c = qr3Var;
        c0017ab.f182d = uh3Var;
        c0017ab.f183e = uh3Var2;
        c0017ab.f184f = m11Var;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new pr2("Firebase-Messaging-Task"));
        final int i = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new pr2("Firebase-Messaging-Init"));
        final int i2 = 0;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new pr2("Firebase-Messaging-File-Io"));
        this.f2901k = false;
        f2889m = uh3Var3;
        this.f2891a = c0618a;
        this.f2896f = new u11(this, i84Var);
        c0618a.m2200a();
        final Context context = c0618a.f2641a;
        this.f2892b = context;
        rw0 rw0Var = new rw0();
        this.f2899i = x70Var;
        this.f2893c = c0017ab;
        this.f2900j = m11Var;
        w92 w92Var = new w92(context, c0618a, m11Var, c0017ab, x70Var);
        this.f2894d = w92Var;
        kx4 kx4Var = new kx4();
        kx4Var.f9528b = new C1478ge(0);
        kx4Var.f9527a = executorServiceNewSingleThreadExecutor;
        this.f2895e = kx4Var;
        this.f2897g = scheduledThreadPoolExecutor;
        this.f2898h = threadPoolExecutor;
        c0618a.m2200a();
        Context context2 = c0618a.f2641a;
        if (context2 instanceof Application) {
            ((Application) context2).registerActivityLifecycleCallbacks(rw0Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context2 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (w92Var.m10900d()) {
            q11 q11Var = new q11(this);
            l11 l11Var = (l11) m11Var;
            synchronized (l11Var) {
                l11Var.f9601k.add(q11Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: r11

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FirebaseMessaging f14516b;

            {
                this.f14516b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Task taskForException;
                int i3;
                int i4 = i2;
                FirebaseMessaging firebaseMessaging = this.f14516b;
                switch (i4) {
                    case 0:
                        if (firebaseMessaging.f2896f.m10234f() && firebaseMessaging.m2570j(firebaseMessaging.m2565e())) {
                            synchronized (firebaseMessaging) {
                                if (!firebaseMessaging.f2901k) {
                                    firebaseMessaging.m2569i(0L);
                                }
                                break;
                            }
                            return;
                        }
                        return;
                    default:
                        Context context3 = firebaseMessaging.f2892b;
                        AbstractC3041yc.m11573b(context3);
                        C0017ab c0017ab2 = firebaseMessaging.f2893c;
                        boolean zM2568h = firebaseMessaging.m2568h();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences sharedPreferencesM8608r = oq4.m8608r(context3);
                            if (!sharedPreferencesM8608r.contains("proxy_retention") || sharedPreferencesM8608r.getBoolean("proxy_retention", false) != zM2568h) {
                                qr3 qr3Var2 = (qr3) c0017ab2.f181c;
                                int i5 = 4;
                                if (qr3Var2.f14355c.m7742b() >= 241100000) {
                                    Bundle bundle = new Bundle();
                                    bundle.putBoolean("proxy_retention", zM2568h);
                                    u96 u96VarM10342e = u96.m10342e(qr3Var2.f14354b);
                                    synchronized (u96VarM10342e) {
                                        i3 = u96VarM10342e.f16848b;
                                        u96VarM10342e.f16848b = i3 + 1;
                                    }
                                    taskForException = u96VarM10342e.m10346f(new v56(i3, 4, bundle, 0));
                                } else {
                                    taskForException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                taskForException.addOnSuccessListener(new ExecutorC2605od(1), new wh0(i5, context3, zM2568h));
                            }
                        }
                        if (firebaseMessaging.m2568h()) {
                            firebaseMessaging.m2566f();
                            return;
                        }
                        return;
                }
            }
        });
        final ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new pr2("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new Callable() { // from class: pj4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                oj4 oj4Var;
                Context context3 = context;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor3 = scheduledThreadPoolExecutor2;
                x70 x70Var2 = x70Var;
                C0618a c0618a2 = c0618a;
                FirebaseMessaging firebaseMessaging = this;
                m11 m11Var2 = m11Var;
                synchronized (oj4.class) {
                    try {
                        WeakReference weakReference = oj4.f11874c;
                        oj4Var = weakReference != null ? (oj4) weakReference.get() : null;
                        if (oj4Var == null) {
                            SharedPreferences sharedPreferences = context3.getSharedPreferences("com.google.android.gms.appid", 0);
                            oj4 oj4Var2 = new oj4(sharedPreferences, scheduledThreadPoolExecutor3);
                            synchronized (oj4Var2) {
                                oj4Var2.f11875a = w92.m10896a(sharedPreferences, scheduledThreadPoolExecutor3);
                            }
                            oj4.f11874c = new WeakReference(oj4Var2);
                            oj4Var = oj4Var2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return new qj4(x70Var2, oj4Var, new jf4(c0618a2, firebaseMessaging, m11Var2), context3, scheduledThreadPoolExecutor3);
            }
        }).addOnSuccessListener(scheduledThreadPoolExecutor, new s11(this, i2));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: r11

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FirebaseMessaging f14516b;

            {
                this.f14516b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Task taskForException;
                int i3;
                int i4 = i;
                FirebaseMessaging firebaseMessaging = this.f14516b;
                switch (i4) {
                    case 0:
                        if (firebaseMessaging.f2896f.m10234f() && firebaseMessaging.m2570j(firebaseMessaging.m2565e())) {
                            synchronized (firebaseMessaging) {
                                if (!firebaseMessaging.f2901k) {
                                    firebaseMessaging.m2569i(0L);
                                }
                                break;
                            }
                            return;
                        }
                        return;
                    default:
                        Context context3 = firebaseMessaging.f2892b;
                        AbstractC3041yc.m11573b(context3);
                        C0017ab c0017ab2 = firebaseMessaging.f2893c;
                        boolean zM2568h = firebaseMessaging.m2568h();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences sharedPreferencesM8608r = oq4.m8608r(context3);
                            if (!sharedPreferencesM8608r.contains("proxy_retention") || sharedPreferencesM8608r.getBoolean("proxy_retention", false) != zM2568h) {
                                qr3 qr3Var2 = (qr3) c0017ab2.f181c;
                                int i5 = 4;
                                if (qr3Var2.f14355c.m7742b() >= 241100000) {
                                    Bundle bundle = new Bundle();
                                    bundle.putBoolean("proxy_retention", zM2568h);
                                    u96 u96VarM10342e = u96.m10342e(qr3Var2.f14354b);
                                    synchronized (u96VarM10342e) {
                                        i3 = u96VarM10342e.f16848b;
                                        u96VarM10342e.f16848b = i3 + 1;
                                    }
                                    taskForException = u96VarM10342e.m10346f(new v56(i3, 4, bundle, 0));
                                } else {
                                    taskForException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                taskForException.addOnSuccessListener(new ExecutorC2605od(1), new wh0(i5, context3, zM2568h));
                            }
                        }
                        if (firebaseMessaging.m2568h()) {
                            firebaseMessaging.m2566f();
                            return;
                        }
                        return;
                }
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static void m2561b(Runnable runnable, long j) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (f2890n == null) {
                    f2890n = new ScheduledThreadPoolExecutor(1, new pr2("TAG"));
                }
                f2890n.schedule(runnable, j, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static synchronized kd1 m2562c(Context context) {
        try {
            if (f2888l == null) {
                f2888l = new kd1(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2888l;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(C0618a c0618a) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) c0618a.m2202c(FirebaseMessaging.class);
        lh0.m7229l(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    /* JADX INFO: renamed from: a */
    public final String m2563a(boolean z) {
        Task taskContinueWithTask;
        t64 t64VarM2565e = m2565e();
        if (!m2570j(t64VarM2565e)) {
            if (z) {
                m2567g(t64VarM2565e.f15908a);
            }
            return t64VarM2565e.f15908a;
        }
        String strM11178e = x70.m11178e(this.f2891a);
        kx4 kx4Var = this.f2895e;
        synchronized (kx4Var) {
            taskContinueWithTask = (Task) ((C1478ge) kx4Var.f9528b).get(strM11178e);
            if (taskContinueWithTask == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + strM11178e);
                }
                w92 w92Var = this.f2894d;
                taskContinueWithTask = w92Var.m10901e().continueWithTask(Executors.newSingleThreadExecutor(new pr2("Firebase-Messaging-Task")), new C2608og(w92Var, 24)).onSuccessTask(this.f2898h, new ik0(this, strM11178e, z, t64VarM2565e)).continueWithTask((Executor) kx4Var.f9527a, new C2511m7(28, kx4Var, strM11178e));
                ((C1478ge) kx4Var.f9528b).put(strM11178e, taskContinueWithTask);
            } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + strM11178e);
            }
        }
        try {
            return (String) Tasks.await(taskContinueWithTask);
        } catch (InterruptedException | ExecutionException e) {
            throw new IOException("FCM Registration failed!", e);
        }
    }

    /* JADX INFO: renamed from: d */
    public final Task m2564d() {
        if (this.f2894d.m10900d()) {
            return Tasks.forException(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f2897g.execute(new p11(this, taskCompletionSource, 1));
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: e */
    public final t64 m2565e() {
        t64 t64VarM9951b;
        kd1 kd1VarM2562c = m2562c(this.f2892b);
        C0618a c0618a = this.f2891a;
        String strM2203g = "[DEFAULT]".equals(c0618a.getName()) ? "" : c0618a.m2203g();
        String strM11178e = x70.m11178e(this.f2891a);
        synchronized (kd1VarM2562c) {
            t64VarM9951b = t64.m9951b(((SharedPreferences) kd1VarM2562c.f9110b).getString(strM2203g + "|T|" + strM11178e + "|*", null));
        }
        return t64VarM9951b;
    }

    /* JADX INFO: renamed from: f */
    public final void m2566f() {
        Task taskForException;
        int i;
        qr3 qr3Var = (qr3) this.f2893c.f181c;
        int i2 = 1;
        if (qr3Var.f14355c.m7742b() >= 241100000) {
            u96 u96VarM10342e = u96.m10342e(qr3Var.f14354b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (u96VarM10342e) {
                i = u96VarM10342e.f16848b;
                u96VarM10342e.f16848b = i + 1;
            }
            taskForException = u96VarM10342e.m10346f(new v56(i, 5, bundle, 1)).continueWith(wm0.f18454c, qb4.f14054b);
        } else {
            taskForException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        taskForException.addOnSuccessListener(this.f2897g, new s11(this, i2));
    }

    /* JADX INFO: renamed from: g */
    public final void m2567g(String str) {
        C0618a c0618a = this.f2891a;
        if ("[DEFAULT]".equals(c0618a.getName())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Invoking onNewToken for app: " + c0618a.getName());
            }
            boolean zM10900d = this.f2894d.m10900d();
            Intent intent = new Intent();
            intent.putExtra(Constants.TOKEN, str);
            if (zM10900d) {
                intent.setAction("com.google.firebase.messaging.FCM_REGISTERED");
            } else {
                intent.setAction("com.google.firebase.messaging.NEW_TOKEN");
            }
            new se3(this.f2892b).m9823n(intent);
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m2568h() {
        Context context = this.f2892b;
        AbstractC3041yc.m11573b(context);
        if (!AbstractC3041yc.m11574c(context)) {
            return false;
        }
        if (this.f2891a.m2202c(InterfaceC1430f8.class) != null) {
            return true;
        }
        return q65.m9082j() && f2889m != null;
    }

    /* JADX INFO: renamed from: i */
    public final synchronized void m2569i(long j) {
        m2561b(new RunnableC0830a(this, Math.min(Math.max(30L, 2 * j), 28800L)), j);
        this.f2901k = true;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m2570j(t64 t64Var) {
        String str;
        if (t64Var != null) {
            String str2 = t64Var.f15908a;
            String strM11179d = this.f2899i.m11179d();
            if (System.currentTimeMillis() <= t64Var.f15909b + 604800000 && strM11179d.equals((String) t64Var.f15910c)) {
                if (!this.f2894d.m10900d()) {
                    return str2.length() <= 22;
                }
                try {
                    str = (String) Tasks.await(((l11) this.f2900j).m7028c());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }

    public Task<Void> register() {
        if (!this.f2894d.m10900d()) {
            return Tasks.forException(new IllegalStateException("API disabled. Please enable it by adding {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} to your app's manifest."));
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f2897g.execute(new p11(this, taskCompletionSource, 0));
        return taskCompletionSource.getTask();
    }
}
