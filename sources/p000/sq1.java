package p000;

import androidx.webkit.ProxyConfig;
import com.google.firebase.C0618a;
import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sq1 {

    /* JADX INFO: renamed from: c */
    public static final xe3 f15634c = new xe3("|S||P|");

    /* JADX INFO: renamed from: d */
    public static final xe3 f15635d = new xe3("|S|id");

    /* JADX INFO: renamed from: e */
    public static final String[] f15636e = {ProxyConfig.MATCH_ALL_SCHEMES, "FCM", "GCM", ""};

    /* JADX INFO: renamed from: a */
    public final c12 f15637a;

    /* JADX INFO: renamed from: b */
    public final String f15638b;

    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    public sq1(C0618a c0618a) {
        c0618a.m2200a();
        this.f15637a = new c12(c0618a.f2641a, "com.google.android.gms.appid");
        c0618a.m2200a();
        x11 x11Var = c0618a.f2643c;
        String str = x11Var.f18664e;
        if (str == null) {
            c0618a.m2200a();
            str = x11Var.f18661b;
            if (str.startsWith("1:") || str.startsWith("2:")) {
                String[] strArrSplit = str.split(ServerSentEventKt.COLON);
                if (strArrSplit.length != 4) {
                    str = null;
                } else {
                    str = strArrSplit[1];
                    if (str.isEmpty()) {
                        str = null;
                    }
                }
            }
        }
        this.f15638b = str;
    }
}
