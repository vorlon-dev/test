package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import io.flutter.plugins.firebase.auth.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC1554i2;
import p000.InterfaceC2596o9;
import p000.d65;
import p000.h15;
import p000.qe1;
import p000.u30;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class GoogleSignInOptions extends AbstractC1554i2 implements InterfaceC2596o9, ReflectedParcelable {

    /* JADX INFO: renamed from: A */
    public static final Scope f2388A;

    /* JADX INFO: renamed from: B */
    public static final Scope f2389B;

    /* JADX INFO: renamed from: C */
    public static final Scope f2390C;
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;

    /* JADX INFO: renamed from: D */
    public static final h15 f2391D;

    /* JADX INFO: renamed from: z */
    public static final GoogleSignInOptions f2392z;

    /* JADX INFO: renamed from: a */
    public final int f2393a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f2394b;

    /* JADX INFO: renamed from: c */
    public final Account f2395c;

    /* JADX INFO: renamed from: d */
    public final boolean f2396d;

    /* JADX INFO: renamed from: e */
    public final boolean f2397e;

    /* JADX INFO: renamed from: f */
    public final boolean f2398f;

    /* JADX INFO: renamed from: v */
    public final String f2399v;

    /* JADX INFO: renamed from: w */
    public final String f2400w;

    /* JADX INFO: renamed from: x */
    public final ArrayList f2401x;

    /* JADX INFO: renamed from: y */
    public final String f2402y;

    static {
        Scope scope = new Scope(1, "profile");
        new Scope(1, Constants.EMAIL);
        Scope scope2 = new Scope(1, "openid");
        f2388A = scope2;
        Scope scope3 = new Scope(1, "https://www.googleapis.com/auth/games_lite");
        f2389B = scope3;
        f2390C = new Scope(1, "https://www.googleapis.com/auth/games");
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        hashSet.add(scope2);
        hashSet.add(scope);
        if (hashSet.contains(f2390C)) {
            Scope scope4 = f2389B;
            if (hashSet.contains(scope4)) {
                hashSet.remove(scope4);
            }
        }
        f2392z = new GoogleSignInOptions(3, new ArrayList(hashSet), null, false, false, false, null, null, map, null);
        HashSet hashSet2 = new HashSet();
        HashMap map2 = new HashMap();
        hashSet2.add(scope3);
        hashSet2.addAll(Arrays.asList(new Scope[0]));
        if (hashSet2.contains(f2390C)) {
            Scope scope5 = f2389B;
            if (hashSet2.contains(scope5)) {
                hashSet2.remove(scope5);
            }
        }
        new GoogleSignInOptions(3, new ArrayList(hashSet2), null, false, false, false, null, null, map2, null);
        CREATOR = new d65(21);
        f2391D = new h15(2);
    }

    public GoogleSignInOptions(int i, ArrayList arrayList, Account account, boolean z, boolean z2, boolean z3, String str, String str2, HashMap map, String str3) {
        this.f2393a = i;
        this.f2394b = arrayList;
        this.f2395c = account;
        this.f2396d = z;
        this.f2397e = z2;
        this.f2398f = z3;
        this.f2399v = str;
        this.f2400w = str2;
        this.f2401x = new ArrayList(map.values());
        this.f2402y = str3;
    }

    /* JADX INFO: renamed from: i */
    public static GoogleSignInOptions m2030i(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            hashSet.add(new Scope(1, jSONArray.getString(i)));
        }
        String strOptString = jSONObject.has("accountName") ? jSONObject.optString("accountName") : null;
        return new GoogleSignInOptions(3, new ArrayList(hashSet), !TextUtils.isEmpty(strOptString) ? new Account(strOptString, "com.google") : null, jSONObject.getBoolean("idTokenRequested"), jSONObject.getBoolean("serverAuthRequested"), jSONObject.getBoolean("forceCodeForRefreshToken"), jSONObject.has("serverClientId") ? jSONObject.optString("serverClientId") : null, jSONObject.has("hostedDomain") ? jSONObject.optString("hostedDomain") : null, new HashMap(), null);
    }

    /* JADX INFO: renamed from: j */
    public static HashMap m2031j(ArrayList arrayList) {
        HashMap map = new HashMap();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                qe1 qe1Var = (qe1) it.next();
                map.put(Integer.valueOf(qe1Var.f14114b), qe1Var);
            }
        }
        return map;
    }

    public final boolean equals(Object obj) {
        String str = this.f2399v;
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            ArrayList arrayList = googleSignInOptions.f2394b;
            String str2 = googleSignInOptions.f2399v;
            if (this.f2401x.isEmpty() && googleSignInOptions.f2401x.isEmpty()) {
                ArrayList arrayList2 = this.f2394b;
                if (arrayList2.size() == new ArrayList(arrayList).size() && arrayList2.containsAll(new ArrayList(arrayList))) {
                    Account account = this.f2395c;
                    Account account2 = googleSignInOptions.f2395c;
                    if (account == null) {
                        if (account2 != null) {
                            return false;
                        }
                    } else if (!account.equals(account2)) {
                        return false;
                    }
                    if (TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            return false;
                        }
                    } else if (!str.equals(str2)) {
                        return false;
                    }
                    return this.f2398f == googleSignInOptions.f2398f && this.f2396d == googleSignInOptions.f2396d && this.f2397e == googleSignInOptions.f2397e && TextUtils.equals(this.f2402y, googleSignInOptions.f2402y);
                }
                return false;
            }
            return false;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public final int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f2394b;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(((Scope) arrayList2.get(i)).f2418b);
        }
        Collections.sort(arrayList);
        int iHashCode = (arrayList.hashCode() + (1 * 31)) * 31;
        Account account = this.f2395c;
        int iHashCode2 = (iHashCode + (account == null ? 0 : account.hashCode())) * 31;
        String str = this.f2399v;
        int iHashCode3 = (((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + (this.f2398f ? 1 : 0)) * 31) + (this.f2396d ? 1 : 0)) * 31) + (this.f2397e ? 1 : 0)) * 31;
        String str2 = this.f2402y;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(this.f2393a);
        u30.m10283i0(parcel, new ArrayList(this.f2394b), 2);
        u30.m10275e0(parcel, 3, this.f2395c, i);
        u30.m10303u0(parcel, 4, 4);
        parcel.writeInt(this.f2396d ? 1 : 0);
        u30.m10303u0(parcel, 5, 4);
        parcel.writeInt(this.f2397e ? 1 : 0);
        u30.m10303u0(parcel, 6, 4);
        parcel.writeInt(this.f2398f ? 1 : 0);
        u30.m10277f0(parcel, 7, this.f2399v);
        u30.m10277f0(parcel, 8, this.f2400w);
        u30.m10283i0(parcel, this.f2401x, 9);
        u30.m10277f0(parcel, 10, this.f2402y);
        u30.m10313z0(parcel, iM10305v0);
    }
}
