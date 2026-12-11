package p000;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nm2 extends FutureTask {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC1386ef f11268a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nm2(RunnableC1386ef runnableC1386ef, ta1 ta1Var) {
        super(ta1Var);
        this.f11268a = runnableC1386ef;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        RunnableC1386ef runnableC1386ef = this.f11268a;
        AtomicBoolean atomicBoolean = runnableC1386ef.f4291e;
        try {
            Object obj = get();
            if (atomicBoolean.get()) {
                return;
            }
            runnableC1386ef.m3376b(obj);
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (atomicBoolean.get()) {
                return;
            }
            runnableC1386ef.m3376b(null);
        } catch (ExecutionException e2) {
            xh2.m11308n("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            xh2.m11308n("An error occurred while executing doInBackground()", th);
        }
    }
}
