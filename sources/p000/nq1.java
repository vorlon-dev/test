package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class nq1 extends w34 {

    /* JADX INFO: renamed from: c */
    public final g60 f11303c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nq1(mq1 mq1Var, co1 co1Var, g60 g60Var) {
        super(mq1Var, co1Var);
        mq1Var.getClass();
        co1Var.getClass();
        g60Var.getClass();
        this.f11303c = g60Var;
    }

    @Override // p000.w34
    /* JADX INFO: renamed from: o */
    public final void mo7812o(fm2 fm2Var) {
        ((lq1) fm2Var).getClass();
    }

    @Override // p000.w34
    /* JADX INFO: renamed from: z */
    public final v53 mo7813z(fm2 fm2Var, String str, String str2, Object obj) {
        lq1 lq1Var = (lq1) fm2Var;
        g60 g60Var = this.f11303c;
        return (obj == null || !(obj instanceof String)) ? new sl0(((e60) g60Var.m10556a()).getAppId(), lq1Var.getOnesignalId(), lq1Var.getExternalId(), str2) : new rz3(((e60) g60Var.m10556a()).getAppId(), lq1Var.getOnesignalId(), lq1Var.getExternalId(), str2, (String) obj);
    }
}
