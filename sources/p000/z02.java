package p000;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class z02 {

    /* JADX INFO: renamed from: a */
    public static final z02 f20195a = new z02();

    private z02() {
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m11851a(Bundle bundle) {
        bundle.getClass();
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            try {
                jSONObject.put(str, bundle.get(str));
            } catch (JSONException e) {
                String strM7632h = n32.m7632h("bundleAsJSONObject error for key: ", str);
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.ERROR, strM7632h, e);
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: b */
    public static Object m11852b(Object obj) {
        if (obj == null) {
            return JSONObject.NULL;
        }
        boolean z = obj instanceof Map;
        z02 z02Var = f20195a;
        if (!z) {
            if (!(obj instanceof List)) {
                return obj;
            }
            JSONArray jSONArray = new JSONArray();
            for (Object obj2 : (Iterable) obj) {
                z02Var.getClass();
                jSONArray.put(m11852b(obj2));
            }
            return jSONArray;
        }
        Set setEntrySet = ((Map) obj).entrySet();
        ArrayList<Map.Entry> arrayList = new ArrayList();
        for (Object obj3 : setEntrySet) {
            if (((Map.Entry) obj3).getKey() instanceof String) {
                arrayList.add(obj3);
            }
        }
        int iM6505K = jh2.m6505K(j10.m6215t0(arrayList, 10));
        if (iM6505K < 16) {
            iM6505K = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM6505K);
        for (Map.Entry entry : arrayList) {
            Object key = entry.getKey();
            key.getClass();
            Object value = entry.getValue();
            z02Var.getClass();
            linkedHashMap.put((String) key, m11852b(value));
        }
        return m11854d(linkedHashMap);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m11853c(Object obj) {
        boolean z;
        boolean z2;
        if (!(obj == null ? true : obj instanceof Boolean ? true : obj instanceof Number ? true : obj instanceof String ? true : obj instanceof JSONObject ? true : obj instanceof JSONArray)) {
            boolean z3 = obj instanceof Map;
            z02 z02Var = f20195a;
            if (!z3) {
                if (obj instanceof List) {
                    Iterable iterable = (Iterable) obj;
                    if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                        for (Object obj2 : iterable) {
                            z02Var.getClass();
                            if (!m11853c(obj2)) {
                            }
                        }
                    }
                }
                return false;
            }
            Map map = (Map) obj;
            Set setKeySet = map.keySet();
            if (setKeySet != null && setKeySet.isEmpty()) {
                z = true;
                break;
            }
            Iterator it = setKeySet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                }
                if (!(it.next() instanceof String)) {
                    z = false;
                    break;
                }
            }
            if (z) {
                Collection collectionValues = map.values();
                if (collectionValues == null || !collectionValues.isEmpty()) {
                    for (Object obj3 : collectionValues) {
                        z02Var.getClass();
                        if (!m11853c(obj3)) {
                            z2 = false;
                        }
                    }
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (z2) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static JSONObject m11854d(Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            jSONObject.put((String) entry.getKey(), m11852b(entry.getValue()));
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: e */
    public static LinkedHashSet m11855e(JSONArray jSONArray) throws JSONException {
        jSONArray.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String string = jSONArray.getString(i);
            string.getClass();
            linkedHashSet.add(string);
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: f */
    public static Object m11856f(Object obj) {
        Class<?> cls = obj.getClass();
        if (cls.equals(Integer.TYPE)) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        return cls.equals(Float.TYPE) ? Double.valueOf(((Float) obj).floatValue()) : obj;
    }

    /* JADX INFO: renamed from: g */
    public static String m11857g(JSONObject jSONObject) {
        String strGroup;
        jSONObject.getClass();
        String string = jSONObject.toString();
        string.getClass();
        if (jSONObject.has("external_user_id")) {
            Matcher matcher = Pattern.compile("(?<=\"external_user_id\":\").*?(?=\")").matcher(string);
            if (matcher.find() && (strGroup = matcher.group(0)) != null) {
                String strReplaceAll = matcher.replaceAll(Matcher.quoteReplacement(v74.m10603Q0(strGroup, "\\/", "/")));
                strReplaceAll.getClass();
                return strReplaceAll;
            }
        }
        return string;
    }
}
