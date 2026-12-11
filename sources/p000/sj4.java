package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sj4 extends an2 {
    public static final Parcelable.Creator<sj4> CREATOR = new wg5(16);

    /* JADX INFO: renamed from: a */
    public final String f15486a;

    /* JADX INFO: renamed from: b */
    public final String f15487b;

    /* JADX INFO: renamed from: c */
    public final long f15488c;

    /* JADX INFO: renamed from: d */
    public final jg5 f15489d;

    public sj4(String str, String str2, long j, jg5 jg5Var) {
        lh0.m7225h(str);
        this.f15486a = str;
        this.f15487b = str2;
        this.f15488c = j;
        lh0.m7229l(jg5Var, "totpInfo cannot be null.");
        this.f15489d = jg5Var;
    }

    /* JADX INFO: renamed from: l */
    public static sj4 m9851l(JSONObject jSONObject) {
        if (!jSONObject.has("enrollmentTimestamp")) {
            C0522cg.m1952l("An enrollment timestamp in seconds of UTC time since Unix epoch is required to build a TotpMultiFactorInfo instance.");
            return null;
        }
        long jOptLong = jSONObject.optLong("enrollmentTimestamp");
        if (jSONObject.opt("totpInfo") != null) {
            return new sj4(jSONObject.optString("uid"), jSONObject.optString("displayName"), jOptLong, new jg5());
        }
        C0522cg.m1952l("A totpInfo is required to build a TotpMultiFactorInfo instance.");
        return null;
    }

    @Override // p000.an2
    /* JADX INFO: renamed from: c */
    public final String mo421c() {
        return this.f15487b;
    }

    @Override // p000.an2
    public final String getUid() {
        return this.f15486a;
    }

    @Override // p000.an2
    /* JADX INFO: renamed from: i */
    public final long mo422i() {
        return this.f15488c;
    }

    @Override // p000.an2
    /* JADX INFO: renamed from: j */
    public final String mo423j() {
        return "totp";
    }

    @Override // p000.an2
    /* JADX INFO: renamed from: k */
    public final JSONObject mo424k() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("factorIdKey", "totp");
            jSONObject.putOpt("uid", this.f15486a);
            jSONObject.putOpt("displayName", this.f15487b);
            jSONObject.putOpt("enrollmentTimestamp", Long.valueOf(this.f15488c));
            jSONObject.putOpt("totpInfo", this.f15489d);
            return jSONObject;
        } catch (JSONException e) {
            Log.d("TotpMultiFactorInfo", "Failed to jsonify this object");
            throw new g75(e);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 1, this.f15486a);
        u30.m10277f0(parcel, 2, this.f15487b);
        u30.m10303u0(parcel, 3, 8);
        parcel.writeLong(this.f15488c);
        u30.m10275e0(parcel, 4, this.f15489d, i);
        u30.m10313z0(parcel, iM10305v0);
    }
}
