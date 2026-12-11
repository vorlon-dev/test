package p000;

import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xv2 {

    /* JADX INFO: renamed from: a */
    public static final xv2 f19215a = new xv2();

    private xv2() {
    }

    /* JADX INFO: renamed from: a */
    public static String m11415a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return m11416b(jSONObject.optString("custom", null));
    }

    /* JADX INFO: renamed from: b */
    public static String m11416b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has(CmcdData.OBJECT_TYPE_INIT_SEGMENT)) {
                return jSONObject.optString(CmcdData.OBJECT_TYPE_INIT_SEGMENT, null);
            }
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, "Not a OneSignal formatted JSON string. No 'i' field in custom.", null);
            return null;
        } catch (JSONException unused) {
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, "Not a OneSignal formatted JSON String, error parsing string as JSON.", null);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m11417c(Bundle bundle) {
        String strM11416b = null;
        if (bundle != null && !bundle.isEmpty()) {
            String string = bundle.getString("custom", null);
            if (string != null) {
                strM11416b = m11416b(string);
            } else {
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.DEBUG, "Not a OneSignal formatted Bundle. No 'custom' field in the bundle.", null);
            }
        }
        return strM11416b != null;
    }
}
