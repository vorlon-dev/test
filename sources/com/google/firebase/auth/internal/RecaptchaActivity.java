package com.google.firebase.auth.internal;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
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
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import p000.ab5;
import p000.g36;
import p000.jd1;
import p000.jg1;
import p000.km5;
import p000.lh0;
import p000.lm5;
import p000.pd6;
import p000.q65;
import p000.rl5;
import p000.se3;
import p000.u30;
import p000.uh3;
import p000.vc4;
import p000.w92;
import p000.wx4;
import p000.xa5;
import p000.xc5;
import p000.xh2;
import p000.y61;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class RecaptchaActivity extends y61 implements ab5 {

    /* JADX INFO: renamed from: b */
    public static long f2684b;

    /* JADX INFO: renamed from: c */
    public static final km5 f2685c = km5.f9352c;

    /* JADX INFO: renamed from: a */
    public boolean f2686a = false;

    @Override // p000.ab5
    /* JADX INFO: renamed from: a */
    public final void mo312a(Status status) {
        if (status == null) {
            m2241k();
        } else {
            m2240j(status);
        }
    }

    @Override // p000.ab5
    /* JADX INFO: renamed from: b */
    public final Uri.Builder mo313b(Intent intent, String str, String str2) {
        return m2239i(new Uri.Builder().scheme(ProxyConfig.MATCH_HTTPS).appendPath("__").appendPath("auth").appendPath("handler"), intent, str, str2);
    }

    @Override // p000.ab5
    /* JADX INFO: renamed from: c */
    public final HttpURLConnection mo314c(URL url) {
        try {
            synchronized (rl5.class) {
            }
            return (HttpURLConnection) url.openConnection();
        } catch (IOException unused) {
            ab5.f190m.m11951c("Error generating connection", new Object[0]);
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
        wx4 wx4Var = new wx4(20, false);
        wx4Var.f18595b = this;
        wx4Var.f18596c = str;
        taskForResult.addOnCompleteListener(wx4Var);
    }

    /* JADX INFO: renamed from: i */
    public final Uri.Builder m2239i(Uri.Builder builder, Intent intent, String str, String str2) {
        String stringExtra = intent.getStringExtra("com.google.firebase.auth.KEY_API_KEY");
        String string = UUID.randomUUID().toString();
        String stringExtra2 = intent.getStringExtra("com.google.firebase.auth.internal.CLIENT_VERSION");
        String stringExtra3 = intent.getStringExtra("com.google.firebase.auth.internal.FIREBASE_APP_NAME");
        C0618a c0618aM2197f = C0618a.m2197f(stringExtra3);
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(c0618aM2197f);
        jg1 jg1Var = jg1.f8429w;
        Context applicationContext = getApplicationContext();
        synchronized (jg1Var) {
            lh0.m7225h(str);
            lh0.m7225h(string);
            SharedPreferences sharedPreferencesM6497j = jg1.m6497j(applicationContext, str);
            jg1.m6498k(sharedPreferencesM6497j);
            SharedPreferences.Editor editorEdit = sharedPreferencesM6497j.edit();
            editorEdit.putString("com.google.firebase.auth.internal.EVENT_ID." + string + ".OPERATION", "com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
            editorEdit.putString("com.google.firebase.auth.internal.EVENT_ID." + string + ".FIREBASE_APP_NAME", stringExtra3);
            editorEdit.apply();
        }
        String strM9826s = se3.m9813q(getApplicationContext(), c0618aM2197f.m2203g()).m9826s();
        if (TextUtils.isEmpty(strM9826s)) {
            Log.e("RecaptchaActivity", "Could not generate an encryption key for reCAPTCHA - cancelling flow.");
            m2240j(g36.m4036w("Failed to generate/retrieve public encryption key for reCAPTCHA flow."));
            return null;
        }
        builder.appendQueryParameter("apiKey", stringExtra).appendQueryParameter("authType", "verifyApp").appendQueryParameter("apn", str).appendQueryParameter("hl", !TextUtils.isEmpty(firebaseAuth.m2219e()) ? firebaseAuth.m2219e() : u30.m10293n0()).appendQueryParameter("eventId", string).appendQueryParameter("v", "X" + stringExtra2).appendQueryParameter("eid", TtmlNode.TAG_P).appendQueryParameter(Constants.APP_NAME, stringExtra3).appendQueryParameter("sha1Cert", str2).appendQueryParameter("publicKey", strM9826s);
        return builder;
    }

    /* JADX INFO: renamed from: j */
    public final void m2240j(Status status) {
        f2684b = 0L;
        this.f2686a = false;
        Intent intent = new Intent();
        HashMap map = lm5.f10089a;
        Parcel parcelObtain = Parcel.obtain();
        status.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        intent.putExtra("com.google.firebase.auth.internal.STATUS", bArrMarshall);
        intent.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        w92.m10897b(this).m10903g(intent);
        f2685c.m6882a(this);
        finish();
    }

    /* JADX INFO: renamed from: k */
    public final void m2241k() {
        f2684b = 0L;
        this.f2686a = false;
        Intent intent = new Intent();
        intent.putExtra("com.google.firebase.auth.internal.EXTRA_CANCELED", true);
        intent.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        w92.m10897b(this).m10903g(intent);
        f2685c.m6882a(this);
        finish();
    }

    @Override // p000.y61, p000.d50, p000.c50, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String action = getIntent().getAction();
        if (!"com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA".equals(action) && !"android.intent.action.VIEW".equals(action)) {
            Log.e("RecaptchaActivity", "Could not do operation - unknown action: " + action);
            m2241k();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f2684b < 30000) {
            Log.e("RecaptchaActivity", "Could not start operation - already in progress");
            return;
        }
        f2684b = jCurrentTimeMillis;
        if (bundle != null) {
            this.f2686a = bundle.getBoolean("com.google.firebase.auth.internal.KEY_ALREADY_STARTED_RECAPTCHA_FLOW");
        }
    }

    @Override // p000.d50, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // p000.y61, android.app.Activity
    public final void onResume() {
        RecaptchaActivity recaptchaActivity;
        String str;
        super.onResume();
        if (!"android.intent.action.VIEW".equals(getIntent().getAction())) {
            if (this.f2686a) {
                m2241k();
                return;
            }
            Intent intent = getIntent();
            String packageName = getPackageName();
            try {
                String lowerCase = pd6.m8866g(q65.m9088p(this, packageName)).toLowerCase(Locale.US);
                C0618a c0618aM2197f = C0618a.m2197f(intent.getStringExtra("com.google.firebase.auth.internal.FIREBASE_APP_NAME"));
                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(c0618aM2197f);
                if (xc5.m11257c(c0618aM2197f)) {
                    recaptchaActivity = this;
                    c0618aM2197f.m2200a();
                    recaptchaActivity.mo315d(recaptchaActivity.m2239i(Uri.parse(xc5.m11256b(c0618aM2197f.f2643c.f18660a)).buildUpon(), recaptchaActivity.getIntent(), packageName, lowerCase).build(), packageName, firebaseAuth.f2676v);
                } else {
                    recaptchaActivity = this;
                    new xa5(packageName, lowerCase, intent, c0618aM2197f, recaptchaActivity).executeOnExecutor(firebaseAuth.f2678x, new Void[0]);
                }
            } catch (PackageManager.NameNotFoundException e) {
                recaptchaActivity = this;
                Log.e("RecaptchaActivity", "Could not get package signature: " + packageName + ServerSentEventKt.SPACE + String.valueOf(e));
                recaptchaActivity.m2241k();
            }
            recaptchaActivity.f2686a = true;
            return;
        }
        Intent intent2 = getIntent();
        if (intent2.hasExtra("firebaseError")) {
            m2240j(lm5.m7282a(intent2.getStringExtra("firebaseError")));
            return;
        }
        if (!intent2.hasExtra("link") || !intent2.hasExtra("eventId")) {
            m2241k();
            return;
        }
        String stringExtra = intent2.getStringExtra("link");
        jg1 jg1Var = jg1.f8429w;
        Context applicationContext = getApplicationContext();
        String packageName2 = getPackageName();
        String stringExtra2 = intent2.getStringExtra("eventId");
        synchronized (jg1Var) {
            lh0.m7225h(packageName2);
            lh0.m7225h(stringExtra2);
            SharedPreferences sharedPreferencesM6497j = jg1.m6497j(applicationContext, packageName2);
            String str2 = "com.google.firebase.auth.internal.EVENT_ID." + stringExtra2 + ".OPERATION";
            str = null;
            String string = sharedPreferencesM6497j.getString(str2, null);
            String str3 = "com.google.firebase.auth.internal.EVENT_ID." + stringExtra2 + ".FIREBASE_APP_NAME";
            String string2 = sharedPreferencesM6497j.getString(str3, null);
            SharedPreferences.Editor editorEdit = sharedPreferencesM6497j.edit();
            editorEdit.remove(str2);
            editorEdit.remove(str3);
            editorEdit.apply();
            if (!TextUtils.isEmpty(string)) {
                str = string2;
            }
        }
        if (TextUtils.isEmpty(str)) {
            Log.e("RecaptchaActivity", "Failed to find registration for this event - failing to prevent session injection.");
            m2240j(g36.m4036w("Failed to find registration for this reCAPTCHA event"));
        }
        if (intent2.getBooleanExtra("encryptionEnabled", true)) {
            stringExtra = se3.m9813q(getApplicationContext(), C0618a.m2197f(str).m2203g()).m9827t(stringExtra);
        }
        String queryParameter = Uri.parse(stringExtra).getQueryParameter("recaptchaToken");
        f2684b = 0L;
        this.f2686a = false;
        Intent intent3 = new Intent();
        intent3.putExtra("com.google.firebase.auth.internal.RECAPTCHA_TOKEN", queryParameter);
        intent3.putExtra("com.google.firebase.auth.internal.OPERATION", "com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
        intent3.setAction("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        if (w92.m10897b(this).m10903g(intent3)) {
            f2685c.m6882a(this);
        } else {
            SharedPreferences.Editor editorEdit2 = getApplicationContext().getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
            editorEdit2.putString("recaptchaToken", queryParameter);
            editorEdit2.putString("operation", "com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA");
            editorEdit2.putLong(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, System.currentTimeMillis());
            editorEdit2.commit();
        }
        finish();
    }

    @Override // p000.d50, p000.c50, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("com.google.firebase.auth.internal.KEY_ALREADY_STARTED_RECAPTCHA_FLOW", this.f2686a);
    }

    @Override // p000.ab5
    public final String zza(String str) {
        String strM6429g0 = jd1.m6429g0("firebear.identityToolkit");
        if (TextUtils.isEmpty(strM6429g0)) {
            return xc5.m11258d(str);
        }
        vc4.m10669v("Found hermetic configuration for identityToolkit URL: ", strM6429g0, "RecaptchaActivity");
        return strM6429g0;
    }
}
