package p000;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ns1 extends JSONObject {
    public ns1(String str, String str2, String str3, qs1 qs1Var) throws JSONException {
        put("app_id", str);
        put("player_id", str2);
        put("variant_id", str3);
        put("device_type", ((jm0) qs1Var.f14370b).m6544a().m10694a());
        put("first_impression", true);
    }
}
