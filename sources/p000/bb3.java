package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import io.flutter.plugins.firebase.auth.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bb3 extends an2 {
    public static final Parcelable.Creator<bb3> CREATOR = new wg5(11);

    /* JADX INFO: renamed from: a */
    public final String f1428a;

    /* JADX INFO: renamed from: b */
    public final String f1429b;

    /* JADX INFO: renamed from: c */
    public final long f1430c;

    /* JADX INFO: renamed from: d */
    public final String f1431d;

    public bb3(String str, String str2, long j, String str3) {
        lh0.m7225h(str);
        this.f1428a = str;
        this.f1429b = str2;
        this.f1430c = j;
        lh0.m7225h(str3);
        this.f1431d = str3;
    }

    /* JADX INFO: renamed from: l */
    public static bb3 m1397l(JSONObject jSONObject) {
        if (jSONObject.has("enrollmentTimestamp")) {
            return new bb3(jSONObject.optString("uid"), jSONObject.optString("displayName"), jSONObject.optLong("enrollmentTimestamp"), jSONObject.optString("phoneNumber"));
        }
        C0522cg.m1952l("An enrollment timestamp in seconds of UTC time since Unix epoch is required to build a PhoneMultiFactorInfo instance.");
        return null;
    }

    @Override // p000.an2
    /* JADX INFO: renamed from: c */
    public final String mo421c() {
        return this.f1429b;
    }

    @Override // p000.an2
    public final String getUid() {
        return this.f1428a;
    }

    @Override // p000.an2
    /* JADX INFO: renamed from: i */
    public final long mo422i() {
        return this.f1430c;
    }

    @Override // p000.an2
    /* JADX INFO: renamed from: j */
    public final String mo423j() {
        return Constants.SIGN_IN_METHOD_PHONE;
    }

    @Override // p000.an2
    /* JADX INFO: renamed from: k */
    public final JSONObject mo424k() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("factorIdKey", Constants.SIGN_IN_METHOD_PHONE);
            jSONObject.putOpt("uid", this.f1428a);
            jSONObject.putOpt("displayName", this.f1429b);
            jSONObject.putOpt("enrollmentTimestamp", Long.valueOf(this.f1430c));
            jSONObject.putOpt("phoneNumber", this.f1431d);
            return jSONObject;
        } catch (JSONException e) {
            Log.d("PhoneMultiFactorInfo", "Failed to jsonify this object");
            throw new g75(e);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 1, this.f1428a);
        u30.m10277f0(parcel, 2, this.f1429b);
        u30.m10303u0(parcel, 3, 8);
        parcel.writeLong(this.f1430c);
        u30.m10277f0(parcel, 4, this.f1431d);
        u30.m10313z0(parcel, iM10305v0);
    }
}
