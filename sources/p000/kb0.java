package p000;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kb0 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f9068a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Throwable f9069b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Thread f9070c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2527ml f9071d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f9072e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ mb0 f9073f;

    public kb0(mb0 mb0Var, long j, Throwable th, Thread thread, C2527ml c2527ml, boolean z) {
        this.f9073f = mb0Var;
        this.f9068a = j;
        this.f9069b = th;
        this.f9070c = thread;
        this.f9071d = c2527ml;
        this.f9072e = z;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        long j = this.f9068a;
        long j2 = j / 1000;
        mb0 mb0Var = this.f9073f;
        String strM7442g = mb0Var.m7442g();
        if (strM7442g == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        mb0Var.f10441c.m9819i();
        ez3 ez3Var = mb0Var.f10451m;
        ez3Var.getClass();
        String strConcat = "Persisting fatal event for session ".concat(strM7442g);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", strConcat, null);
        }
        ez3Var.m3492g(this.f9069b, this.f9070c, "crash", new nt0(strM7442g, j2, nr0.f11321a), true);
        try {
            kz0 kz0Var = mb0Var.f10445g;
            String str = ".ae" + j;
            kz0Var.getClass();
            if (!new File((File) kz0Var.f9546c, str).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e);
        }
        boolean z = false;
        C2527ml c2527ml = this.f9071d;
        mb0Var.m7438c(false, c2527ml, false);
        mb0Var.m7439d(new C2538mu().f10798a, Boolean.valueOf(this.f9072e));
        return !mb0Var.f10440b.m4045a() ? Tasks.forResult(null) : ((TaskCompletionSource) ((AtomicReference) c2527ml.f10679y).get()).getTask().onSuccessTask(mb0Var.f10443e.f5782a, new wx4(this, strM7442g, 5, z));
    }
}
