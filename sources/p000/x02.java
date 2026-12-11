package p000;

import androidx.media3.extractor.text.ttml.TtmlNode;
import io.flutter.plugins.firebase.auth.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class x02 {

    /* JADX INFO: renamed from: a */
    public static final x02 f18642a = new x02();

    private x02() {
    }

    /* JADX INFO: renamed from: a */
    public static md0 m11147a(JSONObject jSONObject) throws JSONException {
        Map linkedHashMap;
        LinkedHashMap linkedHashMap2;
        JSONObject jSONObjectM4188B;
        JSONObject jSONObjectM4188B2 = gk5.m4188B("identity", jSONObject);
        if (jSONObjectM4188B2 != null) {
            HashMap mapM4193G = gk5.m4193G(jSONObjectM4188B2);
            linkedHashMap = new LinkedHashMap(jh2.m6505K(mapM4193G.size()));
            for (Map.Entry entry : mapM4193G.entrySet()) {
                linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        } else {
            linkedHashMap = nr0.f11321a;
        }
        JSONObject jSONObjectM4188B3 = gk5.m4188B("properties", jSONObject);
        if (jSONObjectM4188B3 == null || (jSONObjectM4188B = gk5.m4188B("tags", jSONObjectM4188B3)) == null) {
            linkedHashMap2 = null;
        } else {
            HashMap mapM4193G2 = gk5.m4193G(jSONObjectM4188B);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(jh2.m6505K(mapM4193G2.size()));
            for (Map.Entry entry2 : mapM4193G2.entrySet()) {
                linkedHashMap3.put(entry2.getKey(), String.valueOf(entry2.getValue()));
            }
            linkedHashMap2 = linkedHashMap3;
        }
        zg3 zg3Var = new zg3(linkedHashMap2, jSONObjectM4188B3 != null ? gk5.m4190D("language", jSONObjectM4188B3) : null, jSONObjectM4188B3 != null ? gk5.m4190D("timezone_id", jSONObjectM4188B3) : null, jSONObjectM4188B3 != null ? gk5.m4190D("country", jSONObjectM4188B3) : null, jSONObjectM4188B3 != null ? gk5.m4222z("lat", jSONObjectM4188B3) : null, jSONObjectM4188B3 != null ? gk5.m4222z("long", jSONObjectM4188B3) : null);
        v02 v02Var = v02.f17391a;
        v02Var.getClass();
        ArrayList arrayList = new ArrayList();
        if (jSONObject.has("subscriptions")) {
            JSONArray jSONArray = jSONObject.getJSONArray("subscriptions");
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                jSONObject2.getClass();
                Object objInvoke = v02Var.invoke(jSONObject2);
                if (objInvoke != null) {
                    arrayList.add(objInvoke);
                }
            }
        }
        String strM4190D = gk5.m4190D("ryw_token", jSONObject);
        return new md0(linkedHashMap, zg3Var, arrayList, strM4190D != null ? new yr3(strM4190D, gk5.m4189C("ryw_delay", jSONObject)) : null);
    }

    /* JADX INFO: renamed from: b */
    public static JSONObject m11148b(zg3 zg3Var) throws JSONException {
        zg3Var.getClass();
        JSONObject jSONObject = new JSONObject();
        Map map = zg3Var.f20509a;
        if (map != null) {
            y02 y02Var = new y02(map);
            JSONObject jSONObject2 = new JSONObject();
            y02Var.invoke(jSONObject2);
            jSONObject.put("tags", jSONObject2);
        }
        String str = zg3Var.f20510b;
        if (str != null) {
            jSONObject.put("language", str);
        }
        String str2 = zg3Var.f20511c;
        if (str2 != null) {
            jSONObject.put("timezone_id", str2);
        }
        Double d = zg3Var.f20513e;
        if (d != null) {
            jSONObject.put("lat", d);
        }
        Double d2 = zg3Var.f20514f;
        if (d2 != null) {
            jSONObject.put("long", d2);
        }
        String str3 = zg3Var.f20512d;
        if (str3 != null) {
            jSONObject.put("country", str3);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: c */
    public static JSONObject m11149c(e94 e94Var) throws JSONException {
        e94Var.getClass();
        JSONObject jSONObject = new JSONObject();
        String str = e94Var.f4161a;
        if (str != null) {
            jSONObject.put(TtmlNode.ATTR_ID, str);
        }
        g94 g94Var = e94Var.f4162b;
        String strM4080a = g94Var != null ? g94Var.m4080a() : null;
        if (strM4080a != null) {
            jSONObject.put("type", strM4080a);
        }
        String str2 = e94Var.f4163c;
        if (str2 != null) {
            jSONObject.put(Constants.TOKEN, str2);
        }
        Boolean bool = e94Var.f4164d;
        if (bool != null) {
            jSONObject.put("enabled", bool);
        }
        Integer num = e94Var.f4165e;
        if (num != null) {
            jSONObject.put("notification_types", num);
        }
        String str3 = e94Var.f4166f;
        if (str3 != null) {
            jSONObject.put("sdk", str3);
        }
        String str4 = e94Var.f4167g;
        if (str4 != null) {
            jSONObject.put("device_model", str4);
        }
        String str5 = e94Var.f4168h;
        if (str5 != null) {
            jSONObject.put("device_os", str5);
        }
        Boolean bool2 = e94Var.f4169i;
        if (bool2 != null) {
            jSONObject.put("rooted", bool2);
        }
        Integer num2 = e94Var.f4170j;
        if (num2 != null) {
            jSONObject.put("net_type", num2);
        }
        String str6 = e94Var.f4171k;
        if (str6 != null) {
            jSONObject.put("carrier", str6);
        }
        String str7 = e94Var.f4172l;
        if (str7 != null) {
            jSONObject.put("app_version", str7);
        }
        return jSONObject;
    }
}
