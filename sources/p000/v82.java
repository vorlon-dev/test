package p000;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v82 {

    /* JADX INFO: renamed from: a */
    public final Context f17529a;

    /* JADX INFO: renamed from: b */
    public final WorkerParameters f17530b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f17531c;

    /* JADX INFO: renamed from: d */
    public boolean f17532d;

    public v82(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            C0522cg.m1952l("Application Context is null");
            throw null;
        }
        if (workerParameters == null) {
            C0522cg.m1952l("WorkerParameters is null");
            throw null;
        }
        this.f17529a = context;
        this.f17530b = workerParameters;
    }

    /* JADX INFO: renamed from: a */
    public ListenableFuture mo1167a() {
        b04 b04Var = new b04();
        b04Var.m1305j(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return b04Var;
    }

    /* JADX INFO: renamed from: d */
    public abstract b04 mo1169d();

    /* JADX INFO: renamed from: f */
    public final void m10617f() {
        this.f17531c = true;
        mo1168c();
    }

    /* JADX INFO: renamed from: c */
    public void mo1168c() {
    }
}
