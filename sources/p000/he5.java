package p000;

import io.flutter.plugins.firebase.auth.Constants;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class he5 implements pb5 {

    /* JADX INFO: renamed from: a */
    public je5 f6579a;

    @Override // p000.pb5
    public final pb5 zza(String str) throws z85 {
        je5 je5Var;
        le5 le5Var;
        ArrayList arrayList;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("users")) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("users");
                boolean z = false;
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                    je5Var = new je5(0, new ArrayList());
                } else {
                    ArrayList arrayList2 = new ArrayList(jSONArrayOptJSONArray.length());
                    int i = 0;
                    while (i < jSONArrayOptJSONArray.length()) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                        if (jSONObject2 == null) {
                            le5Var = new le5();
                            le5Var.f9857f = new je5();
                            zf5 zf5Var = id5.f7147d;
                            le5Var.f9864m = dj5.f3742v;
                            arrayList = arrayList2;
                        } else {
                            String strM7678a = n74.m7678a(jSONObject2.optString("localId", null));
                            String strM7678a2 = n74.m7678a(jSONObject2.optString(Constants.EMAIL, null));
                            boolean zOptBoolean = jSONObject2.optBoolean("emailVerified", z);
                            String strM7678a3 = n74.m7678a(jSONObject2.optString("displayName", null));
                            String strM7678a4 = n74.m7678a(jSONObject2.optString("photoUrl", null));
                            je5 je5VarM6463a = je5.m6463a(jSONObject2.optJSONArray("providerUserInfo"));
                            n74.m7678a(jSONObject2.optString("rawPassword", null));
                            le5Var = new le5(strM7678a, strM7678a2, zOptBoolean, strM7678a3, strM7678a4, je5VarM6463a, n74.m7678a(jSONObject2.optString("phoneNumber", null)), jSONObject2.optLong("createdAt", 0L), jSONObject2.optLong("lastLoginAt", 0L), cf5.m1942a(jSONObject2.optJSONArray("mfaInfo")), oi5.m8148j(jSONObject2.optJSONArray("passkeyInfo")));
                            arrayList = arrayList2;
                        }
                        arrayList.add(le5Var);
                        i++;
                        arrayList2 = arrayList;
                        jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                        z = false;
                    }
                    je5Var = new je5(0, arrayList2);
                }
            } else {
                je5Var = new je5();
                je5Var.f8380a = new ArrayList();
            }
            this.f6579a = je5Var;
            return this;
        } catch (NullPointerException e) {
            e = e;
            throw tx3.m10173K(e, "he5", str);
        } catch (JSONException e2) {
            e = e2;
            throw tx3.m10173K(e, "he5", str);
        }
    }
}
