package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mo5 extends ip5 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f10721e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ mm5 f10722f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ qp5 f10723v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo5(qp5 qp5Var, mm5 mm5Var, int i) {
        super(qp5Var, true);
        this.f10721e = i;
        switch (i) {
            case 1:
                this.f10722f = mm5Var;
                Objects.requireNonNull(qp5Var);
                this.f10723v = qp5Var;
                super(qp5Var, true);
                break;
            case 2:
                this.f10722f = mm5Var;
                Objects.requireNonNull(qp5Var);
                this.f10723v = qp5Var;
                super(qp5Var, true);
                break;
            case 3:
            case 4:
            default:
                this.f10722f = mm5Var;
                Objects.requireNonNull(qp5Var);
                this.f10723v = qp5Var;
                break;
            case 5:
                this.f10722f = mm5Var;
                Objects.requireNonNull(qp5Var);
                this.f10723v = qp5Var;
                super(qp5Var, true);
                break;
            case 6:
                this.f10722f = mm5Var;
                Objects.requireNonNull(qp5Var);
                this.f10723v = qp5Var;
                super(qp5Var, true);
                break;
        }
    }

    @Override // p000.ip5
    /* JADX INFO: renamed from: a */
    public final void mo1197a() {
        switch (this.f10721e) {
            case 0:
                qm5 qm5Var = this.f10723v.f14316f;
                lh0.m7228k(qm5Var);
                qm5Var.getGmpAppId(this.f10722f);
                break;
            case 1:
                qm5 qm5Var2 = this.f10723v.f14316f;
                lh0.m7228k(qm5Var2);
                qm5Var2.getCachedAppInstanceId(this.f10722f);
                break;
            case 2:
                qm5 qm5Var3 = this.f10723v.f14316f;
                lh0.m7228k(qm5Var3);
                qm5Var3.generateEventId(this.f10722f);
                break;
            case 3:
                qm5 qm5Var4 = this.f10723v.f14316f;
                lh0.m7228k(qm5Var4);
                qm5Var4.getCurrentScreenName(this.f10722f);
                break;
            case 4:
                qm5 qm5Var5 = this.f10723v.f14316f;
                lh0.m7228k(qm5Var5);
                qm5Var5.getCurrentScreenClass(this.f10722f);
                break;
            case 5:
                qm5 qm5Var6 = this.f10723v.f14316f;
                lh0.m7228k(qm5Var6);
                qm5Var6.getAppInstanceId(this.f10722f);
                break;
            default:
                qm5 qm5Var7 = this.f10723v.f14316f;
                lh0.m7228k(qm5Var7);
                qm5Var7.getSessionId(this.f10722f);
                break;
        }
    }

    @Override // p000.ip5
    /* JADX INFO: renamed from: b */
    public final void mo5729b() {
        int i = this.f10721e;
        mm5 mm5Var = this.f10722f;
        switch (i) {
            case 0:
                mm5Var.mo7538J(null);
                break;
            case 1:
                mm5Var.mo7538J(null);
                break;
            case 2:
                mm5Var.mo7538J(null);
                break;
            case 3:
                mm5Var.mo7538J(null);
                break;
            case 4:
                mm5Var.mo7538J(null);
                break;
            case 5:
                mm5Var.mo7538J(null);
                break;
            default:
                mm5Var.mo7538J(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mo5(qp5 qp5Var, mm5 mm5Var, int i, boolean z) {
        super(qp5Var, true);
        this.f10721e = i;
        this.f10722f = mm5Var;
        this.f10723v = qp5Var;
    }
}
