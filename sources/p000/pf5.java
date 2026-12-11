package p000;

import io.flutter.plugins.firebase.auth.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pf5 implements pb5 {

    /* JADX INFO: renamed from: a */
    public String f13407a;

    /* JADX INFO: renamed from: b */
    public je5 f13408b;

    /* JADX INFO: renamed from: c */
    public String f13409c;

    /* JADX INFO: renamed from: d */
    public String f13410d;

    /* JADX INFO: renamed from: e */
    public long f13411e;

    @Override // p000.pb5
    public final pb5 zza(String str) throws z85 {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f13407a = n74.m7678a(jSONObject.optString(Constants.EMAIL));
            n74.m7678a(jSONObject.optString("passwordHash"));
            jSONObject.optBoolean("emailVerified", false);
            n74.m7678a(jSONObject.optString("displayName"));
            n74.m7678a(jSONObject.optString("photoUrl"));
            this.f13408b = je5.m6463a(jSONObject.optJSONArray("providerUserInfo"));
            this.f13409c = n74.m7678a(jSONObject.optString(Constants.ID_TOKEN));
            this.f13410d = n74.m7678a(jSONObject.optString("refreshToken"));
            this.f13411e = jSONObject.optLong("expiresIn", 0L);
            return this;
        } catch (NullPointerException | JSONException e) {
            throw tx3.m10173K(e, "pf5", str);
        }
    }
}
