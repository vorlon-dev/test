package p000;

import io.flutter.plugins.firebase.auth.Constants;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ud5 implements pb5 {

    /* JADX INFO: renamed from: a */
    public String f16924a;

    /* JADX INFO: renamed from: b */
    public String f16925b;

    /* JADX INFO: renamed from: c */
    public boolean f16926c;

    /* JADX INFO: renamed from: d */
    public long f16927d;

    /* JADX INFO: renamed from: e */
    public ArrayList f16928e;

    /* JADX INFO: renamed from: f */
    public String f16929f;

    @Override // p000.pb5
    public final pb5 zza(String str) throws z85 {
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.optString("localId", null);
            jSONObject.optString(Constants.EMAIL, null);
            this.f16924a = jSONObject.optString(Constants.ID_TOKEN, null);
            this.f16925b = jSONObject.optString("refreshToken", null);
            this.f16926c = jSONObject.optBoolean("isNewUser", false);
            this.f16927d = jSONObject.optLong("expiresIn", 0L);
            this.f16928e = cf5.m1942a(jSONObject.optJSONArray("mfaInfo"));
            this.f16929f = jSONObject.optString("mfaPendingCredential", null);
            return this;
        } catch (NullPointerException | JSONException e) {
            throw tx3.m10173K(e, "ud5", str);
        }
    }
}
