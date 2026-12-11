package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ue5 extends AbstractC1554i2 implements pb5 {
    public static final Parcelable.Creator<ue5> CREATOR = new p55(25);

    /* JADX INFO: renamed from: a */
    public String f16939a;

    /* JADX INFO: renamed from: b */
    public String f16940b;

    /* JADX INFO: renamed from: c */
    public Long f16941c;

    /* JADX INFO: renamed from: d */
    public String f16942d;

    /* JADX INFO: renamed from: e */
    public Long f16943e;

    public ue5(String str, String str2, Long l, String str3) {
        this(str, str2, l, str3, Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX INFO: renamed from: i */
    public static ue5 m10376i(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            ue5 ue5Var = new ue5();
            ue5Var.f16939a = jSONObject.optString("refresh_token", null);
            ue5Var.f16940b = jSONObject.optString("access_token", null);
            ue5Var.f16941c = Long.valueOf(jSONObject.optLong("expires_in"));
            ue5Var.f16942d = jSONObject.optString("token_type", null);
            ue5Var.f16943e = Long.valueOf(jSONObject.optLong("issued_at"));
            return ue5Var;
        } catch (JSONException e) {
            Log.d("ue5", "Failed to read GetTokenResponse from JSONObject");
            throw new g75(e);
        }
    }

    /* JADX INFO: renamed from: j */
    public final String m10377j() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("refresh_token", this.f16939a);
            jSONObject.put("access_token", this.f16940b);
            jSONObject.put("expires_in", this.f16941c);
            jSONObject.put("token_type", this.f16942d);
            jSONObject.put("issued_at", this.f16943e);
            return jSONObject.toString();
        } catch (JSONException e) {
            Log.d("ue5", "Failed to convert GetTokenResponse to JSON");
            throw new g75(e);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 2, this.f16939a);
        u30.m10277f0(parcel, 3, this.f16940b);
        Long l = this.f16941c;
        u30.m10273d0(parcel, 4, Long.valueOf(l == null ? 0L : l.longValue()));
        u30.m10277f0(parcel, 5, this.f16942d);
        Long l2 = this.f16943e;
        l2.getClass();
        u30.m10273d0(parcel, 6, l2);
        u30.m10313z0(parcel, iM10305v0);
    }

    @Override // p000.pb5
    public final pb5 zza(String str) throws z85 {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f16939a = n74.m7678a(jSONObject.optString("refresh_token"));
            this.f16940b = n74.m7678a(jSONObject.optString("access_token"));
            this.f16941c = Long.valueOf(jSONObject.optLong("expires_in", 0L));
            this.f16942d = n74.m7678a(jSONObject.optString("token_type"));
            this.f16943e = Long.valueOf(System.currentTimeMillis());
            return this;
        } catch (NullPointerException | JSONException e) {
            throw tx3.m10173K(e, "ue5", str);
        }
    }

    public final boolean zzg() {
        return System.currentTimeMillis() + 300000 < (this.f16941c.longValue() * 1000) + this.f16943e.longValue();
    }

    public ue5(String str, String str2, Long l, String str3, Long l2) {
        this.f16939a = str;
        this.f16940b = str2;
        this.f16941c = l;
        this.f16942d = str3;
        this.f16943e = l2;
    }

    public ue5() {
        this.f16943e = Long.valueOf(System.currentTimeMillis());
    }
}
