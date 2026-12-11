package p000;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tj4 {
    /* JADX INFO: renamed from: a */
    public static void m10059a(String str, int i) {
        Trace.beginAsyncSection(str, i);
    }

    /* JADX INFO: renamed from: b */
    public static void m10060b(String str, int i) {
        Trace.endAsyncSection(str, i);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m10061c() {
        return Trace.isEnabled();
    }
}
