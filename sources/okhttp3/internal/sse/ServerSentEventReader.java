package okhttp3.internal.sse;

import io.ktor.sse.ServerSentEventKt;
import okhttp3.internal.Util;
import p000.C1331du;
import p000.C1545hu;
import p000.C2714qs;
import p000.InterfaceC0444at;
import p000.a73;
import p000.w63;
import p000.x63;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ServerSentEventReader {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: d */
    public static final x63 f12670d;

    /* JADX INFO: renamed from: e */
    public static final C1545hu f12671e;

    /* JADX INFO: renamed from: a */
    public final InterfaceC0444at f12672a;

    /* JADX INFO: renamed from: b */
    public final RealEventSource f12673b;

    /* JADX INFO: renamed from: c */
    public String f12674c;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface Callback {
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        /* JADX INFO: renamed from: a */
        public static long m8519a(InterfaceC0444at interfaceC0444at) {
            return Util.toLongOrDefault(interfaceC0444at.mo1227t(), -1L);
        }
    }

    static {
        w63 w63Var = x63.Companion;
        C1545hu.Companion.getClass();
        C1545hu[] c1545huArr = {C1331du.m3192c(ServerSentEventKt.END_OF_LINE), C1331du.m3192c("\r"), C1331du.m3192c("\n"), C1331du.m3192c("data: "), C1331du.m3192c("data:"), C1331du.m3192c("data\r\n"), C1331du.m3192c("data\r"), C1331du.m3192c("data\n"), C1331du.m3192c("id: "), C1331du.m3192c("id:"), C1331du.m3192c("id\r\n"), C1331du.m3192c("id\r"), C1331du.m3192c("id\n"), C1331du.m3192c("event: "), C1331du.m3192c("event:"), C1331du.m3192c("event\r\n"), C1331du.m3192c("event\r"), C1331du.m3192c("event\n"), C1331du.m3192c("retry: "), C1331du.m3192c("retry:")};
        w63Var.getClass();
        f12670d = w63.m10845b(c1545huArr);
        f12671e = C1331du.m3192c(ServerSentEventKt.END_OF_LINE);
    }

    public ServerSentEventReader(InterfaceC0444at interfaceC0444at, RealEventSource realEventSource) {
        interfaceC0444at.getClass();
        this.f12672a = interfaceC0444at;
        this.f12673b = realEventSource;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8518a() throws Throwable {
        String strMo1227t = this.f12674c;
        C2714qs c2714qs = new C2714qs();
        while (true) {
            String strMo1227t2 = null;
            while (true) {
                InterfaceC0444at interfaceC0444at = this.f12672a;
                x63 x63Var = f12670d;
                int iMo1221P = interfaceC0444at.mo1221P(x63Var);
                if (iMo1221P >= 0 && iMo1221P < 3) {
                    if (c2714qs.f14365b == 0) {
                        return true;
                    }
                    this.f12674c = strMo1227t;
                    c2714qs.skip(1L);
                    String strM9332X = c2714qs.m9332X();
                    RealEventSource realEventSource = this.f12673b;
                    realEventSource.f12668a.onEvent(realEventSource, strMo1227t, strMo1227t2, strM9332X);
                    return true;
                }
                C1545hu c1545hu = f12671e;
                if (3 <= iMo1221P && iMo1221P < 5) {
                    Companion.getClass();
                    c2714qs.m9337c0(10);
                    interfaceC0444at.mo1219E(interfaceC0444at.mo1226n(c1545hu), c2714qs);
                    interfaceC0444at.mo1221P(x63Var);
                } else if (5 <= iMo1221P && iMo1221P < 8) {
                    c2714qs.m9337c0(10);
                } else if (8 <= iMo1221P && iMo1221P < 10) {
                    strMo1227t = interfaceC0444at.mo1227t();
                    if (strMo1227t.length() <= 0) {
                        strMo1227t = null;
                    }
                } else if (10 <= iMo1221P && iMo1221P < 13) {
                    strMo1227t = null;
                } else if (13 <= iMo1221P && iMo1221P < 15) {
                    strMo1227t2 = interfaceC0444at.mo1227t();
                    if (strMo1227t2.length() <= 0) {
                        break;
                    }
                } else {
                    if (15 <= iMo1221P && iMo1221P < 18) {
                        break;
                    }
                    if (18 <= iMo1221P && iMo1221P < 20) {
                        Companion.getClass();
                        Companion.m8519a(interfaceC0444at);
                    } else {
                        if (iMo1221P != -1) {
                            a73.m199j();
                            return false;
                        }
                        long jMo1226n = interfaceC0444at.mo1226n(c1545hu);
                        if (jMo1226n == -1) {
                            return false;
                        }
                        interfaceC0444at.skip(jMo1226n);
                        interfaceC0444at.mo1221P(x63Var);
                    }
                }
            }
        }
    }
}
