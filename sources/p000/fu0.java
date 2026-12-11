package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class fu0 {
    /* JADX INFO: renamed from: a */
    public static final s02 m3895a(v53 v53Var, String str, a42 a42Var, rq1 rq1Var) {
        v53Var.getClass();
        str.getClass();
        if (!rq1Var.m9629c()) {
            s02.Companion.getClass();
            return new s02("onesignal_id", str, null);
        }
        if (!rq1Var.m9628a()) {
            s02.Companion.getClass();
            return new s02("onesignal_id", str, null);
        }
        String externalId = v53Var.getExternalId();
        if (externalId != null) {
            return new s02("external_id", externalId, a42Var.m159b(externalId));
        }
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.ERROR, "IV active but op has null externalId; falling back to onesignal_id", null);
        s02.Companion.getClass();
        return new s02("onesignal_id", str, null);
    }

    /* JADX INFO: renamed from: b */
    public static final String m3896b(v53 v53Var, a42 a42Var, rq1 rq1Var) {
        String externalId;
        v53Var.getClass();
        if (rq1Var.m9629c() && rq1Var.m9628a() && (externalId = v53Var.getExternalId()) != null) {
            return a42Var.m159b(externalId);
        }
        return null;
    }
}
