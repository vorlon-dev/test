package p000;

import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import io.flutter.plugins.firebase.auth.Constants;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class q64 {

    /* JADX INFO: renamed from: c */
    public static final ReentrantLock f13899c = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public static q64 f13900d;

    /* JADX INFO: renamed from: a */
    public final ReentrantLock f13901a = new ReentrantLock();

    /* JADX INFO: renamed from: b */
    public final SharedPreferences f13902b;

    public q64(Context context) {
        this.f13902b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    /* JADX INFO: renamed from: a */
    public static q64 m9055a(Context context) {
        lh0.m7228k(context);
        ReentrantLock reentrantLock = f13899c;
        reentrantLock.lock();
        try {
            if (f13900d == null) {
                f13900d = new q64(context.getApplicationContext());
            }
            return f13900d;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: f */
    public static final String m9056f(String str, String str2) {
        return n32.m7636l(new StringBuilder(str.length() + 1 + String.valueOf(str2).length()), str, ServerSentEventKt.COLON, str2);
    }

    /* JADX INFO: renamed from: b */
    public final GoogleSignInAccount m9057b() {
        String strM9060e;
        String strM9060e2 = m9060e("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(strM9060e2) && (strM9060e = m9060e(m9056f("googleSignInAccount", strM9060e2))) != null) {
            try {
                return GoogleSignInAccount.m2029i(strM9060e);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m9058c(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        lh0.m7228k(googleSignInAccount);
        lh0.m7228k(googleSignInOptions);
        String str = googleSignInAccount.f2384w;
        m9059d("defaultGoogleSignInAccount", str);
        String strM9056f = m9056f("googleSignInAccount", str);
        JSONObject jSONObject = new JSONObject();
        try {
            String str2 = googleSignInAccount.f2377a;
            if (str2 != null) {
                jSONObject.put(TtmlNode.ATTR_ID, str2);
            }
            String str3 = googleSignInAccount.f2378b;
            if (str3 != null) {
                jSONObject.put("tokenId", str3);
            }
            String str4 = googleSignInAccount.f2379c;
            if (str4 != null) {
                jSONObject.put(Constants.EMAIL, str4);
            }
            String str5 = googleSignInAccount.f2380d;
            if (str5 != null) {
                jSONObject.put("displayName", str5);
            }
            String str6 = googleSignInAccount.f2386y;
            if (str6 != null) {
                jSONObject.put("givenName", str6);
            }
            String str7 = googleSignInAccount.f2387z;
            if (str7 != null) {
                jSONObject.put("familyName", str7);
            }
            Uri uri = googleSignInAccount.f2381e;
            if (uri != null) {
                jSONObject.put("photoUrl", uri.toString());
            }
            String str8 = googleSignInAccount.f2382f;
            if (str8 != null) {
                jSONObject.put(Constants.SERVER_AUTH_CODE, str8);
            }
            jSONObject.put("expirationTime", googleSignInAccount.f2383v);
            jSONObject.put("obfuscatedIdentifier", str);
            JSONArray jSONArray = new JSONArray();
            List list = googleSignInAccount.f2385x;
            Scope[] scopeArr = (Scope[]) list.toArray(new Scope[list.size()]);
            Arrays.sort(scopeArr, h15.f6287b);
            for (Scope scope : scopeArr) {
                jSONArray.put(scope.f2418b);
            }
            jSONObject.put("grantedScopes", jSONArray);
            jSONObject.remove(Constants.SERVER_AUTH_CODE);
            m9059d(strM9056f, jSONObject.toString());
            String strM9056f2 = m9056f("googleSignInOptions", str);
            String str9 = googleSignInOptions.f2400w;
            String str10 = googleSignInOptions.f2399v;
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONArray jSONArray2 = new JSONArray();
                ArrayList arrayList = googleSignInOptions.f2394b;
                Collections.sort(arrayList, GoogleSignInOptions.f2391D);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    jSONArray2.put(((Scope) it.next()).f2418b);
                }
                jSONObject2.put("scopes", jSONArray2);
                Account account = googleSignInOptions.f2395c;
                if (account != null) {
                    jSONObject2.put("accountName", account.name);
                }
                jSONObject2.put("idTokenRequested", googleSignInOptions.f2396d);
                jSONObject2.put("forceCodeForRefreshToken", googleSignInOptions.f2398f);
                jSONObject2.put("serverAuthRequested", googleSignInOptions.f2397e);
                if (!TextUtils.isEmpty(str10)) {
                    jSONObject2.put("serverClientId", str10);
                }
                if (!TextUtils.isEmpty(str9)) {
                    jSONObject2.put("hostedDomain", str9);
                }
                m9059d(strM9056f2, jSONObject2.toString());
            } catch (JSONException e) {
                qg1.m9205m(e);
            }
        } catch (JSONException e2) {
            qg1.m9205m(e2);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m9059d(String str, String str2) {
        ReentrantLock reentrantLock = this.f13901a;
        reentrantLock.lock();
        try {
            this.f13902b.edit().putString(str, str2).apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: e */
    public final String m9060e(String str) {
        ReentrantLock reentrantLock = this.f13901a;
        reentrantLock.lock();
        try {
            return this.f13902b.getString(str, null);
        } finally {
            reentrantLock.unlock();
        }
    }
}
