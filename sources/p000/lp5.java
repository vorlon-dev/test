package p000;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lp5 extends ip5 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f10124e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Activity f10125f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ rw0 f10126v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lp5(rw0 rw0Var, Activity activity, int i) {
        super((qp5) rw0Var.f15050b, true);
        this.f10124e = i;
        switch (i) {
            case 1:
                this.f10125f = activity;
                this.f10126v = rw0Var;
                super((qp5) rw0Var.f15050b, true);
                break;
            case 2:
                this.f10125f = activity;
                this.f10126v = rw0Var;
                super((qp5) rw0Var.f15050b, true);
                break;
            case 3:
                this.f10125f = activity;
                this.f10126v = rw0Var;
                super((qp5) rw0Var.f15050b, true);
                break;
            case 4:
                this.f10125f = activity;
                this.f10126v = rw0Var;
                super((qp5) rw0Var.f15050b, true);
                break;
            default:
                this.f10125f = activity;
                this.f10126v = rw0Var;
                break;
        }
    }

    @Override // p000.ip5
    /* JADX INFO: renamed from: a */
    public final void mo1197a() {
        switch (this.f10124e) {
            case 0:
                qm5 qm5Var = ((qp5) this.f10126v.f15050b).f14316f;
                lh0.m7228k(qm5Var);
                qm5Var.onActivityStartedByScionActivityInfo(tn5.m10077i(this.f10125f), this.f7462b);
                break;
            case 1:
                qm5 qm5Var2 = ((qp5) this.f10126v.f15050b).f14316f;
                lh0.m7228k(qm5Var2);
                qm5Var2.onActivityResumedByScionActivityInfo(tn5.m10077i(this.f10125f), this.f7462b);
                break;
            case 2:
                qm5 qm5Var3 = ((qp5) this.f10126v.f15050b).f14316f;
                lh0.m7228k(qm5Var3);
                qm5Var3.onActivityPausedByScionActivityInfo(tn5.m10077i(this.f10125f), this.f7462b);
                break;
            case 3:
                qm5 qm5Var4 = ((qp5) this.f10126v.f15050b).f14316f;
                lh0.m7228k(qm5Var4);
                qm5Var4.onActivityStoppedByScionActivityInfo(tn5.m10077i(this.f10125f), this.f7462b);
                break;
            default:
                qm5 qm5Var5 = ((qp5) this.f10126v.f15050b).f14316f;
                lh0.m7228k(qm5Var5);
                qm5Var5.onActivityDestroyedByScionActivityInfo(tn5.m10077i(this.f10125f), this.f7462b);
                break;
        }
    }
}
