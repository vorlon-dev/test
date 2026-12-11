package p000;

import io.flutter.plugins.firebase.auth.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ng5 implements pb5 {

    /* JADX INFO: renamed from: a */
    public String f11144a;

    /* JADX INFO: renamed from: b */
    public String f11145b;

    /* JADX INFO: renamed from: c */
    public long f11146c;

    /* JADX INFO: renamed from: d */
    public boolean f11147d;

    @Override // p000.pb5
    public final pb5 zza(String str) throws z85 {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f11144a = n74.m7678a(jSONObject.optString(Constants.ID_TOKEN, null));
            this.f11145b = n74.m7678a(jSONObject.optString("refreshToken", null));
            this.f11146c = jSONObject.optLong("expiresIn", 0L);
            this.f11147d = jSONObject.optBoolean("isNewUser", false);
            return this;
        } catch (NullPointerException | JSONException e) {
            throw tx3.m10173K(e, "ng5", str);
        }
    }
}
