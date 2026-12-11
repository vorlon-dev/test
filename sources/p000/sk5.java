package p000;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sk5 {

    /* JADX INFO: renamed from: a */
    public static final zc2 f15512a = new zc2("JSONParser", new String[0]);

    /* JADX INFO: renamed from: a */
    public static C1478ge m9854a(JSONObject jSONObject) throws JSONException {
        C1478ge c1478ge = new C1478ge(0);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objM9854a = jSONObject.get(next);
            if (objM9854a instanceof JSONArray) {
                objM9854a = m9855b((JSONArray) objM9854a);
            } else if (objM9854a instanceof JSONObject) {
                objM9854a = m9854a((JSONObject) objM9854a);
            }
            c1478ge.put(next, objM9854a);
        }
        return c1478ge;
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList m9855b(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object objM9854a = jSONArray.get(i);
            if (objM9854a instanceof JSONArray) {
                objM9854a = m9855b((JSONArray) objM9854a);
            } else if (objM9854a instanceof JSONObject) {
                objM9854a = m9854a((JSONObject) objM9854a);
            }
            arrayList.add(objM9854a);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static Map m9856c(String str) {
        lh0.m7225h(str);
        List listM3553d = f55.m3550f('.').m3553d(str);
        if (listM3553d.size() < 2) {
            f15512a.m11951c("Invalid idToken ".concat(str), new Object[0]);
            return new HashMap();
        }
        String str2 = (String) listM3553d.get(1);
        C1478ge c1478geM9857d = m9857d(new String(str2 == null ? null : Base64.decode(str2, 11), StandardCharsets.UTF_8));
        return c1478geM9857d == null ? new HashMap() : c1478geM9857d;
    }

    /* JADX INFO: renamed from: d */
    public static C1478ge m9857d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject != JSONObject.NULL) {
                return m9854a(jSONObject);
            }
            return null;
        } catch (Exception e) {
            Log.d("JSONParser", "Failed to parse JSONObject into Map.");
            throw new g75(e);
        }
    }
}
