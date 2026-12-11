package p000;

import android.text.TextUtils;
import io.flutter.plugins.firebase.auth.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ff5 implements pb5 {

    /* JADX INFO: renamed from: a */
    public String f4982a;

    /* JADX INFO: renamed from: b */
    public String f4983b;

    /* JADX INFO: renamed from: c */
    public String f4984c;

    /* JADX INFO: renamed from: d */
    public cf5 f4985d;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p000.pb5
    public final pb5 zza(String str) throws z85 {
        String str2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f4982a = n74.m7678a(jSONObject.optString(Constants.EMAIL));
            this.f4983b = n74.m7678a(jSONObject.optString("newEmail"));
            int iOptInt = jSONObject.optInt("reqType");
            String str3 = null;
            if (iOptInt != 1) {
                switch (iOptInt) {
                    case 4:
                        str2 = "VERIFY_EMAIL";
                        break;
                    case 5:
                        str2 = "RECOVER_EMAIL";
                        break;
                    case 6:
                        str2 = "EMAIL_SIGNIN";
                        break;
                    case 7:
                        str2 = "VERIFY_AND_CHANGE_EMAIL";
                        break;
                    case 8:
                        str2 = "REVERT_SECOND_FACTOR_ADDITION";
                        break;
                    default:
                        str2 = null;
                        break;
                }
            } else {
                str2 = "PASSWORD_RESET";
            }
            this.f4984c = str2;
            if (TextUtils.isEmpty(str2)) {
                String strOptString = jSONObject.optString("requestType");
                switch (strOptString.hashCode()) {
                    case -1874510116:
                        if (strOptString.equals("REVERT_SECOND_FACTOR_ADDITION")) {
                            str3 = strOptString;
                        }
                        break;
                    case -1452371317:
                        if (strOptString.equals("PASSWORD_RESET")) {
                            str3 = strOptString;
                        }
                        break;
                    case -1341836234:
                        if (strOptString.equals("VERIFY_EMAIL")) {
                            str3 = strOptString;
                        }
                        break;
                    case -1099157829:
                        if (strOptString.equals("VERIFY_AND_CHANGE_EMAIL")) {
                            str3 = strOptString;
                        }
                        break;
                    case 870738373:
                        if (strOptString.equals("EMAIL_SIGNIN")) {
                            str3 = strOptString;
                        }
                        break;
                    case 970484929:
                        if (strOptString.equals("RECOVER_EMAIL")) {
                            str3 = strOptString;
                        }
                        break;
                }
                this.f4984c = str3;
            }
            if (jSONObject.has("mfaInfo")) {
                this.f4985d = cf5.m1943b(jSONObject.optJSONObject("mfaInfo"));
            }
            return this;
        } catch (NullPointerException e) {
            e = e;
            throw tx3.m10173K(e, "ff5", str);
        } catch (JSONException e2) {
            e = e2;
            throw tx3.m10173K(e, "ff5", str);
        }
    }
}
