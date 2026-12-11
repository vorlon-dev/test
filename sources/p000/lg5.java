package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.flutter.plugins.firebase.auth.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lg5 extends AbstractC1554i2 implements mb5 {
    public static final Parcelable.Creator<lg5> CREATOR = new p55(28);

    /* JADX INFO: renamed from: A */
    public String f9909A;

    /* JADX INFO: renamed from: B */
    public String f9910B;

    /* JADX INFO: renamed from: C */
    public String f9911C;

    /* JADX INFO: renamed from: D */
    public boolean f9912D;

    /* JADX INFO: renamed from: E */
    public String f9913E;

    /* JADX INFO: renamed from: b */
    public String f9915b;

    /* JADX INFO: renamed from: c */
    public String f9916c;

    /* JADX INFO: renamed from: d */
    public String f9917d;

    /* JADX INFO: renamed from: e */
    public String f9918e;

    /* JADX INFO: renamed from: f */
    public String f9919f;

    /* JADX INFO: renamed from: v */
    public String f9920v;

    /* JADX INFO: renamed from: w */
    public String f9921w;

    /* JADX INFO: renamed from: y */
    public boolean f9923y;

    /* JADX INFO: renamed from: z */
    public String f9924z;

    /* JADX INFO: renamed from: a */
    public String f9914a = "http://localhost";

    /* JADX INFO: renamed from: x */
    public boolean f9922x = true;

    public lg5(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.f9916c = str;
        this.f9917d = str2;
        this.f9921w = str4;
        this.f9924z = str5;
        this.f9911C = str6;
        this.f9913E = str7;
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str5)) {
            C0522cg.m1952l("idToken, accessToken and authCode cannot all be null");
            throw null;
        }
        lh0.m7225h(str3);
        this.f9918e = str3;
        this.f9919f = null;
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append("id_token=");
            sb.append(str);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append("access_token=");
            sb.append(str2);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(null)) {
            sb.append("identifier=null&");
        }
        if (!TextUtils.isEmpty(str4)) {
            sb.append("oauth_token_secret=");
            sb.append(str4);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(str5)) {
            sb.append("code=");
            sb.append(str5);
            sb.append("&");
        }
        if (!TextUtils.isEmpty(str8)) {
            sb.append("nonce=");
            sb.append(str8);
            sb.append("&");
        }
        this.f9920v = vc4.m10665r(sb, "providerId=", str3);
        this.f9923y = true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 2, this.f9914a);
        u30.m10277f0(parcel, 3, this.f9915b);
        u30.m10277f0(parcel, 4, this.f9916c);
        u30.m10277f0(parcel, 5, this.f9917d);
        u30.m10277f0(parcel, 6, this.f9918e);
        u30.m10277f0(parcel, 7, this.f9919f);
        u30.m10277f0(parcel, 8, this.f9920v);
        u30.m10277f0(parcel, 9, this.f9921w);
        boolean z = this.f9922x;
        u30.m10303u0(parcel, 10, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.f9923y;
        u30.m10303u0(parcel, 11, 4);
        parcel.writeInt(z2 ? 1 : 0);
        u30.m10277f0(parcel, 12, this.f9924z);
        u30.m10277f0(parcel, 13, this.f9909A);
        u30.m10277f0(parcel, 14, this.f9910B);
        u30.m10277f0(parcel, 15, this.f9911C);
        boolean z3 = this.f9912D;
        u30.m10303u0(parcel, 16, 4);
        parcel.writeInt(z3 ? 1 : 0);
        u30.m10277f0(parcel, 17, this.f9913E);
        u30.m10313z0(parcel, iM10305v0);
    }

    @Override // p000.mb5
    /* JADX INFO: renamed from: zza */
    public final String mo12156zza() throws JSONException {
        String str = this.f9910B;
        String str2 = this.f9909A;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("autoCreate", this.f9923y);
        jSONObject.put("returnSecureToken", this.f9922x);
        String str3 = this.f9915b;
        if (str3 != null) {
            jSONObject.put(Constants.ID_TOKEN, str3);
        }
        String str4 = this.f9920v;
        if (str4 != null) {
            jSONObject.put("postBody", str4);
        }
        String str5 = this.f9911C;
        if (str5 != null) {
            jSONObject.put("tenantId", str5);
        }
        String str6 = this.f9913E;
        if (str6 != null) {
            jSONObject.put("pendingToken", str6);
        }
        if (!TextUtils.isEmpty(str2)) {
            jSONObject.put("sessionId", str2);
        }
        if (TextUtils.isEmpty(str)) {
            String str7 = this.f9914a;
            if (str7 != null) {
                jSONObject.put("requestUri", str7);
            }
        } else {
            jSONObject.put("requestUri", str);
        }
        jSONObject.put("returnIdpCredential", this.f9912D);
        return jSONObject.toString();
    }
}
