package p000;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yj4 extends v53 {

    /* JADX INFO: renamed from: e */
    public final ff1 f19800e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public yj4(String str, String str2, String str3, boolean z, BigDecimal bigDecimal, List<hi3> list) {
        this();
        str.getClass();
        str2.getClass();
        bigDecimal.getClass();
        list.getClass();
        fm2.m3679E(this, "appId", str, 12);
        fm2.m3679E(this, "onesignalId", str2, 12);
        m10583G(str3);
        fm2.m3685v(this, "treatNewAsExisting", z, 12);
        fm2.m3684u(this, "amountSpent", bigDecimal);
        fm2.m3687x(this, "purchases", list, 12);
    }

    @Override // p000.v53
    /* JADX INFO: renamed from: H */
    public final void mo397H(Map map) {
        map.getClass();
        if (map.containsKey(getOnesignalId())) {
            Object obj = map.get(getOnesignalId());
            obj.getClass();
            fm2.m3679E(this, "onesignalId", (String) obj, 12);
        }
    }

    @Override // p000.fm2
    /* JADX INFO: renamed from: a */
    public final List mo3319a(JSONArray jSONArray, String str) throws JSONException {
        if (!str.equals("purchases")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            hi3 hi3Var = new hi3();
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            jSONObject.getClass();
            hi3Var.m3697q(jSONObject);
            arrayList.add(hi3Var);
        }
        return arrayList;
    }

    public final BigDecimal getAmountSpent() {
        return fm2.m3680e(this, "amountSpent");
    }

    public final String getAppId() {
        String str = (String) m3693k("appId", null);
        str.getClass();
        return str;
    }

    @Override // p000.v53
    public String getApplyToRecordId() {
        return getOnesignalId();
    }

    @Override // p000.v53
    public boolean getCanStartExecute() {
        tk1 tk1Var = tk1.f16166a;
        String onesignalId = getOnesignalId();
        tk1Var.getClass();
        return !tk1.m10067b(onesignalId);
    }

    @Override // p000.v53
    public String getCreateComparisonKey() {
        return "";
    }

    @Override // p000.v53
    public ff1 getGroupComparisonType() {
        return this.f19800e;
    }

    @Override // p000.v53
    public String getModifyComparisonKey() {
        return getAppId() + ".User." + getOnesignalId();
    }

    public final String getOnesignalId() {
        String str = (String) m3693k("onesignalId", null);
        str.getClass();
        return str;
    }

    public final List<hi3> getPurchases() {
        List<hi3> list = (List) m3693k("purchases", null);
        list.getClass();
        return list;
    }

    public final boolean getTreatNewAsExisting() {
        return m3690f("treatNewAsExisting", null);
    }

    public yj4() {
        super("track-purchase");
        this.f19800e = ff1.ALTER;
    }
}
