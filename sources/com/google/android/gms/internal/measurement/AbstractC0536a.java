package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Process;
import android.os.UserManager;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.AbstractC2856u0;
import p000.RunnableC2679q;
import p000.a04;
import p000.pl4;
import p000.ql4;
import p000.v45;
import p000.vm0;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0536a {

    /* JADX INFO: renamed from: a */
    public static UserManager f2448a = null;

    /* JADX INFO: renamed from: b */
    public static volatile boolean f2449b = false;

    /* JADX INFO: renamed from: a */
    public static AbstractC2856u0 m2049a(Context context, Callable callable, Executor executor) {
        v45 v45Var = new v45(callable, 12);
        if (m2050b(context)) {
            ql4 ql4Var = new ql4();
            ql4Var.f14238x = new pl4(ql4Var, v45Var);
            executor.execute(ql4Var);
            return ql4Var;
        }
        a04 a04Var = new a04();
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        zzkv zzkvVar = new zzkv(atomicBoolean, context, a04Var, v45Var, executor);
        context.registerReceiver(zzkvVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        if (!m2050b(context) || !atomicBoolean.compareAndSet(false, true)) {
            a04Var.mo2193a(new RunnableC2679q(a04Var, atomicBoolean, context, zzkvVar, 9, false), vm0.f17763a);
            return a04Var;
        }
        try {
            context.unregisterReceiver(zzkvVar);
        } catch (IllegalArgumentException e) {
            Log.w("DirectBootUtils", "Failed to unregister receiver", e);
        }
        ql4 ql4Var2 = new ql4();
        ql4Var2.f14238x = new pl4(ql4Var2, v45Var);
        executor.execute(ql4Var2);
        a04Var.m10225n(ql4Var2);
        return a04Var;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0050 A[Catch: all -> 0x000f, TryCatch #1 {all -> 0x000f, blocks: (B:7:0x0009, B:9:0x000d, B:16:0x0017, B:18:0x001b, B:19:0x0025, B:32:0x0050, B:33:0x0052, B:22:0x002b, B:24:0x0031, B:28:0x003e, B:30:0x004c), top: B:39:0x0009, inners: #0 }] */
    /* JADX INFO: renamed from: b */
    public static boolean m2050b(Context context) {
        if (f2449b) {
            return true;
        }
        synchronized (AbstractC0536a.class) {
            try {
                if (f2449b) {
                    return true;
                }
                int i = 1;
                while (true) {
                    boolean z = false;
                    if (i <= 2) {
                        if (f2448a == null) {
                            f2448a = (UserManager) context.getSystemService(UserManager.class);
                        }
                        UserManager userManager = f2448a;
                        if (userManager == null) {
                            z = true;
                        } else {
                            try {
                                if (userManager.isUserUnlocked() || !userManager.isUserRunning(Process.myUserHandle())) {
                                    z = true;
                                }
                            } catch (NullPointerException e) {
                                Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e);
                                f2448a = null;
                                i++;
                            }
                        }
                        if (z) {
                            f2449b = true;
                        }
                        return z;
                    }
                    if (z) {
                        f2448a = null;
                    }
                    if (z) {
                        f2449b = true;
                    }
                    return z;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
