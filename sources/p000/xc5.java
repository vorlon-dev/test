package p000;

import com.google.firebase.C0618a;
import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xc5 {

    /* JADX INFO: renamed from: a */
    public static final C1478ge f18903a = new C1478ge(0);

    /* JADX INFO: renamed from: b */
    public static final C1478ge f18904b = new C1478ge(0);

    /* JADX INFO: renamed from: a */
    public static String m11255a(int i, String str, boolean z) {
        if (z) {
            return "http://[" + str + "]:" + i + "/";
        }
        return "http://" + str + ServerSentEventKt.COLON + i + "/";
    }

    /* JADX INFO: renamed from: b */
    public static String m11256b(String str) {
        ad5 ad5Var;
        C1478ge c1478ge = f18903a;
        synchronized (c1478ge) {
            ad5Var = (ad5) c1478ge.get(str);
        }
        if (ad5Var != null) {
            String str2 = ad5Var.f219a;
            return m11255a(ad5Var.f220b, str2, str2.contains(ServerSentEventKt.COLON)).concat("emulator/auth/handler");
        }
        C0522cg.m1953m("Tried to get the emulator widget endpoint, but no emulator endpoint overrides found.");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m11257c(C0618a c0618a) {
        c0618a.m2200a();
        return f18903a.containsKey(c0618a.f2643c.f18660a);
    }

    /* JADX INFO: renamed from: d */
    public static String m11258d(String str) {
        ad5 ad5Var;
        String strM11255a;
        C1478ge c1478ge = f18903a;
        synchronized (c1478ge) {
            ad5Var = (ad5) c1478ge.get(str);
        }
        if (ad5Var != null) {
            String str2 = ad5Var.f219a;
            strM11255a = m11255a(ad5Var.f220b, str2, str2.contains(ServerSentEventKt.COLON));
        } else {
            strM11255a = "https://";
        }
        return strM11255a.concat("www.googleapis.com/identitytoolkit/v3/relyingparty");
    }
}
