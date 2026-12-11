package p000;

import io.flutter.plugins.firebase.auth.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pg5 implements pb5 {

    /* JADX INFO: renamed from: a */
    public String f13427a;

    /* JADX INFO: renamed from: b */
    public String f13428b;

    /* JADX INFO: renamed from: c */
    public long f13429c;

    /* JADX INFO: renamed from: d */
    public boolean f13430d;

    /* JADX INFO: renamed from: e */
    public String f13431e;

    /* JADX INFO: renamed from: f */
    public String f13432f;

    @Override // p000.pb5
    public final pb5 zza(String str) throws z85 {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f13427a = n74.m7678a(jSONObject.optString(Constants.ID_TOKEN, null));
            this.f13428b = n74.m7678a(jSONObject.optString("refreshToken", null));
            this.f13429c = jSONObject.optLong("expiresIn", 0L);
            n74.m7678a(jSONObject.optString("localId", null));
            this.f13430d = jSONObject.optBoolean("isNewUser", false);
            this.f13431e = n74.m7678a(jSONObject.optString("temporaryProof", null));
            this.f13432f = n74.m7678a(jSONObject.optString("phoneNumber", null));
            return this;
        } catch (NullPointerException | JSONException e) {
            throw tx3.m10173K(e, "pg5", str);
        }
    }
}
