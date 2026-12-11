package okhttp3.internal.platform.android;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import okhttp3.OkHttpClient;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http2.Http2;
import p000.jh2;
import p000.o74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidLog {

    /* JADX INFO: renamed from: a */
    public static final CopyOnWriteArraySet f12643a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b */
    public static final Map f12644b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r2 = OkHttpClient.class.getPackage();
        String name = r2 != null ? r2.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        linkedHashMap.put(OkHttpClient.class.getName(), "okhttp.OkHttpClient");
        linkedHashMap.put(Http2.class.getName(), "okhttp.Http2");
        linkedHashMap.put(TaskRunner.class.getName(), "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        f12644b = jh2.m6514T(linkedHashMap);
    }

    /* JADX INFO: renamed from: a */
    public static void m8506a(String str, int i, String str2, Throwable th) {
        int iMin;
        String strM7972E1 = (String) f12644b.get(str);
        if (strM7972E1 == null) {
            strM7972E1 = o74.m7972E1(23, str);
        }
        if (Log.isLoggable(strM7972E1, i)) {
            if (th != null) {
                str2 = str2 + '\n' + Log.getStackTraceString(th);
            }
            int length = str2.length();
            int i2 = 0;
            while (i2 < length) {
                int iM7983d1 = o74.m7983d1(str2, '\n', i2, 4);
                if (iM7983d1 == -1) {
                    iM7983d1 = length;
                }
                while (true) {
                    iMin = Math.min(iM7983d1, i2 + 4000);
                    Log.println(i, strM7972E1, str2.substring(i2, iMin));
                    if (iMin >= iM7983d1) {
                        break;
                    } else {
                        i2 = iMin;
                    }
                }
                i2 = iMin + 1;
            }
        }
    }
}
