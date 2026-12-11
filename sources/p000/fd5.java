package p000;

import io.flutter.plugins.firebase.auth.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fd5 implements mb5 {

    /* JADX INFO: renamed from: a */
    public final String f4961a;

    /* JADX INFO: renamed from: b */
    public final String f4962b;

    /* JADX INFO: renamed from: c */
    public final String f4963c;

    public fd5(String str, String str2, String str3) {
        this.f4961a = str;
        this.f4962b = str2;
        this.f4963c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof fd5)) {
                return false;
            }
            fd5 fd5Var = (fd5) obj;
            String str = fd5Var.f4961a;
            String str2 = this.f4961a;
            if (str2 == null) {
                if (str != null) {
                    return false;
                }
            } else if (!str2.equals(str)) {
                return false;
            }
            if (!this.f4962b.equals(fd5Var.f4962b) || !ba0.m1364c(1, 1) || !this.f4963c.equals(fd5Var.f4963c)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        String str = this.f4961a;
        return this.f4963c.hashCode() ^ (((((((str == null ? 0 : str.hashCode()) ^ (-1426366582)) * 1000003) ^ this.f4962b.hashCode()) * 1000003) ^ ba0.m1357C(1)) * 1000003);
    }

    public final String toString() {
        return ba0.m1380s(vc4.m10666s("RevokeTokenRequest{providerId=apple.com, tenantId=", this.f4961a, ", token=", this.f4962b, ", tokenType="), "ACCESS_TOKEN", ", idToken=", this.f4963c, "}");
    }

    @Override // p000.mb5
    /* JADX INFO: renamed from: zza */
    public final String mo12156zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Constants.ID_TOKEN, this.f4963c);
        jSONObject.put(Constants.TOKEN, this.f4962b);
        jSONObject.put(Constants.PROVIDER_ID, "apple.com");
        jSONObject.put("tokenType", "ACCESS_TOKEN");
        jSONObject.put("tenantId", this.f4961a);
        return jSONObject.toString();
    }
}
