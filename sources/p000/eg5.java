package p000;

import android.text.TextUtils;
import io.flutter.plugins.firebase.auth.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class eg5 implements vf5 {

    /* JADX INFO: renamed from: a */
    public final String f4375a;

    /* JADX INFO: renamed from: b */
    public final String f4376b;

    /* JADX INFO: renamed from: c */
    public final String f4377c;

    /* JADX INFO: renamed from: d */
    public final String f4378d;

    /* JADX INFO: renamed from: e */
    public final String f4379e;

    /* JADX INFO: renamed from: f */
    public final String f4380f;

    /* JADX INFO: renamed from: v */
    public qo5 f4381v;

    public eg5(String str, String str2, String str3, String str4, String str5, String str6) {
        lh0.m7225h(str);
        this.f4375a = str;
        lh0.m7225h(Constants.SIGN_IN_METHOD_PHONE);
        this.f4376b = str2;
        this.f4377c = str3;
        this.f4378d = str4;
        this.f4379e = str5;
        this.f4380f = str6;
    }

    @Override // p000.mb5
    /* JADX INFO: renamed from: zza */
    public final String mo12156zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Constants.ID_TOKEN, this.f4375a);
        jSONObject.put("mfaProvider", 1);
        String str = this.f4376b;
        if (str != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("phoneNumber", str);
            String str2 = this.f4378d;
            if (!TextUtils.isEmpty(str2)) {
                jSONObject2.put("recaptchaToken", str2);
            }
            String str3 = this.f4379e;
            if (!TextUtils.isEmpty(str3)) {
                jSONObject2.put("playIntegrityToken", str3);
            }
            qo5 qo5Var = this.f4381v;
            if (qo5Var != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("appSignatureHash", qo5Var.f14300b);
                jSONObject2.put("autoRetrievalInfo", jSONObject3);
            }
            String str4 = this.f4380f;
            if (str4 != null) {
                tx3.m10174L(jSONObject2, "captchaResponse", str4);
            } else {
                jSONObject2.put("clientType", "CLIENT_TYPE_ANDROID");
            }
            jSONObject.put("phoneEnrollmentInfo", jSONObject2);
        }
        if (!TextUtils.isEmpty(null)) {
            jSONObject.put("tenantId", (Object) null);
        }
        return jSONObject.toString();
    }
}
