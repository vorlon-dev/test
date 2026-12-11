package p000;

import java.io.IOException;
import java.net.Socket;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class r23 {

    /* JADX INFO: renamed from: a */
    public static final List f14531a = Collections.unmodifiableList(Arrays.asList(rh3.HTTP_2));

    /* JADX WARN: Type inference failed for: r5v8, types: [java.io.Serializable, java.lang.String[]] */
    /* JADX INFO: renamed from: a */
    public static SSLSocket m9446a(SSLSocketFactory sSLSocketFactory, Socket socket, String str, int i, p60 p60Var) throws IOException {
        rh3 rh3Var;
        jd1.m6448t(sSLSocketFactory, "sslSocketFactory");
        jd1.m6448t(socket, "socket");
        jd1.m6448t(p60Var, "spec");
        SSLSocket sSLSocket = (SSLSocket) sSLSocketFactory.createSocket(socket, str, i, true);
        String[] strArr = p60Var.f13177b;
        String[] strArr2 = strArr != null ? (String[]) eq4.m3436a(strArr, sSLSocket.getEnabledCipherSuites()) : null;
        String[] strArr3 = (String[]) eq4.m3436a(p60Var.f13178c, sSLSocket.getEnabledProtocols());
        o60 o60Var = new o60(p60Var);
        if (!o60Var.f11632a) {
            C0522cg.m1953m("no cipher suites for cleartext connections");
            return null;
        }
        if (strArr2 == null) {
            o60Var.f11634c = null;
        } else {
            o60Var.f11634c = (String[]) strArr2.clone();
        }
        if (!o60Var.f11632a) {
            C0522cg.m1953m("no TLS versions for cleartext connections");
            return null;
        }
        if (strArr3 == null) {
            o60Var.f11635d = null;
        } else {
            o60Var.f11635d = (String[]) strArr3.clone();
        }
        p60 p60Var2 = new p60(o60Var);
        sSLSocket.setEnabledProtocols(p60Var2.f13178c);
        String[] strArr4 = p60Var2.f13177b;
        if (strArr4 != null) {
            sSLSocket.setEnabledCipherSuites(strArr4);
        }
        o23 o23Var = o23.f11556c;
        boolean z = p60Var.f13179d;
        List list = f14531a;
        String strMo7619d = o23Var.mo7619d(sSLSocket, str, z ? list : null);
        if (strMo7619d.equals("http/1.0")) {
            rh3Var = rh3.HTTP_1_0;
        } else if (strMo7619d.equals("http/1.1")) {
            rh3Var = rh3.HTTP_1_1;
        } else if (strMo7619d.equals("h2")) {
            rh3Var = rh3.HTTP_2;
        } else {
            if (!strMo7619d.equals("spdy/3.1")) {
                gu0.m4318i("Unexpected protocol: ".concat(strMo7619d));
                return null;
            }
            rh3Var = rh3.SPDY_3;
        }
        jd1.m6453y(strMo7619d, "Only " + list + " are supported, but negotiated protocol is %s", list.contains(rh3Var));
        if (c23.f1979a.verify((str.startsWith("[") && str.endsWith("]")) ? str.substring(1, str.length() - 1) : str, sSLSocket.getSession())) {
            return sSLSocket;
        }
        throw new SSLPeerUnverifiedException("Cannot verify hostname: ".concat(str));
    }
}
