package okhttp3.internal.http;

import okhttp3.HttpUrl;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RequestLine {
    /* JADX INFO: renamed from: a */
    public static String m8419a(HttpUrl httpUrl) {
        httpUrl.getClass();
        String strM8214b = httpUrl.m8214b();
        String strM8216d = httpUrl.m8216d();
        if (strM8216d == null) {
            return strM8214b;
        }
        return strM8214b + '?' + strM8216d;
    }
}
