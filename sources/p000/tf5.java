package p000;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class tf5 implements pb5 {
    /* JADX INFO: renamed from: a */
    public String mo3087a() {
        return null;
    }

    @Override // p000.pb5
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public tf5 zza(String str) throws z85 {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optJSONObject("phoneSessionInfo") != null) {
                dg5 dg5Var = new dg5();
                dg5Var.zza(str);
                return dg5Var;
            }
            if (jSONObject.optJSONObject("totpSessionInfo") == null) {
                throw new IllegalArgumentException("Missing phoneSessionInfo or totpSessionInfo.");
            }
            gg5 gg5Var = new gg5();
            gg5Var.zza(str);
            return gg5Var;
        } catch (NullPointerException e) {
            e = e;
            throw tx3.m10173K(e, "tf5", str);
        } catch (JSONException e2) {
            e = e2;
            throw tx3.m10173K(e, "tf5", str);
        }
    }
}
