package p000;

import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gd0 {
    public static final fd0 Companion = new fd0();

    /* JADX INFO: renamed from: a */
    public final dd0 f5782a;

    /* JADX INFO: renamed from: b */
    public final dd0 f5783b;

    /* JADX INFO: renamed from: c */
    public final dd0 f5784c;

    public gd0(ExecutorService executorService, ExecutorService executorService2) {
        executorService.getClass();
        executorService2.getClass();
        this.f5782a = new dd0(executorService);
        this.f5783b = new dd0(executorService);
        Tasks.forResult(null);
        this.f5784c = new dd0(executorService2);
    }

    /* JADX INFO: renamed from: a */
    public static final void m4141a() {
        fd0 fd0Var = Companion;
        fd0Var.getClass();
        if (((Boolean) new ed0(0, fd0Var, fd0.class, "isBackgroundThread", "isBackgroundThread()Z", 0, 0).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a background thread, was called on " + fd0.m3598a() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m4142b() {
        fd0 fd0Var = Companion;
        fd0Var.getClass();
        if (((Boolean) new ed0(0, fd0Var, fd0.class, "isBlockingThread", "isBlockingThread()Z", 0, 1).invoke()).booleanValue()) {
            return;
        }
        String str = "Must be called on a blocking thread, was called on " + fd0.m3598a() + '.';
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }
}
