package p000;

import io.flutter.plugins.firebase.auth.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class be5 implements pb5 {

    /* JADX INFO: renamed from: a */
    public String f1491a;

    /* JADX INFO: renamed from: b */
    public String f1492b;

    @Override // p000.pb5
    public final pb5 zza(String str) throws z85 {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f1491a = n74.m7678a(jSONObject.optString(Constants.ID_TOKEN));
            this.f1492b = n74.m7678a(jSONObject.optString("refreshToken"));
            return this;
        } catch (NullPointerException | JSONException e) {
            throw tx3.m10173K(e, "be5", str);
        }
    }
}
