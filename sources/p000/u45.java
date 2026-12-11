package p000;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class u45 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16763a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BasePendingResult f16764b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f16765c;

    public u45(wx4 wx4Var, BasePendingResult basePendingResult) {
        this.f16764b = basePendingResult;
        Objects.requireNonNull(wx4Var);
        this.f16765c = wx4Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m10315a(Status status) {
        op3 op3Var;
        switch (this.f16763a) {
            case 0:
                if (status.f2424a > 0) {
                    ((TaskCompletionSource) this.f16765c).setException(status.f2426c != null ? new to3(status) : new C2865u9(status));
                    return;
                }
                BasePendingResult basePendingResult = this.f16764b;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                lh0.m7231n(!basePendingResult.f2436h, "Result has already been consumed.");
                try {
                    if (!basePendingResult.f2431c.await(0L, timeUnit)) {
                        basePendingResult.m2037d(Status.f2422w);
                    }
                    break;
                } catch (InterruptedException unused) {
                    basePendingResult.m2037d(Status.f2420f);
                }
                lh0.m7231n(basePendingResult.m2038e(), "Result is not ready.");
                synchronized (basePendingResult.f2429a) {
                    lh0.m7231n(!basePendingResult.f2436h, "Result has already been consumed.");
                    lh0.m7231n(basePendingResult.m2038e(), "Result is not ready.");
                    op3Var = basePendingResult.f2434f;
                    basePendingResult.f2434f = null;
                    basePendingResult.f2436h = true;
                    break;
                }
                a45 a45Var = (a45) basePendingResult.f2433e.getAndSet(null);
                if (a45Var != null) {
                    ((Set) a45Var.f82a.f1636b).remove(basePendingResult);
                }
                lh0.m7228k(op3Var);
                ((TaskCompletionSource) this.f16765c).setResult(null);
                return;
            default:
                ((Map) ((wx4) this.f16765c).f18595b).remove(this.f16764b);
                return;
        }
    }

    public u45(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, qb4 qb4Var) {
        this.f16764b = basePendingResult;
        this.f16765c = taskCompletionSource;
    }
}
