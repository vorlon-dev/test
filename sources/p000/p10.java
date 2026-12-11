package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p10 extends mz1 {

    /* JADX INFO: renamed from: c */
    public final Executor f13055c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ q10 f13056d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f13057e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ q10 f13058f;

    /* JADX INFO: renamed from: v */
    public final Object f13059v;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p10(q10 q10Var, Callable callable) {
        this(q10Var, vm0.f17763a);
        this.f13057e = 1;
        this.f13058f = q10Var;
        this.f13059v = callable;
    }

    @Override // p000.mz1
    /* JADX INFO: renamed from: a */
    public final void mo7598a(Throwable th) {
        q10 q10Var = this.f13056d;
        q10Var.f13802C = null;
        if (th instanceof ExecutionException) {
            q10Var.m10224m(((ExecutionException) th).getCause());
        } else if (th instanceof CancellationException) {
            q10Var.cancel(false);
        } else {
            q10Var.m10224m(th);
        }
    }

    @Override // p000.mz1
    /* JADX INFO: renamed from: b */
    public final void mo7599b(Object obj) {
        this.f13056d.f13802C = null;
        int i = this.f13057e;
        q10 q10Var = this.f13058f;
        switch (i) {
            case 0:
                q10Var.m10225n((ListenableFuture) obj);
                break;
            default:
                q10Var.m10223l(obj);
                break;
        }
    }

    @Override // p000.mz1
    /* JADX INFO: renamed from: d */
    public final boolean mo7601d() {
        return this.f13056d.isDone();
    }

    @Override // p000.mz1
    /* JADX INFO: renamed from: e */
    public final Object mo7602e() {
        int i = this.f13057e;
        Object obj = this.f13059v;
        switch (i) {
            case 0:
                return ((wx4) obj).call();
            default:
                return ((Callable) obj).call();
        }
    }

    @Override // p000.mz1
    /* JADX INFO: renamed from: f */
    public final String mo7603f() {
        int i = this.f13057e;
        Object obj = this.f13059v;
        switch (i) {
            case 0:
                return ((wx4) obj).toString();
            default:
                return ((Callable) obj).toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p10(q10 q10Var, wx4 wx4Var, Executor executor) {
        this(q10Var, executor);
        this.f13057e = 0;
        this.f13058f = q10Var;
        this.f13059v = wx4Var;
    }

    public p10(q10 q10Var, Executor executor) {
        this.f13056d = q10Var;
        executor.getClass();
        this.f13055c = executor;
    }
}
