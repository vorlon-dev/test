package p000;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Log;
import io.flutter.plugins.firebase.auth.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class t64 {

    /* JADX INFO: renamed from: a */
    public final String f15908a;

    /* JADX INFO: renamed from: b */
    public long f15909b;

    /* JADX INFO: renamed from: c */
    public final Object f15910c;

    public t64(qj5 qj5Var, String str, long j) {
        this.f15910c = qj5Var;
        lh0.m7225h(str);
        this.f15908a = str;
        this.f15909b = qj5Var.m9273l0("select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", new String[]{str, String.valueOf(j)}, -1L);
    }

    /* JADX INFO: renamed from: a */
    public static String m9950a(long j, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Constants.TOKEN, str);
            jSONObject.put("appVersion", str2);
            jSONObject.put(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, j);
            return jSONObject.toString();
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to encode token: " + e);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static t64 m9951b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new t64(0L, str, (String) null);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new t64(jSONObject.getLong(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP), jSONObject.getString(Constants.TOKEN), jSONObject.getString("appVersion"));
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to parse token: " + e);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public List m9952c() {
        List list;
        List list2;
        qj5 qj5Var = (qj5) this.f15910c;
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(this.f15909b);
        String str = this.f15908a;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = qj5Var.m9235F0().query("raw_events", new String[]{"rowid", "name", io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, "metadata_fingerprint", "data", "realtime", "elapsed_time"}, "app_id = ? and rowid > ?", new String[]{str, strValueOf}, null, null, "rowid", "1000");
                if (cursorQuery.moveToFirst()) {
                    do {
                        long j = cursorQuery.getLong(0);
                        long j2 = cursorQuery.getLong(3);
                        boolean z = cursorQuery.getLong(5) == 1;
                        long j3 = cursorQuery.getLong(6);
                        byte[] blob = cursorQuery.getBlob(4);
                        if (j > this.f15909b) {
                            this.f15909b = j;
                        }
                        try {
                            nt5 nt5Var = (nt5) d46.m2886z0(ot5.m8651J(), blob);
                            String string = cursorQuery.getString(1);
                            if (string == null) {
                                string = "";
                            }
                            nt5Var.m7835o(string);
                            long j4 = cursorQuery.getLong(2);
                            nt5Var.m11220c();
                            ((ot5) nt5Var.f18811b).m8667Q(j4);
                            nt5Var.m11220c();
                            ((ot5) nt5Var.f18811b).m8671t(j3);
                            arrayList.add(new ij5(j, j2, z, (ot5) nt5Var.m11222e()));
                        } catch (IOException e) {
                            cs5 cs5Var = ((gu5) qj5Var.f19021a).f6170f;
                            gu5.m4323m(cs5Var);
                            cs5Var.f3248f.m12037c(cs5.m2778W(str), e, "Data loss. Failed to merge raw event. appId");
                        }
                    } while (cursorQuery.moveToNext());
                    list = arrayList;
                } else {
                    list2 = Collections.EMPTY_LIST;
                }
            } catch (SQLiteException e2) {
                cs5 cs5Var2 = ((gu5) qj5Var.f19021a).f6170f;
                gu5.m4323m(cs5Var2);
                cs5Var2.f3248f.m12037c(cs5.m2778W(str), e2, "Data loss. Error querying raw events batch. appId");
                list = arrayList;
            }
            list = list2;
            return list;
        } finally {
            if (0 != 0) {
                cursorQuery.close();
            }
        }
    }

    public t64(qj5 qj5Var, String str) {
        this.f15910c = qj5Var;
        lh0.m7225h(str);
        this.f15908a = str;
        this.f15909b = -1L;
    }

    public t64(long j, String str, String str2) {
        this.f15908a = str;
        this.f15910c = str2;
        this.f15909b = j;
    }
}
