package p000;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ls1 extends JSONObject {
    public ls1(String str, qs1 qs1Var, String str2, String str3, String str4, boolean z) throws JSONException {
        put("app_id", str);
        put("device_type", ((jm0) qs1Var.f14370b).m6544a().m10694a());
        put("player_id", str2);
        put("click_id", str3);
        put("variant_id", str4);
        if (z) {
            put("first_click", true);
        }
    }
}
