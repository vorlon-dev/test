package androidx.work;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import p000.RunnableC0022af;
import p000.b04;
import p000.t82;
import p000.v82;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Worker extends v82 {

    /* JADX INFO: renamed from: e */
    public b04 f990e;

    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // p000.v82
    /* JADX INFO: renamed from: a */
    public final ListenableFuture mo1167a() {
        b04 b04Var = new b04();
        this.f17530b.f994d.execute(new RunnableC0022af(this, b04Var));
        return b04Var;
    }

    @Override // p000.v82
    /* JADX INFO: renamed from: d */
    public final b04 mo1169d() {
        this.f990e = new b04();
        this.f17530b.f994d.execute(new RunnableC0022af(this, 26));
        return this.f990e;
    }

    /* JADX INFO: renamed from: g */
    public abstract t82 mo1171g();
}
