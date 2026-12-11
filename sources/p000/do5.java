package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class do5 extends ip5 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ qp5 f3828e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public do5(qp5 qp5Var) {
        super(qp5Var, true);
        Objects.requireNonNull(qp5Var);
        this.f3828e = qp5Var;
    }

    @Override // p000.ip5
    /* JADX INFO: renamed from: a */
    public final void mo1197a() {
        qp5 qp5Var = this.f3828e;
        long j = qp5Var.f14317g;
        qm5 qm5Var = qp5Var.f14316f;
        if (j >= 170) {
            lh0.m7228k(qm5Var);
            qm5Var.resetAnalyticsDataWithElapsedTime(this.f7461a, this.f7462b);
        } else {
            lh0.m7228k(qm5Var);
            qm5Var.resetAnalyticsData(this.f7461a);
        }
    }
}
