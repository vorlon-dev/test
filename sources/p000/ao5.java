package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ao5 extends ip5 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f1037e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ qp5 f1038f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ Object f1039v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao5(qp5 qp5Var, Boolean bool) {
        super(qp5Var, true);
        this.f1037e = 0;
        this.f1039v = bool;
        Objects.requireNonNull(qp5Var);
        this.f1038f = qp5Var;
    }

    @Override // p000.ip5
    /* JADX INFO: renamed from: a */
    public final void mo1197a() {
        switch (this.f1037e) {
            case 0:
                qm5 qm5Var = this.f1038f.f14316f;
                lh0.m7228k(qm5Var);
                qm5Var.setMeasurementEnabled(((Boolean) this.f1039v).booleanValue(), this.f7461a);
                break;
            case 1:
                qm5 qm5Var2 = this.f1038f.f14316f;
                lh0.m7228k(qm5Var2);
                qm5Var2.retrieveAndUploadBatches(new ko5(this, (xx5) this.f1039v));
                break;
            default:
                qm5 qm5Var3 = this.f1038f.f14316f;
                lh0.m7228k(qm5Var3);
                qm5Var3.registerOnMeasurementEventListener((kp5) this.f1039v);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ao5(qp5 qp5Var, Object obj, int i) {
        super(qp5Var, true);
        this.f1037e = i;
        this.f1039v = obj;
        this.f1038f = qp5Var;
    }
}
