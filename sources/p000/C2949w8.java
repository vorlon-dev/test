package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: renamed from: w8 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2949w8 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    public final fm1 f18140a;

    /* JADX INFO: renamed from: b */
    public Thread.UncaughtExceptionHandler f18141b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f18142c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f18143d;

    public C2949w8(fm1 fm1Var, lm1 lm1Var) {
        fm1Var.getClass();
        lm1Var.getClass();
        this.f18140a = fm1Var;
        this.f18142c = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m10852a() {
        if (!this.f18143d) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, "AndroidLogCrashHandler: not initialized, nothing to unregister", null);
        } else {
            Thread.setDefaultUncaughtExceptionHandler(this.f18141b);
            this.f18141b = null;
            this.f18143d = false;
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        String message;
        thread.getClass();
        th.getClass();
        synchronized (this.f18142c) {
            if (this.f18142c.contains(th)) {
                qd2.m9189d("AndroidLogCrashHandler: ignoring duplicate throwable instance");
                return;
            }
            this.f18142c.add(th);
            if (!o74.m7975V0(th.getClass().getSimpleName(), "ApplicationNotResponding", true) && ((message = th.getMessage()) == null || !o74.m7975V0(message, "Application Not Responding", true))) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
                C2869ud c2869ud = new C2869ud();
                c2869ud.addLast(th);
                while (true) {
                    if (c2869ud.isEmpty()) {
                        qd2 qd2Var = qd2.f14085a;
                        qd2.m9188c(gc2.DEBUG, "AndroidLogCrashHandler: crash not OneSignal-related, delegating", null);
                        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f18141b;
                        if (uncaughtExceptionHandler != null) {
                            uncaughtExceptionHandler.uncaughtException(thread, th);
                            return;
                        }
                        return;
                    }
                    Throwable th2 = (Throwable) c2869ud.removeFirst();
                    if (setNewSetFromMap.add(th2)) {
                        StackTraceElement[] stackTrace = th2.getStackTrace();
                        stackTrace.getClass();
                        if (i15.m4783o(stackTrace)) {
                            break;
                        }
                        Throwable cause = th2.getCause();
                        if (cause != null) {
                            c2869ud.addLast(cause);
                        }
                        Throwable[] suppressed = th2.getSuppressed();
                        suppressed.getClass();
                        for (Throwable th3 : suppressed) {
                            th3.getClass();
                            c2869ud.addLast(th3);
                        }
                    }
                }
            }
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.INFO, "AndroidLogCrashHandler: OneSignal-related crash detected, saving report", null);
            try {
                fm1 fm1Var = this.f18140a;
                String name = thread.getName();
                name.getClass();
                String name2 = th.getClass().getName();
                String message2 = th.getMessage();
                if (message2 == null) {
                    message2 = "";
                }
                ((lb2) fm1Var).m7119a(new xa0(name, name2, message2, dc0.m3000p0(th)), kc2.FATAL, true);
            } catch (Throwable th4) {
                qd2.m9188c(gc2.ERROR, n32.m7638n(th4, new StringBuilder("AndroidLogCrashHandler: failed to save crash report: ")), null);
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f18141b;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(thread, th);
            }
        }
    }
}
