package p000;

import android.util.Log;
import io.flutter.plugins.firebase.auth.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rd5 implements mb5 {

    /* JADX INFO: renamed from: a */
    public final String f14702a;

    /* JADX INFO: renamed from: b */
    public final String f14703b;

    /* JADX INFO: renamed from: c */
    public final lq0 f14704c;

    /* JADX INFO: renamed from: d */
    public final String f14705d;

    /* JADX INFO: renamed from: e */
    public final String f14706e;

    static {
        String simpleName = rd5.class.getSimpleName();
        String[] strArr = new String[0];
        if (strArr.length != 0) {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (String str : strArr) {
                if (sb.length() > 1) {
                    sb.append(",");
                }
                sb.append(str);
            }
            sb.append("] ");
        }
        Object[] objArr = {simpleName, 23};
        if (!(simpleName.length() <= 23)) {
            throw new IllegalArgumentException(String.format("tag \"%s\" is longer than the %d character maximum", objArr));
        }
        for (int i = 2; i <= 7 && !Log.isLoggable(simpleName, i); i++) {
        }
    }

    public rd5(lq0 lq0Var, String str, String str2) {
        lh0.m7228k(lq0Var);
        this.f14704c = lq0Var;
        String str3 = lq0Var.f10131a;
        lh0.m7225h(str3);
        this.f14702a = str3;
        String str4 = lq0Var.f10133c;
        lh0.m7225h(str4);
        this.f14703b = str4;
        this.f14705d = str;
        this.f14706e = str2;
    }

    @Override // p000.mb5
    /* JADX INFO: renamed from: zza */
    public final String mo12156zza() throws JSONException {
        C1557i5 c1557i5;
        bj5 bj5Var = C1557i5.f6963d;
        String str = this.f14703b;
        lh0.m7225h(str);
        try {
            c1557i5 = new C1557i5(str);
        } catch (IllegalArgumentException unused) {
            c1557i5 = null;
        }
        String str2 = c1557i5 != null ? c1557i5.f6964a : null;
        String str3 = c1557i5 != null ? c1557i5.f6966c : null;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Constants.EMAIL, this.f14702a);
        if (str2 != null) {
            jSONObject.put("oobCode", str2);
        }
        if (str3 != null) {
            jSONObject.put("tenantId", str3);
        }
        String str4 = this.f14705d;
        if (str4 != null) {
            jSONObject.put(Constants.ID_TOKEN, str4);
        }
        String str5 = this.f14706e;
        if (str5 != null) {
            tx3.m10174L(jSONObject, "captchaResp", str5);
        } else {
            jSONObject.put("clientType", "CLIENT_TYPE_ANDROID");
        }
        return jSONObject.toString();
    }
}
