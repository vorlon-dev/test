package p000;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import io.flutter.plugins.firebase.analytics.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jg6 extends AbstractC1554i2 implements rp4 {
    public static final Parcelable.Creator<jg6> CREATOR = new p55(16);

    /* JADX INFO: renamed from: a */
    public String f8444a;

    /* JADX INFO: renamed from: b */
    public String f8445b;

    /* JADX INFO: renamed from: c */
    public String f8446c;

    /* JADX INFO: renamed from: d */
    public String f8447d;

    /* JADX INFO: renamed from: e */
    public Uri f8448e;

    /* JADX INFO: renamed from: f */
    public String f8449f;

    /* JADX INFO: renamed from: v */
    public String f8450v;

    /* JADX INFO: renamed from: w */
    public boolean f8451w;

    /* JADX INFO: renamed from: x */
    public String f8452x;

    public jg6(String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7) {
        this.f8444a = str;
        this.f8445b = str2;
        this.f8449f = str3;
        this.f8450v = str4;
        this.f8446c = str5;
        this.f8447d = str6;
        if (!TextUtils.isEmpty(str6)) {
            this.f8448e = Uri.parse(str6);
        }
        this.f8451w = z;
        this.f8452x = str7;
    }

    /* JADX INFO: renamed from: i */
    public static jg6 m6500i(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new jg6(jSONObject.optString(Constants.USER_ID), jSONObject.optString(io.flutter.plugins.firebase.auth.Constants.PROVIDER_ID), jSONObject.optString(io.flutter.plugins.firebase.auth.Constants.EMAIL), jSONObject.optString("phoneNumber"), jSONObject.optString("displayName"), jSONObject.optString("photoUrl"), jSONObject.optBoolean("isEmailVerified"), jSONObject.optString("rawUserInfo"));
        } catch (JSONException e) {
            Log.d("DefaultAuthUserInfo", "Failed to unpack UserInfo from JSON");
            throw new g75(e);
        }
    }

    @Override // p000.rp4
    /* JADX INFO: renamed from: a */
    public final String mo4869a() {
        return this.f8450v;
    }

    @Override // p000.rp4
    /* JADX INFO: renamed from: c */
    public final String mo4870c() {
        return this.f8446c;
    }

    @Override // p000.rp4
    /* JADX INFO: renamed from: e */
    public final Uri mo4871e() {
        String str = this.f8447d;
        if (!TextUtils.isEmpty(str) && this.f8448e == null) {
            this.f8448e = Uri.parse(str);
        }
        return this.f8448e;
    }

    @Override // p000.rp4
    /* JADX INFO: renamed from: f */
    public final boolean mo4872f() {
        return this.f8451w;
    }

    @Override // p000.rp4
    /* JADX INFO: renamed from: g */
    public final String mo4873g() {
        return this.f8445b;
    }

    @Override // p000.rp4
    public final String getUid() {
        return this.f8444a;
    }

    @Override // p000.rp4
    /* JADX INFO: renamed from: h */
    public final String mo4874h() {
        return this.f8449f;
    }

    /* JADX INFO: renamed from: j */
    public final String m6501j() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(Constants.USER_ID, this.f8444a);
            jSONObject.putOpt(io.flutter.plugins.firebase.auth.Constants.PROVIDER_ID, this.f8445b);
            jSONObject.putOpt("displayName", this.f8446c);
            jSONObject.putOpt("photoUrl", this.f8447d);
            jSONObject.putOpt(io.flutter.plugins.firebase.auth.Constants.EMAIL, this.f8449f);
            jSONObject.putOpt("phoneNumber", this.f8450v);
            jSONObject.putOpt("isEmailVerified", Boolean.valueOf(this.f8451w));
            jSONObject.putOpt("rawUserInfo", this.f8452x);
            return jSONObject.toString();
        } catch (JSONException e) {
            Log.d("DefaultAuthUserInfo", "Failed to jsonify this object");
            throw new g75(e);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 1, this.f8444a);
        u30.m10277f0(parcel, 2, this.f8445b);
        u30.m10277f0(parcel, 3, this.f8446c);
        u30.m10277f0(parcel, 4, this.f8447d);
        u30.m10277f0(parcel, 5, this.f8449f);
        u30.m10277f0(parcel, 6, this.f8450v);
        boolean z = this.f8451w;
        u30.m10303u0(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        u30.m10277f0(parcel, 8, this.f8452x);
        u30.m10313z0(parcel, iM10305v0);
    }
}
