package p000;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class dg5 extends tf5 {

    /* JADX INFO: renamed from: a */
    public String f3674a;

    @Override // p000.tf5
    /* JADX INFO: renamed from: a */
    public final String mo3087a() {
        return this.f3674a;
    }

    @Override // p000.tf5
    /* JADX INFO: renamed from: b */
    public final tf5 zza(String str) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("phoneSessionInfo");
            if (jSONObjectOptJSONObject == null) {
                return this;
            }
            String strOptString = jSONObjectOptJSONObject.optString("sessionInfo");
            if (lh0.m7219T(strOptString)) {
                strOptString = null;
            }
            this.f3674a = strOptString;
            return this;
        } catch (NullPointerException | JSONException e) {
            throw tx3.m10173K(e, "dg5", str);
        }
    }

    @Override // p000.tf5, p000.pb5
    public final /* synthetic */ pb5 zza(String str) {
        zza(str);
        return this;
    }
}
