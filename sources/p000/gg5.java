package p000;

import android.util.Log;
import java.text.ParseException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gg5 extends tf5 {

    /* JADX INFO: renamed from: a */
    public String f5897a;

    /* JADX INFO: renamed from: b */
    public String f5898b;

    /* JADX INFO: renamed from: c */
    public int f5899c;

    /* JADX INFO: renamed from: d */
    public String f5900d;

    /* JADX INFO: renamed from: e */
    public int f5901e;

    /* JADX INFO: renamed from: f */
    public long f5902f;

    @Override // p000.tf5
    /* JADX INFO: renamed from: a */
    public final String mo3087a() {
        return this.f5897a;
    }

    @Override // p000.tf5
    /* JADX INFO: renamed from: b */
    public final tf5 zza(String str) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("totpSessionInfo");
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("sharedSecretKey");
                String str2 = null;
                if (lh0.m7219T(strOptString)) {
                    strOptString = null;
                }
                this.f5898b = strOptString;
                this.f5899c = jSONObjectOptJSONObject.optInt("verificationCodeLength");
                String strOptString2 = jSONObjectOptJSONObject.optString("hashingAlgorithm");
                if (lh0.m7219T(strOptString2)) {
                    strOptString2 = null;
                }
                this.f5900d = strOptString2;
                this.f5901e = jSONObjectOptJSONObject.optInt("periodSec");
                String strOptString3 = jSONObjectOptJSONObject.optString("sessionInfo");
                if (!lh0.m7219T(strOptString3)) {
                    str2 = strOptString3;
                }
                this.f5897a = str2;
                String strOptString4 = jSONObjectOptJSONObject.optString("finalizeEnrollmentTime");
                try {
                    ji5 ji5VarM11024a = wi5.m11024a(strOptString4);
                    wi5.m11025b(ji5VarM11024a);
                    this.f5902f = ji5VarM11024a.m6523w();
                    return this;
                } catch (ParseException unused) {
                    Log.e("gg5", "Failed to parse timestamp: " + strOptString4);
                }
            }
            return this;
        } catch (NullPointerException | JSONException e) {
            throw tx3.m10173K(e, "gg5", str);
        }
    }

    @Override // p000.tf5, p000.pb5
    public final /* synthetic */ pb5 zza(String str) {
        zza(str);
        return this;
    }
}
