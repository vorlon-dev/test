package p000;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jf5 implements mb5 {

    /* JADX INFO: renamed from: a */
    public final String f8406a;

    /* JADX INFO: renamed from: b */
    public final long f8407b;

    /* JADX INFO: renamed from: c */
    public final boolean f8408c;

    /* JADX INFO: renamed from: d */
    public final String f8409d;

    /* JADX INFO: renamed from: e */
    public final String f8410e;

    /* JADX INFO: renamed from: f */
    public final String f8411f;

    /* JADX INFO: renamed from: v */
    public final String f8412v;

    /* JADX INFO: renamed from: w */
    public final String f8413w;

    /* JADX INFO: renamed from: x */
    public final boolean f8414x;

    /* JADX INFO: renamed from: y */
    public qo5 f8415y;

    public jf5(String str, long j, boolean z, String str2, String str3, String str4, String str5, String str6, boolean z2) {
        lh0.m7225h(str);
        this.f8406a = str;
        this.f8407b = j;
        this.f8408c = z;
        this.f8409d = str2;
        this.f8410e = str3;
        this.f8411f = str4;
        this.f8412v = str5;
        this.f8413w = str6;
        this.f8414x = z2;
    }

    @Override // p000.mb5
    /* JADX INFO: renamed from: zza */
    public final String mo12156zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("phoneNumber", this.f8406a);
        String str = this.f8410e;
        if (str != null) {
            jSONObject.put("tenantId", str);
        }
        String str2 = this.f8411f;
        if (str2 != null) {
            jSONObject.put("recaptchaToken", str2);
        }
        qo5 qo5Var = this.f8415y;
        if (qo5Var != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("appSignatureHash", qo5Var.f14300b);
            jSONObject.put("autoRetrievalInfo", jSONObject2);
        }
        String str3 = this.f8412v;
        if (str3 != null) {
            jSONObject.put("playIntegrityToken", str3);
        }
        String str4 = this.f8413w;
        if (str4 != null) {
            tx3.m10174L(jSONObject, "captchaResponse", str4);
        } else {
            jSONObject.put("clientType", "CLIENT_TYPE_ANDROID");
        }
        return jSONObject.toString();
    }
}
