package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yg3 extends w34 {

    /* JADX INFO: renamed from: c */
    public final g60 f19663c;

    /* JADX INFO: renamed from: d */
    public final mq1 f19664d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yg3(xg3 xg3Var, co1 co1Var, g60 g60Var, mq1 mq1Var) {
        super(xg3Var, co1Var);
        xg3Var.getClass();
        co1Var.getClass();
        g60Var.getClass();
        mq1Var.getClass();
        this.f19663c = g60Var;
        this.f19664d = mq1Var;
    }

    @Override // p000.w34
    /* JADX INFO: renamed from: o */
    public final void mo7812o(fm2 fm2Var) {
        ((wg3) fm2Var).getClass();
    }

    @Override // p000.w34
    /* JADX INFO: renamed from: z */
    public final v53 mo7813z(fm2 fm2Var, String str, String str2, Object obj) {
        wg3 wg3Var = (wg3) fm2Var;
        if (v74.m10604R0(str, "locationTimestamp", false) || v74.m10604R0(str, "locationBackground", false) || v74.m10604R0(str, "locationType", false) || v74.m10604R0(str, "locationAccuracy", false)) {
            return null;
        }
        String externalId = ((lq1) this.f19664d.m10556a()).getExternalId();
        boolean zM10604R0 = v74.m10604R0(str, "tags", false);
        g60 g60Var = this.f19663c;
        if (zM10604R0) {
            return (obj == null || !(obj instanceof String)) ? new ul0(((e60) g60Var.m10556a()).getAppId(), wg3Var.getOnesignalId(), externalId, str2) : new vz3(((e60) g60Var.m10556a()).getAppId(), wg3Var.getOnesignalId(), externalId, str2, (String) obj);
        }
        return new uz3(((e60) g60Var.m10556a()).getAppId(), wg3Var.getOnesignalId(), externalId, str2, obj);
    }
}
