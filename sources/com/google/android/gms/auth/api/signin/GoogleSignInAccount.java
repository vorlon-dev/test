package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import io.flutter.plugins.firebase.auth.Constants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC1554i2;
import p000.d65;
import p000.lh0;
import p000.u30;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class GoogleSignInAccount extends AbstractC1554i2 implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new d65(19);

    /* JADX INFO: renamed from: A */
    public final HashSet f2376A = new HashSet();

    /* JADX INFO: renamed from: a */
    public final String f2377a;

    /* JADX INFO: renamed from: b */
    public final String f2378b;

    /* JADX INFO: renamed from: c */
    public final String f2379c;

    /* JADX INFO: renamed from: d */
    public final String f2380d;

    /* JADX INFO: renamed from: e */
    public final Uri f2381e;

    /* JADX INFO: renamed from: f */
    public String f2382f;

    /* JADX INFO: renamed from: v */
    public final long f2383v;

    /* JADX INFO: renamed from: w */
    public final String f2384w;

    /* JADX INFO: renamed from: x */
    public final List f2385x;

    /* JADX INFO: renamed from: y */
    public final String f2386y;

    /* JADX INFO: renamed from: z */
    public final String f2387z;

    public GoogleSignInAccount(String str, String str2, String str3, String str4, Uri uri, String str5, long j, String str6, ArrayList arrayList, String str7, String str8) {
        this.f2377a = str;
        this.f2378b = str2;
        this.f2379c = str3;
        this.f2380d = str4;
        this.f2381e = uri;
        this.f2382f = str5;
        this.f2383v = j;
        this.f2384w = str6;
        this.f2385x = arrayList;
        this.f2386y = str7;
        this.f2387z = str8;
    }

    /* JADX INFO: renamed from: i */
    public static GoogleSignInAccount m2029i(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            hashSet.add(new Scope(1, jSONArray.getString(i)));
        }
        String strOptString2 = jSONObject.optString(TtmlNode.ATTR_ID);
        String strOptString3 = jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null;
        String strOptString4 = jSONObject.has(Constants.EMAIL) ? jSONObject.optString(Constants.EMAIL) : null;
        String strOptString5 = jSONObject.has("displayName") ? jSONObject.optString("displayName") : null;
        String strOptString6 = jSONObject.has("givenName") ? jSONObject.optString("givenName") : null;
        String strOptString7 = jSONObject.has("familyName") ? jSONObject.optString("familyName") : null;
        String string = jSONObject.getString("obfuscatedIdentifier");
        lh0.m7225h(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(strOptString2, strOptString3, strOptString4, strOptString5, uri, null, j, string, new ArrayList(hashSet), strOptString6, strOptString7);
        googleSignInAccount.f2382f = jSONObject.has(Constants.SERVER_AUTH_CODE) ? jSONObject.optString(Constants.SERVER_AUTH_CODE) : null;
        return googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        if (!googleSignInAccount.f2384w.equals(this.f2384w)) {
            return false;
        }
        HashSet hashSet = new HashSet(googleSignInAccount.f2385x);
        hashSet.addAll(googleSignInAccount.f2376A);
        HashSet hashSet2 = new HashSet(this.f2385x);
        hashSet2.addAll(this.f2376A);
        return hashSet.equals(hashSet2);
    }

    public final int hashCode() {
        int iHashCode = this.f2384w.hashCode() + 527;
        HashSet hashSet = new HashSet(this.f2385x);
        hashSet.addAll(this.f2376A);
        return (iHashCode * 31) + hashSet.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 2, this.f2377a);
        u30.m10277f0(parcel, 3, this.f2378b);
        u30.m10277f0(parcel, 4, this.f2379c);
        u30.m10277f0(parcel, 5, this.f2380d);
        u30.m10275e0(parcel, 6, this.f2381e, i);
        u30.m10277f0(parcel, 7, this.f2382f);
        u30.m10303u0(parcel, 8, 8);
        parcel.writeLong(this.f2383v);
        u30.m10277f0(parcel, 9, this.f2384w);
        u30.m10283i0(parcel, this.f2385x, 10);
        u30.m10277f0(parcel, 11, this.f2386y);
        u30.m10277f0(parcel, 12, this.f2387z);
        u30.m10313z0(parcel, iM10305v0);
    }
}
