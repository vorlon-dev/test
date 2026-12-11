package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class oi5 extends AbstractC1554i2 {
    public static final Parcelable.Creator<oi5> CREATOR = new wg5(4);

    /* JADX INFO: renamed from: a */
    public final String f11850a;

    /* JADX INFO: renamed from: b */
    public final String f11851b;

    /* JADX INFO: renamed from: c */
    public final String f11852c;

    public oi5(String str, String str2, String str3) {
        this.f11850a = str;
        this.f11851b = str2;
        this.f11852c = str3;
    }

    /* JADX INFO: renamed from: i */
    public static final oi5 m8147i(JSONObject jSONObject) {
        return new oi5(jSONObject.getString("credentialId"), jSONObject.getString("name"), jSONObject.getString("displayName"));
    }

    /* JADX INFO: renamed from: j */
    public static dj5 m8148j(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            zf5 zf5Var = id5.f7147d;
            return dj5.f3742v;
        }
        zf5 zf5Var2 = id5.f7147d;
        Object[] objArrCopyOf = new Object[4];
        int i = 0;
        int i2 = 0;
        boolean z = false;
        while (i < jSONArray.length()) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            oi5 oi5Var = new oi5(jSONObject.getString("credentialId"), jSONObject.getString("name"), jSONObject.getString("displayName"));
            int iM9963G = t93.m9963G(objArrCopyOf.length, i2 + 1);
            if (iM9963G > objArrCopyOf.length || z) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM9963G);
                z = false;
            }
            objArrCopyOf[i2] = oi5Var;
            i++;
            i2++;
        }
        return i2 == 0 ? dj5.f3742v : new dj5(i2, objArrCopyOf);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 1, this.f11850a);
        u30.m10277f0(parcel, 2, this.f11851b);
        u30.m10277f0(parcel, 3, this.f11852c);
        u30.m10313z0(parcel, iM10305v0);
    }
}
