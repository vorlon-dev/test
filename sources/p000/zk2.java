package p000;

import android.util.Log;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zk2 {

    /* JADX INFO: renamed from: b */
    public static final Charset f20596b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public final kz0 f20597a;

    public zk2(kz0 kz0Var) {
        this.f20597a = kz0Var;
    }

    /* JADX INFO: renamed from: a */
    public static HashMap m12001a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = null;
            if (!jSONObject.isNull(next)) {
                strOptString = jSONObject.optString(next, null);
            }
            map.put(next, strOptString);
        }
        return map;
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList m12002b(String str) throws JSONException {
        JSONArray jSONArray = new JSONObject(str).getJSONArray("rolloutsState");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            String string = jSONArray.getString(i);
            try {
                arrayList.add(yq3.m11735a(string));
            } catch (Exception e) {
                Log.w("FirebaseCrashlytics", "Failed de-serializing rollouts state. " + string, e);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static String m12003e(List list) {
        HashMap map = new HashMap();
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            try {
                jSONArray.put(new JSONObject(yq3.f19930a.m6875u(list.get(i))));
            } catch (JSONException e) {
                Log.w("FirebaseCrashlytics", "Exception parsing rollout assignment!", e);
            }
        }
        map.put("rolloutsState", jSONArray);
        return new JSONObject(map).toString();
    }

    /* JADX INFO: renamed from: f */
    public static void m12004f(File file) {
        if (file.exists() && file.delete()) {
            Log.i("FirebaseCrashlytics", "Deleted corrupt file: " + file.getAbsolutePath(), null);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m12005g(File file, String str) {
        if (file.exists() && file.delete()) {
            Log.i("FirebaseCrashlytics", n32.m7634j("Deleted corrupt file: ", file.getAbsolutePath(), "\nReason: ", str), null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r8v4, types: [int] */
    /* JADX INFO: renamed from: c */
    public final Map m12006c(String str, boolean z) throws Throwable {
        ?? r8;
        FileInputStream fileInputStream;
        Exception e;
        kz0 kz0Var = this.f20597a;
        File fileM7010d = z ? kz0Var.m7010d(str, "internal-keys") : kz0Var.m7010d(str, "keys");
        if (!fileM7010d.exists() || fileM7010d.length() == 0) {
            m12005g(fileM7010d, "The file has a length of zero for session: " + str);
            return Collections.EMPTY_MAP;
        }
        ?? r7 = 0;
        try {
            try {
                fileInputStream = new FileInputStream(fileM7010d);
                try {
                    HashMap mapM12001a = m12001a(u30.m10258S(fileInputStream));
                    u30.m10294o(fileInputStream, "Failed to close user metadata file.");
                    return mapM12001a;
                } catch (Exception e2) {
                    e = e2;
                    Log.w("FirebaseCrashlytics", "Error deserializing user metadata.", e);
                    m12004f(fileM7010d);
                    u30.m10294o(fileInputStream, "Failed to close user metadata file.");
                    return Collections.EMPTY_MAP;
                }
            } catch (Throwable th) {
                th = th;
                r7 = r8;
                u30.m10294o(r7, "Failed to close user metadata file.");
                throw th;
            }
        } catch (Exception e3) {
            fileInputStream = null;
            e = e3;
        } catch (Throwable th2) {
            th = th2;
            u30.m10294o(r7, "Failed to close user metadata file.");
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.Closeable] */
    /* JADX INFO: renamed from: d */
    public final String m12007d(String str) throws Throwable {
        FileInputStream fileInputStream;
        File fileM7010d = this.f20597a.m7010d(str, "user-data");
        ?? r5 = 0;
        if (fileM7010d.exists()) {
            ?? r2 = (fileM7010d.length() > 0L ? 1 : (fileM7010d.length() == 0L ? 0 : -1));
            try {
                if (r2 != 0) {
                    try {
                        fileInputStream = new FileInputStream(fileM7010d);
                        try {
                            JSONObject jSONObject = new JSONObject(u30.m10258S(fileInputStream));
                            String strOptString = !jSONObject.isNull(Constants.USER_ID) ? jSONObject.optString(Constants.USER_ID, null) : null;
                            String str2 = "Loaded userId " + strOptString + " for session " + str;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str2, null);
                            }
                            u30.m10294o(fileInputStream, "Failed to close user metadata file.");
                            return strOptString;
                        } catch (Exception e) {
                            e = e;
                            Log.w("FirebaseCrashlytics", "Error deserializing user metadata.", e);
                            m12004f(fileM7010d);
                            u30.m10294o(fileInputStream, "Failed to close user metadata file.");
                            return null;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        fileInputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        u30.m10294o(r5, "Failed to close user metadata file.");
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                r5 = r2;
            }
        }
        String strM7632h = n32.m7632h("No userId set for session ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", strM7632h, null);
        }
        m12004f(fileM7010d);
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final void m12008h(String str, Map map, boolean z) {
        BufferedWriter bufferedWriter;
        Exception e;
        kz0 kz0Var = this.f20597a;
        File fileM7010d = z ? kz0Var.m7010d(str, "internal-keys") : kz0Var.m7010d(str, "keys");
        BufferedWriter bufferedWriter2 = null;
        try {
            String string = new JSONObject(map).toString();
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileM7010d), f20596b));
            try {
                try {
                    bufferedWriter.write(string);
                    bufferedWriter.flush();
                    u30.m10294o(bufferedWriter, "Failed to close key/value metadata file.");
                } catch (Exception e2) {
                    e = e2;
                    Log.w("FirebaseCrashlytics", "Error serializing key/value metadata.", e);
                    m12004f(fileM7010d);
                    u30.m10294o(bufferedWriter, "Failed to close key/value metadata file.");
                }
            } catch (Throwable th) {
                th = th;
                bufferedWriter2 = bufferedWriter;
                u30.m10294o(bufferedWriter2, "Failed to close key/value metadata file.");
                throw th;
            }
        } catch (Exception e3) {
            bufferedWriter = null;
            e = e3;
        } catch (Throwable th2) {
            th = th2;
            u30.m10294o(bufferedWriter2, "Failed to close key/value metadata file.");
            throw th;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m12009i(String str, String str2) {
        File fileM7010d = this.f20597a.m7010d(str, "user-data");
        BufferedWriter bufferedWriter = null;
        try {
            try {
                yk2 yk2Var = new yk2();
                yk2Var.put(Constants.USER_ID, str2);
                String string = yk2Var.toString();
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileM7010d), f20596b));
                try {
                    bufferedWriter2.write(string);
                    bufferedWriter2.flush();
                    u30.m10294o(bufferedWriter2, "Failed to close user metadata file.");
                } catch (Exception e) {
                    e = e;
                    bufferedWriter = bufferedWriter2;
                    Log.w("FirebaseCrashlytics", "Error serializing user metadata.", e);
                    u30.m10294o(bufferedWriter, "Failed to close user metadata file.");
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    u30.m10294o(bufferedWriter, "Failed to close user metadata file.");
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
