package p000;

import android.text.TextUtils;
import io.flutter.plugins.firebase.auth.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zd5 implements mb5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20449a;

    /* JADX INFO: renamed from: b */
    public String f20450b;

    /* JADX INFO: renamed from: c */
    public final String f20451c;

    /* JADX INFO: renamed from: d */
    public String f20452d;

    /* JADX INFO: renamed from: e */
    public final String f20453e;

    /* JADX INFO: renamed from: f */
    public final String f20454f;

    public zd5(String str, String str2, String str3, String str4, String str5, int i) {
        this.f20449a = i;
        switch (i) {
            case 1:
                lh0.m7225h(str);
                this.f20450b = str;
                lh0.m7225h(str2);
                this.f20451c = str2;
                lh0.m7225h(str3);
                this.f20452d = str3;
                lh0.m7225h(str4);
                this.f20453e = str4;
                this.f20454f = str5;
                break;
            case 2:
                lh0.m7225h(str);
                this.f20450b = str;
                lh0.m7225h(str2);
                this.f20451c = str2;
                this.f20452d = str3;
                this.f20453e = str4;
                this.f20454f = str5;
                break;
            case 3:
                this.f20450b = str;
                this.f20451c = str2;
                this.f20452d = str3;
                this.f20453e = str4;
                this.f20454f = str5;
                break;
            default:
                lh0.m7225h(Constants.SIGN_IN_METHOD_PHONE);
                lh0.m7225h(str);
                this.f20450b = str;
                this.f20452d = str2;
                this.f20453e = str3;
                this.f20451c = str4;
                this.f20454f = str5;
                break;
        }
    }

    @Override // p000.mb5
    /* JADX INFO: renamed from: zza */
    public String mo12156zza() throws JSONException {
        int i = this.f20449a;
        String str = this.f20454f;
        String str2 = this.f20453e;
        String str3 = this.f20451c;
        switch (i) {
            case 0:
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Constants.ID_TOKEN, this.f20450b);
                jSONObject.put("mfaProvider", 1);
                if (str3 != null) {
                    jSONObject.put("displayName", str3);
                }
                JSONObject jSONObject2 = new JSONObject();
                String str4 = this.f20452d;
                if (str4 != null) {
                    jSONObject2.put("sessionInfo", str4);
                }
                if (str2 != null) {
                    jSONObject2.put("code", str2);
                }
                jSONObject.put("phoneVerificationInfo", jSONObject2);
                if (str != null) {
                    jSONObject.put("tenantId", str);
                }
                return jSONObject.toString();
            case 1:
                String str5 = this.f20452d;
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(Constants.ID_TOKEN, this.f20450b);
                if (!TextUtils.isEmpty(str3)) {
                    jSONObject3.put("displayName", str3);
                }
                JSONObject jSONObject4 = new JSONObject();
                if (!TextUtils.isEmpty(str5)) {
                    jSONObject4.put("sessionInfo", str5);
                }
                if (!TextUtils.isEmpty(str2)) {
                    jSONObject4.put("verificationCode", str2);
                }
                jSONObject3.put("totpVerificationInfo", jSONObject4);
                if (!TextUtils.isEmpty(str)) {
                    jSONObject3.put("tenantId", str);
                }
                return jSONObject3.toString();
            default:
                JSONObject jSONObject5 = new JSONObject();
                String str6 = this.f20450b;
                if (str6 != null) {
                    jSONObject5.put(Constants.EMAIL, str6);
                }
                if (str3 != null) {
                    jSONObject5.put("password", str3);
                }
                String str7 = this.f20452d;
                if (str7 != null) {
                    jSONObject5.put("tenantId", str7);
                }
                if (str2 != null) {
                    tx3.m10174L(jSONObject5, "captchaResponse", str2);
                } else {
                    jSONObject5.put("clientType", "CLIENT_TYPE_ANDROID");
                }
                if (str != null) {
                    jSONObject5.put(Constants.ID_TOKEN, str);
                }
                return jSONObject5.toString();
        }
    }

    public /* synthetic */ zd5() {
        this.f20449a = 2;
    }
}
