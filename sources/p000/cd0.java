package p000;

import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class cd0 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    public final gr3 f2178a;

    /* JADX INFO: renamed from: b */
    public final C2527ml f2179b;

    /* JADX INFO: renamed from: c */
    public final Thread.UncaughtExceptionHandler f2180c;

    /* JADX INFO: renamed from: d */
    public final vb0 f2181d;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f2182e = new AtomicBoolean(false);

    public cd0(gr3 gr3Var, C2527ml c2527ml, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, vb0 vb0Var) {
        this.f2178a = gr3Var;
        this.f2179b = c2527ml;
        this.f2180c = uncaughtExceptionHandler;
        this.f2181d = vb0Var;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m1921a(Thread thread, Throwable th) {
        if (thread == null) {
            Log.e("FirebaseCrashlytics", "Crashlytics will not record uncaught exception; null thread", null);
            return false;
        }
        if (th == null) {
            Log.e("FirebaseCrashlytics", "Crashlytics will not record uncaught exception; null throwable", null);
            return false;
        }
        if (!this.f2181d.m10633b()) {
            return true;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics will not record uncaught exception; native crash exists for session.", null);
        }
        return false;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f2180c;
        AtomicBoolean atomicBoolean = this.f2182e;
        atomicBoolean.set(true);
        try {
            try {
                if (m1921a(thread, th)) {
                    gr3 gr3Var = this.f2178a;
                    ((mb0) gr3Var.f6099b).m7444i(this.f2179b, thread, th, false);
                } else if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "Uncaught exception will not be recorded by Crashlytics.", null);
                }
                if (uncaughtExceptionHandler != null) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Completed exception processing. Invoking default exception handler.", null);
                    }
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Completed exception processing, but no default exception handler.", null);
                    }
                    System.exit(1);
                }
                atomicBoolean.set(false);
            } catch (Exception e) {
                sn5 sn5Var = sn5.f15607d;
                if (sn5Var.m9888c(6)) {
                    Log.e("FirebaseCrashlytics", "An error occurred in the uncaught exception handler", e);
                }
                if (uncaughtExceptionHandler != null) {
                    sn5Var.m9889j("Completed exception processing. Invoking default exception handler.");
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                } else {
                    sn5Var.m9889j("Completed exception processing, but no default exception handler.");
                    System.exit(1);
                }
                atomicBoolean.set(false);
            }
        } catch (Throwable th2) {
            if (uncaughtExceptionHandler != null) {
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "Completed exception processing. Invoking default exception handler.", null);
                }
                uncaughtExceptionHandler.uncaughtException(thread, th);
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "Completed exception processing, but no default exception handler.", null);
                }
                System.exit(1);
            }
            atomicBoolean.set(false);
            throw th2;
        }
    }
}
