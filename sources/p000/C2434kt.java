package p000;

import android.os.Bundle;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: kt */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2434kt {

    /* JADX INFO: renamed from: a */
    public static final C2434kt f9439a = new C2434kt();

    private C2434kt() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public static Bundle m6917a(String str) throws JSONException {
        str.getClass();
        JSONObject jSONObject = new JSONObject(str);
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObject2 = jSONObject.getJSONObject(next);
            String string = jSONObject2.getString("type");
            if (string != null) {
                switch (string.hashCode()) {
                    case -1325958191:
                        if (string.equals("double")) {
                            bundle.putDouble(next, jSONObject2.getDouble("value"));
                        }
                        break;
                    case 104431:
                        if (string.equals("int")) {
                            bundle.putInt(next, jSONObject2.getInt("value"));
                        }
                        break;
                    case 3327612:
                        if (string.equals("long")) {
                            bundle.putLong(next, jSONObject2.getLong("value"));
                        }
                        break;
                    case 64711720:
                        if (string.equals("boolean")) {
                            bundle.putBoolean(next, jSONObject2.getBoolean("value"));
                        }
                        break;
                    default:
                        break;
                }
            }
            bundle.putString(next, jSONObject2.isNull("value") ? null : jSONObject2.getString("value"));
        }
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public static String m6918b(Bundle bundle) throws JSONException {
        bundle.getClass();
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            JSONObject jSONObject2 = new JSONObject();
            if (obj instanceof Boolean) {
                jSONObject2.put("type", "boolean").put("value", ((Boolean) obj).booleanValue());
            } else if (obj instanceof Integer) {
                jSONObject2.put("type", "int").put("value", ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                jSONObject2.put("type", "long").put("value", ((Number) obj).longValue());
            } else if (obj instanceof Double) {
                jSONObject2.put("type", "double").put("value", ((Number) obj).doubleValue());
            } else {
                jSONObject2.put("type", "string").put("value", obj != null ? obj.toString() : null);
            }
            jSONObject.put(str, jSONObject2);
        }
        String string = jSONObject.toString();
        string.getClass();
        return string;
    }
}
