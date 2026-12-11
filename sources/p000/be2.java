package p000;

import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class be2 extends v53 {

    /* JADX INFO: renamed from: e */
    public final String f1484e;

    /* JADX INFO: renamed from: f */
    public final ff1 f1485f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public be2(String str, String str2, String str3, String str4, n53 n53Var) throws JSONException {
        String string;
        String string2;
        this();
        str.getClass();
        str2.getClass();
        fm2.m3679E(this, "appId", str, 12);
        fm2.m3679E(this, "onesignalId", str2, 12);
        m10583G(str3);
        fm2.m3678D(this, "existingOnesignalId", str4, null, 12);
        if (n53Var != null) {
            fm2.m3678D(this, "profileEmail", null, null, 12);
            fm2.m3678D(this, "profileSms", null, null, 12);
            fm2.m3676B(this, "profileEmailEnabled", null);
            fm2.m3676B(this, "profileSmsEnabled", null);
            Map map = n53Var.f10981a;
            map.getClass();
            if (map.isEmpty()) {
                string = null;
            } else {
                JSONObject jSONObject = new JSONObject();
                gk5.m4219v(jSONObject, map);
                string = jSONObject.toString();
            }
            fm2.m3678D(this, "profileTags", string, null, 12);
            Map map2 = n53Var.f10982b;
            map2.getClass();
            if (map2.isEmpty()) {
                string2 = null;
            } else {
                JSONObject jSONObject2 = new JSONObject();
                gk5.m4219v(jSONObject2, map2);
                string2 = jSONObject2.toString();
            }
            fm2.m3678D(this, "profileAliases", string2, null, 12);
        }
    }

    @Override // p000.v53
    /* JADX INFO: renamed from: H */
    public final void mo397H(Map map) {
        map.getClass();
        if (map.containsKey(getExistingOnesignalId())) {
            Object obj = map.get(getExistingOnesignalId());
            obj.getClass();
            fm2.m3678D(this, "existingOnesignalId", (String) obj, null, 12);
        }
    }

    /* JADX INFO: renamed from: I */
    public final boolean m1433I() {
        String email$com_onesignal_core = getEmail$com_onesignal_core();
        if (email$com_onesignal_core != null && !o74.m7986g1(email$com_onesignal_core)) {
            return true;
        }
        String sms$com_onesignal_core = getSms$com_onesignal_core();
        return ((sms$com_onesignal_core == null || o74.m7986g1(sms$com_onesignal_core)) && getTags$com_onesignal_core().isEmpty() && getAliases$com_onesignal_core().isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: J */
    public final void m1434J(be2 be2Var) throws JSONException {
        String string;
        String string2;
        be2Var.getClass();
        String email$com_onesignal_core = be2Var.getEmail$com_onesignal_core();
        if (email$com_onesignal_core != null && !o74.m7986g1(email$com_onesignal_core)) {
            boolean zM10599M0 = v74.m10599M0(be2Var.getEmail$com_onesignal_core(), getEmail$com_onesignal_core(), true);
            Boolean emailEnabled$com_onesignal_core = getEmailEnabled$com_onesignal_core();
            Boolean emailEnabled$com_onesignal_core2 = be2Var.getEmailEnabled$com_onesignal_core();
            if (!zM10599M0 || emailEnabled$com_onesignal_core2 != null) {
                emailEnabled$com_onesignal_core = emailEnabled$com_onesignal_core2;
            }
            fm2.m3676B(this, "profileEmailEnabled", emailEnabled$com_onesignal_core);
            fm2.m3678D(this, "profileEmail", be2Var.getEmail$com_onesignal_core(), null, 12);
        }
        String sms$com_onesignal_core = be2Var.getSms$com_onesignal_core();
        if (sms$com_onesignal_core != null && !o74.m7986g1(sms$com_onesignal_core)) {
            boolean zM7903b = nz1.m7903b(be2Var.getSms$com_onesignal_core(), getSms$com_onesignal_core());
            Boolean smsEnabled$com_onesignal_core = getSmsEnabled$com_onesignal_core();
            Boolean smsEnabled$com_onesignal_core2 = be2Var.getSmsEnabled$com_onesignal_core();
            if (!zM7903b || smsEnabled$com_onesignal_core2 != null) {
                smsEnabled$com_onesignal_core = smsEnabled$com_onesignal_core2;
            }
            fm2.m3676B(this, "profileSmsEnabled", smsEnabled$com_onesignal_core);
            fm2.m3678D(this, "profileSms", be2Var.getSms$com_onesignal_core(), null, 12);
        }
        if (!be2Var.getTags$com_onesignal_core().isEmpty()) {
            LinkedHashMap linkedHashMapM6508N = jh2.m6508N(getTags$com_onesignal_core(), be2Var.getTags$com_onesignal_core());
            if (linkedHashMapM6508N.isEmpty()) {
                string2 = null;
            } else {
                JSONObject jSONObject = new JSONObject();
                gk5.m4219v(jSONObject, linkedHashMapM6508N);
                string2 = jSONObject.toString();
            }
            fm2.m3678D(this, "profileTags", string2, null, 12);
        }
        if (be2Var.getAliases$com_onesignal_core().isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMapM6508N2 = jh2.m6508N(getAliases$com_onesignal_core(), be2Var.getAliases$com_onesignal_core());
        if (linkedHashMapM6508N2.isEmpty()) {
            string = null;
        } else {
            JSONObject jSONObject2 = new JSONObject();
            gk5.m4219v(jSONObject2, linkedHashMapM6508N2);
            string = jSONObject2.toString();
        }
        fm2.m3678D(this, "profileAliases", string, null, 12);
    }

    public final Map<String, String> getAliases$com_onesignal_core() {
        return AbstractC3062yw.m11773b((String) m3693k("profileAliases", null));
    }

    public final String getAppId() {
        String str = (String) m3693k("appId", null);
        str.getClass();
        return str;
    }

    @Override // p000.v53
    public String getApplyToRecordId() {
        String existingOnesignalId = getExistingOnesignalId();
        return existingOnesignalId == null ? getOnesignalId() : existingOnesignalId;
    }

    @Override // p000.v53
    public boolean getCanStartExecute() {
        if (getExistingOnesignalId() == null) {
            return true;
        }
        tk1 tk1Var = tk1.f16166a;
        String existingOnesignalId = getExistingOnesignalId();
        existingOnesignalId.getClass();
        tk1Var.getClass();
        return !v74.m10604R0(existingOnesignalId, "local-", false);
    }

    @Override // p000.v53
    public String getCreateComparisonKey() {
        return getAppId() + ".User." + getOnesignalId();
    }

    public final String getEmail$com_onesignal_core() {
        return (String) m3693k("profileEmail", null);
    }

    public final Boolean getEmailEnabled$com_onesignal_core() {
        return fm2.m3681l(this, "profileEmailEnabled");
    }

    public final String getExistingOnesignalId() {
        return (String) m3693k("existingOnesignalId", null);
    }

    @Override // p000.v53
    public ff1 getGroupComparisonType() {
        return this.f1485f;
    }

    @Override // p000.v53
    public String getModifyComparisonKey() {
        return this.f1484e;
    }

    public final String getOnesignalId() {
        String str = (String) m3693k("onesignalId", null);
        str.getClass();
        return str;
    }

    public final String getSms$com_onesignal_core() {
        return (String) m3693k("profileSms", null);
    }

    public final Boolean getSmsEnabled$com_onesignal_core() {
        return fm2.m3681l(this, "profileSmsEnabled");
    }

    public final Map<String, String> getTags$com_onesignal_core() {
        return AbstractC3062yw.m11773b((String) m3693k("profileTags", null));
    }

    @Override // p000.v53
    public final String toString() throws JSONException {
        JSONObject jSONObjectM3689F = m3689F();
        String email$com_onesignal_core = getEmail$com_onesignal_core();
        if (email$com_onesignal_core != null && !o74.m7986g1(email$com_onesignal_core)) {
            jSONObjectM3689F.put("profileEmail", "<set>");
        }
        String sms$com_onesignal_core = getSms$com_onesignal_core();
        if (sms$com_onesignal_core != null && !o74.m7986g1(sms$com_onesignal_core)) {
            jSONObjectM3689F.put("profileSms", "<set>");
        }
        if (!getTags$com_onesignal_core().isEmpty()) {
            jSONObjectM3689F.put("profileTags", getTags$com_onesignal_core().size());
        }
        if (!getAliases$com_onesignal_core().isEmpty()) {
            jSONObjectM3689F.put("profileAliases", getAliases$com_onesignal_core().size());
        }
        String string = jSONObjectM3689F.toString();
        string.getClass();
        return string;
    }

    public /* synthetic */ be2(String str, String str2, String str3, String str4, n53 n53Var, int i, si0 si0Var) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : n53Var);
    }

    public be2() {
        super("login-user");
        this.f1484e = "";
        this.f1485f = ff1.CREATE;
    }
}
