package p000;

import android.text.TextUtils;
import android.util.Log;
import java.text.ParseException;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class cf5 {

    /* JADX INFO: renamed from: a */
    public final String f2229a;

    /* JADX INFO: renamed from: b */
    public final String f2230b;

    /* JADX INFO: renamed from: c */
    public final String f2231c;

    /* JADX INFO: renamed from: d */
    public final long f2232d;

    /* JADX INFO: renamed from: e */
    public final jg5 f2233e;

    public cf5(String str, String str2, String str3, long j, jg5 jg5Var) {
        if (!TextUtils.isEmpty(str) && jg5Var != null) {
            Log.e("MfaInfo", "Cannot have both MFA phone_info and totp_info");
            C0522cg.m1952l("Cannot have both MFA phone_info and totp_info");
            throw null;
        }
        this.f2229a = str;
        lh0.m7225h(str2);
        this.f2230b = str2;
        this.f2231c = str3;
        this.f2232d = j;
        this.f2233e = jg5Var;
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m1942a(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(m1943b(jSONArray.getJSONObject(i)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static cf5 m1943b(JSONObject jSONObject) {
        long jM6523w;
        String strM7678a = n74.m7678a(jSONObject.optString("phoneInfo"));
        String strM7678a2 = n74.m7678a(jSONObject.optString("mfaEnrollmentId"));
        String strM7678a3 = n74.m7678a(jSONObject.optString("displayName"));
        String strOptString = jSONObject.optString("enrolledAt", "");
        try {
            ji5 ji5VarM11024a = wi5.m11024a(strOptString);
            wi5.m11025b(ji5VarM11024a);
            jM6523w = ji5VarM11024a.m6523w();
        } catch (ParseException e) {
            Log.w("MfaInfo", "Could not parse timestamp as ISOString. Invalid ISOString \"" + strOptString + "\"", e);
            jM6523w = 0;
        }
        cf5 cf5Var = new cf5(strM7678a, strM7678a2, strM7678a3, jM6523w, jSONObject.opt("totpInfo") != null ? new jg5() : null);
        jSONObject.optString("unobfuscatedPhoneInfo");
        return cf5Var;
    }
}
