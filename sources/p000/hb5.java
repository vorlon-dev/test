package p000;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class hb5 implements us3 {
    public static final Parcelable.Creator<hb5> CREATOR = new p55(24);

    /* JADX INFO: renamed from: a */
    public final long f6492a;

    /* JADX INFO: renamed from: b */
    public final long f6493b;

    public hb5(long j, long j2) {
        this.f6492a = j;
        this.f6493b = j2;
    }

    /* JADX INFO: renamed from: a */
    public static hb5 m4470a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return new hb5(jSONObject.getLong("lastSignInTimestamp"), jSONObject.getLong("creationTimestamp"));
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 8);
        parcel.writeLong(this.f6492a);
        u30.m10303u0(parcel, 2, 8);
        parcel.writeLong(this.f6493b);
        u30.m10313z0(parcel, iM10305v0);
    }
}
