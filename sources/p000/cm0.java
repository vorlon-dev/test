package p000;

import android.content.Context;
import android.util.Log;
import io.flutter.plugins.firebase.auth.Constants;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class cm0 implements mb5 {

    /* JADX INFO: renamed from: a */
    public String f2356a;

    /* JADX INFO: renamed from: b */
    public String f2357b;

    public cm0(bm0 bm0Var) {
        Context context = (Context) bm0Var.f1636b;
        int iM10244A = u30.m10244A(context, "com.google.firebase.crashlytics.unity_version", "string");
        if (iM10244A != 0) {
            this.f2356a = "Unity";
            String string = context.getResources().getString(iM10244A);
            this.f2357b = string;
            String strM7632h = n32.m7632h("Unity Editor version is: ", string);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", strM7632h, null);
                return;
            }
            return;
        }
        if (context.getAssets() != null) {
            try {
                InputStream inputStreamOpen = context.getAssets().open("flutter_assets/NOTICES.Z");
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                this.f2356a = "Flutter";
                this.f2357b = null;
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Development platform is: Flutter", null);
                    return;
                }
                return;
            } catch (IOException unused) {
            }
        }
        this.f2356a = null;
        this.f2357b = null;
    }

    @Override // p000.mb5
    /* JADX INFO: renamed from: zza */
    public String mo12156zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Constants.TOKEN, this.f2356a);
        jSONObject.put("returnSecureToken", true);
        String str = this.f2357b;
        if (str != null) {
            jSONObject.put("tenantId", str);
        }
        return jSONObject.toString();
    }
}
