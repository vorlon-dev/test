package p000;

import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class we5 implements pb5 {

    /* JADX INFO: renamed from: a */
    public String f18278a;

    /* JADX INFO: renamed from: b */
    public dj5 f18279b;

    /* JADX INFO: renamed from: a */
    public final String m11006a(String str) {
        lh0.m7225h(str);
        dj5 dj5Var = this.f18279b;
        if (dj5Var == null || dj5Var.isEmpty()) {
            return null;
        }
        dj5 dj5Var2 = this.f18279b;
        int i = dj5Var2.f3744f;
        int i2 = 0;
        while (i2 < i) {
            Object obj = dj5Var2.get(i2);
            i2++;
            cd5 cd5Var = (cd5) obj;
            String str2 = cd5Var.f2187b;
            String str3 = cd5Var.f2186a;
            if (str2 != null && str3 != null && str3.equals(str)) {
                return str2;
            }
        }
        return null;
    }

    @Override // p000.pb5
    public final pb5 zza(String str) throws z85 {
        dj5 dj5Var;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f18278a = n74.m7678a(jSONObject.optString("recaptchaKey"));
            if (jSONObject.has("recaptchaEnforcementState")) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("recaptchaEnforcementState");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                    zf5 zf5Var = id5.f7147d;
                    dj5Var = dj5.f3742v;
                } else {
                    zf5 zf5Var2 = id5.f7147d;
                    Object[] objArrCopyOf = new Object[4];
                    int i = 0;
                    int i2 = 0;
                    boolean z = false;
                    while (i < jSONArrayOptJSONArray.length()) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                        cd5 cd5Var = jSONObject2 == null ? new cd5(null, null) : new cd5(n74.m7678a(jSONObject2.optString("provider")), n74.m7678a(jSONObject2.optString("enforcementState")));
                        int iM9963G = t93.m9963G(objArrCopyOf.length, i2 + 1);
                        if (iM9963G > objArrCopyOf.length || z) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM9963G);
                            z = false;
                        }
                        objArrCopyOf[i2] = cd5Var;
                        i++;
                        i2++;
                    }
                    dj5Var = i2 == 0 ? dj5.f3742v : new dj5(i2, objArrCopyOf);
                }
                this.f18279b = dj5Var;
            }
            return this;
        } catch (NullPointerException e) {
            e = e;
            throw tx3.m10173K(e, "we5", str);
        } catch (JSONException e2) {
            e = e2;
            throw tx3.m10173K(e, "we5", str);
        }
    }
}
