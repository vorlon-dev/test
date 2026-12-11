package com.google.firebase.auth.internal;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;
import io.flutter.plugins.firebase.auth.Constants;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import p000.ab5;
import p000.g36;
import p000.jd1;
import p000.jg1;
import p000.km5;
import p000.lg5;
import p000.lh0;
import p000.lm5;
import p000.pd6;
import p000.q65;
import p000.rl5;
import p000.se3;
import p000.uh3;
import p000.vc4;
import p000.w92;
import p000.xa5;
import p000.xc5;
import p000.xh2;
import p000.xk5;
import p000.y61;
import p000.zd5;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class GenericIdpActivity extends y61 implements ab5 {

    /* JADX INFO: renamed from: b */
    public static long f2681b;

    /* JADX INFO: renamed from: c */
    public static final km5 f2682c = km5.f9352c;

    /* JADX INFO: renamed from: a */
    public boolean f2683a = false;

    @Override // p000.ab5
    /* JADX INFO: renamed from: a */
    public final void mo312a(Status status) {
        if (status == null) {
            m2238k();
        } else {
            m2237j(status);
        }
    }

    @Override // p000.ab5
    /* JADX INFO: renamed from: b */
    public final Uri.Builder mo313b(Intent intent, String str, String str2) {
        return m2236i(new Uri.Builder().scheme(ProxyConfig.MATCH_HTTPS).appendPath("__").appendPath("auth").appendPath("handler"), intent, str, str2);
    }

    @Override // p000.ab5
    /* JADX INFO: renamed from: c */
    public final HttpURLConnection mo314c(URL url) {
        try {
            synchronized (rl5.class) {
            }
            return (HttpURLConnection) url.openConnection();
        } catch (IOException unused) {
            Log.e("GenericIdpActivity", "Error generating URL connection");
            return null;
        }
    }

    @Override // p000.ab5
    /* JADX INFO: renamed from: d */
    public final void mo315d(Uri uri, String str, uh3 uh3Var) {
        if (uh3Var.get() != null) {
            xh2.m11303i();
            return;
        }
        Task taskForResult = Tasks.forResult(uri);
        se3 se3Var = new se3(20, false);
        se3Var.f15404b = this;
        se3Var.f15405c = str;
        taskForResult.addOnCompleteListener(se3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public final Uri.Builder m2236i(Uri.Builder builder, Intent intent, String str, String str2) {
        String string;
        Uri.Builder builder2;
        String strValueOf;
        String stringExtra = intent.getStringExtra("com.google.firebase.auth.KEY_API_KEY");
        String stringExtra2 = intent.getStringExtra("com.google.firebase.auth.KEY_PROVIDER_ID");
        String stringExtra3 = intent.getStringExtra("com.google.firebase.auth.KEY_TENANT_ID");
        String stringExtra4 = intent.getStringExtra("com.google.firebase.auth.KEY_FIREBASE_APP_NAME");
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("com.google.firebase.auth.KEY_PROVIDER_SCOPES");
        String strJoin = (stringArrayListExtra == null || stringArrayListExtra.isEmpty()) ? null : TextUtils.join(",", stringArrayListExtra);
        Bundle bundleExtra = intent.getBundleExtra("com.google.firebase.auth.KEY_PROVIDER_CUSTOM_PARAMS");
        if (bundleExtra == null) {
            string = null;
        } else {
            JSONObject jSONObject = new JSONObject();
            try {
                for (String str3 : bundleExtra.keySet()) {
                    String string2 = bundleExtra.getString(str3);
                    if (!TextUtils.isEmpty(string2)) {
                        jSONObject.put(str3, string2);
                    }
                }
            } catch (JSONException unused) {
                Log.e("GenericIdpActivity", "Unexpected JSON exception when serializing developer specified custom params");
            }
            string = jSONObject.toString();
        }
        String string3 = UUID.randomUUID().toString();
        try {
            String str4 = new String(MessageDigest.getInstance("SHA-256").digest(UUID.randomUUID().toString().getBytes()));
            int length = str4.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    builder2 = null;
                    strValueOf = str4;
                    break;
                }
                char cCharAt = str4.charAt(i);
                builder2 = null;
                if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    try {
                        char[] charArray = str4.toCharArray();
                        while (i < length) {
                            char c = charArray[i];
                            if (c >= 'A' && c <= 'Z') {
                                charArray[i] = (char) (c ^ ' ');
                            }
                            i++;
                        }
                        strValueOf = String.valueOf(charArray);
                        break;
                    } catch (NoSuchAlgorithmException unused2) {
                        ab5.f190m.m11951c("Failed to get SHA-256 MessageDigest", new Object[0]);
                        strValueOf = builder2;
                    }
                } else {
                    i++;
                }
            }
        } catch (NoSuchAlgorithmException unused3) {
            builder2 = null;
        }
        String action = intent.getAction();
        String stringExtra5 = intent.getStringExtra("com.google.firebase.auth.internal.CLIENT_VERSION");
        jg1 jg1Var = jg1.f8429w;
        Context applicationContext = getApplicationContext();
        String str5 = string;
        String str6 = strJoin;
        synchronized (jg1Var) {
            lh0.m7225h(str);
            lh0.m7225h(string3);
            lh0.m7225h(strValueOf);
            lh0.m7225h(stringExtra4);
            SharedPreferences sharedPreferencesM6497j = jg1.m6497j(applicationContext, str);
            jg1.m6498k(sharedPreferencesM6497j);
            SharedPreferences.Editor editorEdit = sharedPreferencesM6497j.edit();
            editorEdit.putString("com.google.firebase.auth.internal.EVENT_ID." + string3 + ".SESSION_ID", strValueOf);
            editorEdit.putString("com.google.firebase.auth.internal.EVENT_ID." + string3 + ".OPERATION", action);
            editorEdit.putString("com.google.firebase.auth.internal.EVENT_ID." + string3 + ".PROVIDER_ID", stringExtra2);
            editorEdit.putString("com.google.firebase.auth.internal.EVENT_ID." + string3 + ".FIREBASE_APP_NAME", stringExtra4);
            editorEdit.putString("com.google.firebase.auth.api.gms.config.tenant.id", stringExtra3);
            editorEdit.apply();
        }
        String strM9826s = se3.m9813q(getApplicationContext(), C0618a.m2197f(stringExtra4).m2203g()).m9826s();
        if (TextUtils.isEmpty(strM9826s)) {
            Log.e("GenericIdpActivity", "Could not generate an encryption key for Generic IDP - cancelling flow.");
            m2237j(g36.m4036w("Failed to generate/retrieve public encryption key for Generic IDP flow."));
            return builder2;
        }
        if (strValueOf == 0) {
            return builder2;
        }
        builder.appendQueryParameter("eid", TtmlNode.TAG_P).appendQueryParameter("v", "X" + stringExtra5).appendQueryParameter("authType", "signInWithRedirect").appendQueryParameter("apiKey", stringExtra).appendQueryParameter(Constants.PROVIDER_ID, stringExtra2).appendQueryParameter("sessionId", strValueOf).appendQueryParameter("eventId", string3).appendQueryParameter("apn", str).appendQueryParameter("sha1Cert", str2).appendQueryParameter("publicKey", strM9826s);
        if (!TextUtils.isEmpty(str6)) {
            builder.appendQueryParameter("scopes", str6);
        }
        if (!TextUtils.isEmpty(str5)) {
            builder.appendQueryParameter("customParameters", str5);
        }
        if (!TextUtils.isEmpty(stringExtra3)) {
            builder.appendQueryParameter("tid", stringExtra3);
        }
        return builder;
    }

    /* JADX INFO: renamed from: j */
    public final void m2237j(Status status) {
        f2681b = 0L;
        this.f2683a = false;
        Intent intent = new Intent();
        HashMap map = lm5.f10089a;
        Parcel parcelObtain = Parcel.obtain();
        status.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        intent.putExtra("com.google.firebase.auth.internal.STATUS", bArrMarshall);
        intent.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        if (w92.m10897b(this).m10903g(intent)) {
            f2682c.m6882a(this);
        } else {
            xk5.m11342a(getApplicationContext(), status);
        }
        finish();
    }

    /* JADX INFO: renamed from: k */
    public final void m2238k() {
        f2681b = 0L;
        this.f2683a = false;
        Intent intent = new Intent();
        intent.putExtra("com.google.firebase.auth.internal.EXTRA_CANCELED", true);
        intent.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        if (w92.m10897b(this).m10903g(intent)) {
            f2682c.m6882a(this);
        } else {
            xk5.m11342a(this, g36.m4036w("WEB_CONTEXT_CANCELED"));
        }
        finish();
    }

    @Override // p000.y61, p000.d50, p000.c50, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String action = getIntent().getAction();
        if (!"com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN".equals(action) && !"com.google.firebase.auth.internal.NONGMSCORE_LINK".equals(action) && !"com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE".equals(action) && !"android.intent.action.VIEW".equals(action)) {
            Log.e("GenericIdpActivity", "Could not do operation - unknown action: " + action);
            m2238k();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f2681b < 30000) {
            Log.e("GenericIdpActivity", "Could not start operation - already in progress");
            return;
        }
        f2681b = jCurrentTimeMillis;
        if (bundle != null) {
            this.f2683a = bundle.getBoolean("com.google.firebase.auth.internal.KEY_STARTED_SIGN_IN");
        }
    }

    @Override // p000.d50, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // p000.y61, android.app.Activity
    public final void onResume() {
        zd5 zd5Var;
        super.onResume();
        if (!"android.intent.action.VIEW".equals(getIntent().getAction())) {
            if (this.f2683a) {
                m2238k();
                return;
            }
            String packageName = getPackageName();
            try {
                String lowerCase = pd6.m8866g(q65.m9088p(this, packageName)).toLowerCase(Locale.US);
                C0618a c0618aM2197f = C0618a.m2197f(getIntent().getStringExtra("com.google.firebase.auth.KEY_FIREBASE_APP_NAME"));
                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(c0618aM2197f);
                if (xc5.m11257c(c0618aM2197f)) {
                    c0618aM2197f.m2200a();
                    mo315d(m2236i(Uri.parse(xc5.m11256b(c0618aM2197f.f2643c.f18660a)).buildUpon(), getIntent(), packageName, lowerCase).build(), packageName, firebaseAuth.f2676v);
                } else {
                    new xa5(packageName, lowerCase, getIntent(), c0618aM2197f, this).executeOnExecutor(firebaseAuth.f2678x, new Void[0]);
                }
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("GenericIdpActivity", "Could not get package signature: " + packageName + ServerSentEventKt.SPACE + String.valueOf(e));
                m2238k();
            }
            this.f2683a = true;
            return;
        }
        Intent intent = getIntent();
        if (intent.hasExtra("firebaseError")) {
            m2237j(lm5.m7282a(intent.getStringExtra("firebaseError")));
            return;
        }
        if (!intent.hasExtra("link") || !intent.hasExtra("eventId")) {
            m2238k();
            return;
        }
        String stringExtra = intent.getStringExtra("link");
        String stringExtra2 = intent.getStringExtra("eventId");
        String packageName2 = getPackageName();
        boolean booleanExtra = intent.getBooleanExtra("encryptionEnabled", true);
        synchronized (jg1.f8429w) {
            lh0.m7225h(packageName2);
            lh0.m7225h(stringExtra2);
            SharedPreferences sharedPreferencesM6497j = jg1.m6497j(this, packageName2);
            String str = "com.google.firebase.auth.internal.EVENT_ID." + stringExtra2 + ".SESSION_ID";
            String str2 = "com.google.firebase.auth.internal.EVENT_ID." + stringExtra2 + ".OPERATION";
            String str3 = "com.google.firebase.auth.internal.EVENT_ID." + stringExtra2 + ".PROVIDER_ID";
            String str4 = "com.google.firebase.auth.internal.EVENT_ID." + stringExtra2 + ".FIREBASE_APP_NAME";
            String string = sharedPreferencesM6497j.getString(str, null);
            String string2 = sharedPreferencesM6497j.getString(str2, null);
            String string3 = sharedPreferencesM6497j.getString(str3, null);
            String string4 = sharedPreferencesM6497j.getString("com.google.firebase.auth.api.gms.config.tenant.id", null);
            String string5 = sharedPreferencesM6497j.getString(str4, null);
            SharedPreferences.Editor editorEdit = sharedPreferencesM6497j.edit();
            editorEdit.remove(str);
            editorEdit.remove(str2);
            editorEdit.remove(str3);
            editorEdit.remove(str4);
            editorEdit.apply();
            zd5Var = (string == null || string2 == null || string3 == null) ? null : new zd5(string, string2, string3, string4, string5, 3);
        }
        if (zd5Var == null) {
            m2238k();
        }
        if (booleanExtra) {
            stringExtra = se3.m9813q(getApplicationContext(), C0618a.m2197f(zd5Var.f20454f).m2203g()).m9827t(stringExtra);
        }
        lg5 lg5Var = new lg5();
        lh0.m7228k(zd5Var);
        String str5 = zd5Var.f20450b;
        lh0.m7225h(str5);
        lg5Var.f9909A = str5;
        lh0.m7225h(stringExtra);
        lg5Var.f9910B = stringExtra;
        String str6 = zd5Var.f20452d;
        lh0.m7225h(str6);
        lg5Var.f9918e = str6;
        lg5Var.f9922x = true;
        lg5Var.f9920v = "providerId=".concat(str6);
        String str7 = zd5Var.f20453e;
        String str8 = zd5Var.f20451c;
        lg5Var.f9911C = str7;
        if (!"com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN".equals(str8) && !"com.google.firebase.auth.internal.NONGMSCORE_LINK".equals(str8) && !"com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE".equals(str8)) {
            Log.e("GenericIdpActivity", "unsupported operation: ".concat(str8));
            m2238k();
            return;
        }
        f2681b = 0L;
        this.f2683a = false;
        Intent intent2 = new Intent();
        Parcel parcelObtain = Parcel.obtain();
        lg5Var.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        intent2.putExtra("com.google.firebase.auth.internal.VERIFY_ASSERTION_REQUEST", bArrMarshall);
        intent2.putExtra("com.google.firebase.auth.internal.OPERATION", str8);
        intent2.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        if (w92.m10897b(this).m10903g(intent2)) {
            f2682c.m6882a(this);
        } else {
            SharedPreferences.Editor editorEdit2 = getApplicationContext().getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
            Parcel parcelObtain2 = Parcel.obtain();
            lg5Var.writeToParcel(parcelObtain2, 0);
            byte[] bArrMarshall2 = parcelObtain2.marshall();
            parcelObtain2.recycle();
            editorEdit2.putString("verifyAssertionRequest", bArrMarshall2 != null ? Base64.encodeToString(bArrMarshall2, 10) : null);
            editorEdit2.putString("operation", str8);
            editorEdit2.putString("tenantId", str7);
            editorEdit2.putLong(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, System.currentTimeMillis());
            editorEdit2.commit();
        }
        finish();
    }

    @Override // p000.d50, p000.c50, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("com.google.firebase.auth.internal.KEY_STARTED_SIGN_IN", this.f2683a);
    }

    @Override // p000.ab5
    public final String zza(String str) {
        String strM6429g0 = jd1.m6429g0("firebear.identityToolkit");
        if (TextUtils.isEmpty(strM6429g0)) {
            return xc5.m11258d(str);
        }
        vc4.m10669v("Found hermetic configuration for identityToolkit URL: ", strM6429g0, "GenericIdpActivity");
        return strM6429g0;
    }
}
