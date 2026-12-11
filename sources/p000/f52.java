package p000;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class f52 {

    /* JADX INFO: renamed from: a */
    public final HashMap f4832a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final int f4833b = 64;

    /* JADX INFO: renamed from: c */
    public final int f4834c;

    public f52(int i) {
        this.f4834c = i;
    }

    /* JADX INFO: renamed from: a */
    public static String m3545a(int i, String str) {
        if (str != null) {
            str = str.trim();
            if (str.length() > i) {
                return str.substring(0, i);
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m3546b(String str, String str2) {
        boolean zEquals;
        try {
            if (str == null) {
                throw new IllegalArgumentException("Custom attribute key must not be null.");
            }
            String strM3545a = m3545a(this.f4834c, str);
            if (this.f4832a.size() >= this.f4833b && !this.f4832a.containsKey(strM3545a)) {
                Log.w("FirebaseCrashlytics", "Ignored entry \"" + str + "\" when adding custom keys. Maximum allowable: " + this.f4833b, null);
                return false;
            }
            String strM3545a2 = m3545a(this.f4834c, str2);
            String str3 = (String) this.f4832a.get(strM3545a);
            if (str3 == null) {
                zEquals = strM3545a2 == null;
            } else {
                zEquals = str3.equals(strM3545a2);
            }
            if (zEquals) {
                return false;
            }
            HashMap map = this.f4832a;
            if (str2 == null) {
                strM3545a2 = "";
            }
            map.put(strM3545a, strM3545a2);
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m3547c(Map map) {
        try {
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw new IllegalArgumentException("Custom attribute key must not be null.");
                }
                String strM3545a = m3545a(this.f4834c, str);
                if (this.f4832a.size() < this.f4833b || this.f4832a.containsKey(strM3545a)) {
                    String str2 = (String) entry.getValue();
                    this.f4832a.put(strM3545a, str2 == null ? "" : m3545a(this.f4834c, str2));
                } else {
                    i++;
                }
            }
            if (i > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i + " entries when adding custom keys. Maximum allowable: " + this.f4833b, null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
