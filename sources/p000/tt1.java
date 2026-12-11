package p000;

import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class tt1 extends AbstractC1548hx {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt1(nw1 nw1Var, mp1 mp1Var) {
        super(nw1Var, mp1Var);
        nw1Var.getClass();
        mp1Var.getClass();
    }

    @Override // p000.AbstractC1548hx
    /* JADX INFO: renamed from: a */
    public final void mo4732a() {
        qw1 qw1Var = this.f6837b;
        if (qw1Var == null) {
            qw1Var = qw1.UNATTRIBUTED;
        }
        if (qw1Var == qw1.DIRECT) {
            qw1Var = qw1.INDIRECT;
        }
        qw1Var.getClass();
        ((jf3) this.f6836a.f11423a).m6472c("OneSignal", "PREFS_OS_OUTCOMES_CURRENT_IAM_INFLUENCE", qw1Var.toString());
    }

    @Override // p000.AbstractC1548hx
    /* JADX INFO: renamed from: b */
    public final int mo4733b() {
        return ((e60) this.f6836a.f11424b.m10556a()).getInfluenceParams().getIamLimit();
    }

    @Override // p000.AbstractC1548hx
    /* JADX INFO: renamed from: c */
    public final kw1 mo4734c() {
        return kw1.IAM;
    }

    @Override // p000.AbstractC1548hx
    /* JADX INFO: renamed from: e */
    public final String mo4736e() {
        return "iam_id";
    }

    @Override // p000.AbstractC1548hx
    /* JADX INFO: renamed from: f */
    public final int mo4737f() {
        return ((e60) this.f6836a.f11424b.m10556a()).getInfluenceParams().getIndirectIAMAttributionWindow();
    }

    @Override // p000.AbstractC1548hx
    /* JADX INFO: renamed from: g */
    public final JSONArray mo4738g() {
        String str = (String) ((jf3) this.f6836a.f11423a).m6470a("OneSignal", "PREFS_OS_LAST_IAMS_RECEIVED", String.class, "[]");
        return str != null ? new JSONArray(str) : new JSONArray();
    }

    @Override // p000.AbstractC1548hx
    /* JADX INFO: renamed from: h */
    public final JSONArray mo4739h(String str) {
        try {
            JSONArray jSONArrayMo4738g = mo4738g();
            try {
                JSONArray jSONArray = new JSONArray();
                int length = jSONArrayMo4738g.length();
                for (int i = 0; i < length; i++) {
                    if (!nz1.m7903b(str, jSONArrayMo4738g.getJSONObject(i).getString("iam_id"))) {
                        jSONArray.put(jSONArrayMo4738g.getJSONObject(i));
                    }
                }
                return jSONArray;
            } catch (JSONException e) {
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.ERROR, "Generating tracker lastChannelObjectReceived get JSONObject ", e);
                return jSONArrayMo4738g;
            }
        } catch (JSONException e2) {
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "Generating IAM tracker getLastChannelObjects JSONObject ", e2);
            return new JSONArray();
        }
    }

    @Override // p000.AbstractC1548hx
    /* JADX INFO: renamed from: j */
    public final void mo4741j() {
        String str = (String) ((jf3) this.f6836a.f11423a).m6470a("OneSignal", "PREFS_OS_OUTCOMES_CURRENT_IAM_INFLUENCE", String.class, qw1.UNATTRIBUTED.toString());
        qw1.Companion.getClass();
        qw1 qw1VarM9408a = qw1.C2719a.m9408a(str);
        qw1VarM9408a.getClass();
        if (qw1VarM9408a == qw1.INDIRECT) {
            this.f6838c = m4740i();
        }
        this.f6837b = qw1VarM9408a;
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "InAppMessageTracker.initInfluencedTypeFromCache: " + this, null);
    }

    @Override // p000.AbstractC1548hx
    /* JADX INFO: renamed from: l */
    public final void mo4743l(JSONArray jSONArray) {
        ((jf3) this.f6836a.f11423a).m6472c("OneSignal", "PREFS_OS_LAST_IAMS_RECEIVED", jSONArray.toString());
    }
}
