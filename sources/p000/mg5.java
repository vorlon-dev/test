package p000;

import android.text.TextUtils;
import io.flutter.plugins.firebase.auth.Constants;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mg5 implements pb5 {

    /* JADX INFO: renamed from: A */
    public String f10575A;

    /* JADX INFO: renamed from: B */
    public String f10576B;

    /* JADX INFO: renamed from: C */
    public String f10577C;

    /* JADX INFO: renamed from: D */
    public ArrayList f10578D;

    /* JADX INFO: renamed from: E */
    public String f10579E;

    /* JADX INFO: renamed from: a */
    public boolean f10580a;

    /* JADX INFO: renamed from: b */
    public String f10581b;

    /* JADX INFO: renamed from: c */
    public String f10582c;

    /* JADX INFO: renamed from: d */
    public long f10583d;

    /* JADX INFO: renamed from: e */
    public String f10584e;

    /* JADX INFO: renamed from: f */
    public String f10585f;

    /* JADX INFO: renamed from: v */
    public String f10586v;

    /* JADX INFO: renamed from: w */
    public boolean f10587w;

    /* JADX INFO: renamed from: x */
    public String f10588x;

    /* JADX INFO: renamed from: y */
    public String f10589y;

    /* JADX INFO: renamed from: z */
    public String f10590z;

    /* JADX INFO: renamed from: a */
    public final wl5 m7476a() {
        if (TextUtils.isEmpty(this.f10588x) && TextUtils.isEmpty(this.f10589y)) {
            return null;
        }
        String str = this.f10585f;
        String str2 = this.f10589y;
        String str3 = this.f10588x;
        String str4 = this.f10576B;
        String str5 = this.f10590z;
        lh0.m7226i(str, "Must specify a non-empty providerId");
        if (!TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3)) {
            return new wl5(str, str2, str3, null, str4, str5, null);
        }
        C0522cg.m1952l("Must specify an idToken or an accessToken.");
        return null;
    }

    @Override // p000.pb5
    public final pb5 zza(String str) throws z85 {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f10580a = jSONObject.optBoolean("needConfirmation", false);
            jSONObject.optBoolean("needEmail", false);
            this.f10581b = n74.m7678a(jSONObject.optString(Constants.ID_TOKEN, null));
            this.f10582c = n74.m7678a(jSONObject.optString("refreshToken", null));
            this.f10583d = jSONObject.optLong("expiresIn", 0L);
            n74.m7678a(jSONObject.optString("localId", null));
            this.f10584e = n74.m7678a(jSONObject.optString(Constants.EMAIL, null));
            n74.m7678a(jSONObject.optString("displayName", null));
            n74.m7678a(jSONObject.optString("photoUrl", null));
            this.f10585f = n74.m7678a(jSONObject.optString(Constants.PROVIDER_ID, null));
            this.f10586v = n74.m7678a(jSONObject.optString("rawUserInfo", null));
            this.f10587w = jSONObject.optBoolean("isNewUser", false);
            this.f10588x = jSONObject.optString("oauthAccessToken", null);
            this.f10589y = jSONObject.optString("oauthIdToken", null);
            this.f10575A = n74.m7678a(jSONObject.optString("errorMessage", null));
            this.f10576B = n74.m7678a(jSONObject.optString("pendingToken", null));
            this.f10577C = n74.m7678a(jSONObject.optString("tenantId", null));
            this.f10578D = cf5.m1942a(jSONObject.optJSONArray("mfaInfo"));
            this.f10579E = n74.m7678a(jSONObject.optString("mfaPendingCredential", null));
            this.f10590z = n74.m7678a(jSONObject.optString("oauthTokenSecret", null));
            return this;
        } catch (NullPointerException | JSONException e) {
            throw tx3.m10173K(e, "mg5", str);
        }
    }
}
