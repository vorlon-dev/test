package p000;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ck5 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2326a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FirebaseAnalytics f2327b;

    public ck5(FirebaseAnalytics firebaseAnalytics, int i) {
        this.f2326a = i;
        switch (i) {
            case 1:
                Objects.requireNonNull(firebaseAnalytics);
                this.f2327b = firebaseAnalytics;
                break;
            default:
                Objects.requireNonNull(firebaseAnalytics);
                this.f2327b = firebaseAnalytics;
                break;
        }
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.f2326a;
        FirebaseAnalytics firebaseAnalytics = this.f2327b;
        switch (i) {
            case 0:
                qp5 qp5Var = firebaseAnalytics.f2652a;
                qp5Var.getClass();
                mm5 mm5Var = new mm5();
                qp5Var.m9313a(new mo5(qp5Var, mm5Var, 5));
                return mm5Var.m7539c(120000L);
            default:
                qp5 qp5Var2 = firebaseAnalytics.f2652a;
                qp5Var2.getClass();
                mm5 mm5Var2 = new mm5();
                qp5Var2.m9313a(new mo5(qp5Var2, mm5Var2, 6));
                return (Long) mm5.m7537Q(mm5Var2.m7540u(120000L), Long.class);
        }
    }
}
