package p000;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ze2 {

    /* JADX INFO: renamed from: a */
    public static final ze2 f20459a = new ze2();

    /* JADX INFO: renamed from: b */
    public static boolean f20460b;

    /* JADX INFO: renamed from: c */
    public static wl2 f20461c;

    /* JADX INFO: renamed from: a */
    public static Object m11968a(Object obj) {
        if (nz1.m7903b(obj, JSONObject.NULL)) {
            return null;
        }
        if (obj instanceof JSONObject) {
            return m11972e((JSONObject) obj);
        }
        if (!(obj instanceof JSONArray)) {
            return obj;
        }
        JSONArray jSONArray = (JSONArray) obj;
        ey1 ey1VarM10964z = w95.m10964z(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(j10.m6215t0(ey1VarM10964z, 10));
        Iterator it = ey1VarM10964z.iterator();
        while (true) {
            C1407ey c1407ey = (C1407ey) it;
            if (!c1407ey.f4660d) {
                return arrayList;
            }
            arrayList.add(m11968a(jSONArray.get(c1407ey.nextInt())));
        }
    }

    /* JADX INFO: renamed from: b */
    public static ye2 m11969b(Context context) {
        String string = context.getSharedPreferences("flutter_file_picker_lost_data", 0).getString("pending_request", null);
        if (string != null) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                String string2 = jSONObject.getString("type");
                string2.getClass();
                int iOptInt = jSONObject.optInt("compressionQuality", 0);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("androidSafOptions");
                return new ye2(string2, iOptInt, jSONObjectOptJSONObject != null ? m11972e(jSONObjectOptJSONObject) : null);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static void m11970c(Context context, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(j10.m6215t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((jy0) it.next()).m6639a());
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            jSONArray.put(new JSONObject((Map) it2.next()));
        }
        String string = new JSONObject().put("files", jSONArray).toString();
        string.getClass();
        context.getSharedPreferences("flutter_file_picker_lost_data", 0).edit().putString("lost_result", string).remove("pending_request").apply();
    }

    /* JADX INFO: renamed from: d */
    public static HashMap m11971d(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("flutter_file_picker_lost_data", 0);
        String string = sharedPreferences.getString("lost_result", null);
        if (string != null) {
            sharedPreferences.edit().remove("lost_result").apply();
            try {
                return m11972e(new JSONObject(string));
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static HashMap m11972e(JSONObject jSONObject) {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        itKeys.getClass();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, m11968a(jSONObject.get(next)));
        }
        return map;
    }
}
