package p000;

import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import io.ktor.sse.ServerSentEventKt;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lm5 {

    /* JADX INFO: renamed from: a */
    public static final HashMap f10089a;

    static {
        HashMap map = new HashMap();
        f10089a = map;
        map.put("auth/invalid-provider-id", "INVALID_PROVIDER_ID");
        map.put("auth/invalid-cert-hash", "INVALID_CERT_HASH");
        map.put("auth/network-request-failed", "WEB_NETWORK_REQUEST_FAILED");
        map.put("auth/web-storage-unsupported", "WEB_STORAGE_UNSUPPORTED");
        map.put("auth/operation-not-allowed", "OPERATION_NOT_ALLOWED");
    }

    /* JADX INFO: renamed from: a */
    public static Status m7282a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("code");
            String string2 = jSONObject.getString("message");
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                HashMap map = f10089a;
                if (map.containsKey(string)) {
                    return g36.m4036w(((String) map.get(string)) + ServerSentEventKt.COLON + string2);
                }
            }
            return g36.m4036w("WEB_INTERNAL_ERROR:" + str);
        } catch (JSONException e) {
            return g36.m4036w("WEB_INTERNAL_ERROR:" + str + "[ " + e.getLocalizedMessage() + " ]");
        }
    }
}
