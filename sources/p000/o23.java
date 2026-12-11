package p000;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class o23 {

    /* JADX INFO: renamed from: b */
    public static final Logger f11555b;

    /* JADX INFO: renamed from: c */
    public static final o23 f11556c;

    /* JADX INFO: renamed from: a */
    public final ub3 f11557a;

    static {
        o23 o23Var;
        Logger logger = Logger.getLogger(o23.class.getName());
        f11555b = logger;
        ub3 ub3Var = ub3.f16875d;
        ClassLoader classLoader = o23.class.getClassLoader();
        try {
            classLoader.loadClass("com.android.org.conscrypt.OpenSSLSocketImpl");
        } catch (ClassNotFoundException e) {
            logger.log(Level.FINE, "Unable to find Conscrypt. Skipping", (Throwable) e);
            try {
                classLoader.loadClass("org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl");
            } catch (ClassNotFoundException e2) {
                logger.log(Level.FINE, "Unable to find any OpenSSLSocketImpl. Skipping", (Throwable) e2);
                o23Var = new o23(ub3Var);
            }
        }
        o23Var = new n23(ub3Var);
        f11556c = o23Var;
    }

    public o23(ub3 ub3Var) {
        jd1.m6448t(ub3Var, "platform");
        this.f11557a = ub3Var;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m7945c(String str) {
        if (str.contains("_")) {
            return false;
        }
        try {
            jd1.m6437l(str, "Userinfo must not be present on authority: '%s'", kf1.m6753a(str).getAuthority().indexOf(64) == -1);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo7617a(SSLSocket sSLSocket, String str, List list) {
        this.f11557a.mo9183c(sSLSocket, str, list);
    }

    /* JADX INFO: renamed from: b */
    public String mo7618b(SSLSocket sSLSocket) {
        return this.f11557a.mo9184d(sSLSocket);
    }

    /* JADX INFO: renamed from: d */
    public String mo7619d(SSLSocket sSLSocket, String str, List list) {
        ub3 ub3Var = this.f11557a;
        if (list != null) {
            mo7617a(sSLSocket, str, list);
        }
        try {
            sSLSocket.startHandshake();
            String strMo7618b = mo7618b(sSLSocket);
            if (strMo7618b != null) {
                ub3Var.mo9803a(sSLSocket);
                return strMo7618b;
            }
            throw new RuntimeException("TLS ALPN negotiation failed with protocols: " + list);
        } catch (Throwable th) {
            ub3Var.mo9803a(sSLSocket);
            throw th;
        }
    }
}
