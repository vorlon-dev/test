package p000;

import io.flutter.plugins.firebase.crashlytics.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qd5 implements mb5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14101a;

    /* JADX INFO: renamed from: b */
    public final String f14102b;

    /* JADX INFO: renamed from: c */
    public final String f14103c;

    /* JADX INFO: renamed from: d */
    public final String f14104d;

    public qd5(int i, String str, String str2, String str3) {
        this.f14101a = i;
        switch (i) {
            case 2:
                lh0.m7225h(str);
                this.f14102b = str;
                lh0.m7225h(str2);
                this.f14103c = str2;
                this.f14104d = str3;
                break;
            default:
                lh0.m7225h(str);
                this.f14102b = str;
                this.f14103c = str2;
                this.f14104d = str3;
                break;
        }
    }

    @Override // p000.mb5
    /* JADX INFO: renamed from: zza */
    public final String mo12156zza() throws JSONException {
        int i = this.f14101a;
        String str = this.f14104d;
        String str2 = this.f14103c;
        String str3 = this.f14102b;
        switch (i) {
            case 0:
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Constants.IDENTIFIER, str3);
                jSONObject.put("continueUri", str2);
                if (str != null) {
                    jSONObject.put("tenantId", str);
                }
                return jSONObject.toString();
            case 1:
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("oobCode", str3);
                if (str2 != null) {
                    jSONObject2.put("newPassword", str2);
                }
                if (str != null) {
                    jSONObject2.put("tenantId", str);
                }
                return jSONObject2.toString();
            default:
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(io.flutter.plugins.firebase.auth.Constants.ID_TOKEN, str3);
                jSONObject3.put("mfaEnrollmentId", str2);
                if (str != null) {
                    jSONObject3.put("tenantId", str);
                }
                return jSONObject3.toString();
        }
    }

    public qd5(String str, String str2) {
        this.f14101a = 0;
        lh0.m7225h(str);
        this.f14102b = str;
        this.f14103c = "http://localhost";
        this.f14104d = str2;
    }
}
