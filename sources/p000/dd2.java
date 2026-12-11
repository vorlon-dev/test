package p000;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class dd2 {
    public static final C1311a Companion = new C1311a(null);

    /* JADX INFO: renamed from: a */
    public final Context f3599a;

    public dd2(Context context) {
        this.f3599a = context;
    }

    /* JADX INFO: renamed from: a */
    public final SharedPreferences m3050a() {
        Context context = this.f3599a;
        if (context != null) {
            return context.getSharedPreferences("OneSignal", 0);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final JSONObject m3051b() {
        try {
            SharedPreferences sharedPreferencesM3050a = m3050a();
            String string = sharedPreferencesM3050a != null ? sharedPreferencesM3050a.getString("MODEL_STORE_config", null) : null;
            if (string != null && string.length() > 0) {
                JSONArray jSONArray = new JSONArray(string);
                if (jSONArray.length() > 0) {
                    return jSONArray.getJSONObject(0);
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final String m3052c(JSONObject jSONObject) {
        String string;
        try {
            SharedPreferences sharedPreferencesM3050a = m3050a();
            if (sharedPreferencesM3050a == null || (string = sharedPreferencesM3050a.getString("GT_APP_ID", null)) == null || string.length() <= 0) {
                string = null;
            }
        } catch (Exception unused) {
        }
        if (string != null) {
            return string;
        }
        if (this.f3599a == null) {
            return "e1100000-0000-4000-a000-000000000004";
        }
        try {
            SharedPreferences sharedPreferencesM3050a2 = m3050a();
            String string2 = sharedPreferencesM3050a2 != null ? sharedPreferencesM3050a2.getString("MODEL_STORE_config", null) : null;
            if (string2 != null && string2.length() > 0 && new JSONArray(string2).length() == 0) {
                return "e1100000-0000-4000-a000-000000000003";
            }
        } catch (Exception unused2) {
        }
        if (jSONObject == null) {
            return "e1100000-0000-4000-a000-000000000002";
        }
        return !jSONObject.has("appId") ? "e1100000-0000-4000-a000-000000000001" : "e1100000-0000-4000-a000-000000000000";
    }

    /* JADX INFO: renamed from: dd2$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1311a {
        public /* synthetic */ C1311a(si0 si0Var) {
            this();
        }

        private C1311a() {
        }
    }
}
