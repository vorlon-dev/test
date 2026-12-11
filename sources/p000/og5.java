package p000;

import io.flutter.plugins.firebase.auth.Constants;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class og5 implements pb5 {

    /* JADX INFO: renamed from: a */
    public String f11810a;

    /* JADX INFO: renamed from: b */
    public String f11811b;

    /* JADX INFO: renamed from: c */
    public long f11812c;

    /* JADX INFO: renamed from: d */
    public ArrayList f11813d;

    /* JADX INFO: renamed from: e */
    public String f11814e;

    @Override // p000.pb5
    public final pb5 zza(String str) throws z85 {
        try {
            JSONObject jSONObject = new JSONObject(str);
            n74.m7678a(jSONObject.optString("localId", null));
            n74.m7678a(jSONObject.optString(Constants.EMAIL, null));
            n74.m7678a(jSONObject.optString("displayName", null));
            this.f11810a = n74.m7678a(jSONObject.optString(Constants.ID_TOKEN, null));
            n74.m7678a(jSONObject.optString("photoUrl", null));
            this.f11811b = n74.m7678a(jSONObject.optString("refreshToken", null));
            this.f11812c = jSONObject.optLong("expiresIn", 0L);
            this.f11813d = cf5.m1942a(jSONObject.optJSONArray("mfaInfo"));
            this.f11814e = jSONObject.optString("mfaPendingCredential", null);
            return this;
        } catch (NullPointerException | JSONException e) {
            throw tx3.m10173K(e, "og5", str);
        }
    }
}
