package io.flutter;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class Log {
    public static int ASSERT = 7;
    public static int DEBUG = 3;
    public static int ERROR = 6;
    public static int INFO = 4;
    public static int VERBOSE = 2;
    public static int WARN = 5;
    private static int logLevel = 3;

    /* JADX INFO: renamed from: e */
    public static void m5010e(String str, String str2) {
        android.util.Log.e(str, str2);
    }

    public static String getStackTraceString(Throwable th) {
        return android.util.Log.getStackTraceString(th);
    }

    public static void setLogLevel(int i) {
        logLevel = i;
    }

    /* JADX INFO: renamed from: w */
    public static void m5016w(String str, String str2) {
        android.util.Log.w(str, str2);
    }

    public static void wtf(String str, String str2) {
        android.util.Log.wtf(str, str2);
    }

    /* JADX INFO: renamed from: d */
    public static void m5009d(String str, String str2, Throwable th) {
    }

    /* JADX INFO: renamed from: i */
    public static void m5013i(String str, String str2, Throwable th) {
    }

    /* JADX INFO: renamed from: v */
    public static void m5015v(String str, String str2, Throwable th) {
    }

    /* JADX INFO: renamed from: e */
    public static void m5011e(String str, String str2, Throwable th) {
        android.util.Log.e(str, str2, th);
    }

    /* JADX INFO: renamed from: w */
    public static void m5017w(String str, String str2, Throwable th) {
        android.util.Log.w(str, str2, th);
    }

    public static void wtf(String str, String str2, Throwable th) {
        android.util.Log.wtf(str, str2, th);
    }

    /* JADX INFO: renamed from: d */
    public static void m5008d(String str, String str2) {
    }

    /* JADX INFO: renamed from: i */
    public static void m5012i(String str, String str2) {
    }

    /* JADX INFO: renamed from: v */
    public static void m5014v(String str, String str2) {
    }

    public static void println(int i, String str, String str2) {
    }
}
