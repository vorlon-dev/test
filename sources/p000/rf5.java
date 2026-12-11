package p000;

import io.flutter.plugins.firebase.auth.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rf5 implements pb5 {

    /* JADX INFO: renamed from: a */
    public String f14731a;

    /* JADX INFO: renamed from: b */
    public String f14732b;

    /* JADX INFO: renamed from: c */
    public long f14733c;

    @Override // p000.pb5
    public final pb5 zza(String str) throws z85 {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f14731a = n74.m7678a(jSONObject.optString(Constants.ID_TOKEN, null));
            n74.m7678a(jSONObject.optString("displayName", null));
            n74.m7678a(jSONObject.optString(Constants.EMAIL, null));
            this.f14732b = n74.m7678a(jSONObject.optString("refreshToken", null));
            this.f14733c = jSONObject.optLong("expiresIn", 0L);
            return this;
        } catch (NullPointerException | JSONException e) {
            throw tx3.m10173K(e, "rf5", str);
        }
    }
}
