package p000;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.Socket;
import java.security.AccessController;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivilegedActionException;
import java.security.Provider;
import java.security.Security;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class ub3 {

    /* JADX INFO: renamed from: b */
    public static final Logger f16873b;

    /* JADX INFO: renamed from: c */
    public static final String[] f16874c;

    /* JADX INFO: renamed from: d */
    public static final ub3 f16875d;

    /* JADX INFO: renamed from: a */
    public final Provider f16876a;

    static {
        Object obj;
        Provider provider;
        Provider provider2;
        ub3 ub3Var;
        int i;
        Logger logger = Logger.getLogger(ub3.class.getName());
        f16873b = logger;
        f16874c = new String[]{"com.google.android.gms.org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLProvider", "org.apache.harmony.xnet.provider.jsse.OpenSSLProvider", "com.google.android.libraries.stitch.sslguard.SslGuardProvider"};
        Provider[] providers = Security.getProviders();
        int length = providers.length;
        int i2 = 0;
        loop0: while (true) {
            obj = null;
            if (i2 >= length) {
                logger.log(Level.WARNING, "Unable to find Conscrypt");
                provider = null;
                break;
            }
            Provider provider3 = providers[i2];
            for (String str : f16874c) {
                if (str.equals(provider3.getClass().getName())) {
                    logger.log(Level.FINE, "Found registered provider {0}", str);
                    provider = provider3;
                    break loop0;
                }
            }
            i2++;
        }
        int i3 = 2;
        if (provider != null) {
            int i4 = 22;
            lx4 lx4Var = new lx4(obj, "setUseSessionTickets", new Class[]{Boolean.TYPE}, i4);
            lx4 lx4Var2 = new lx4(obj, "setHostname", new Class[]{String.class}, i4);
            lx4 lx4Var3 = new lx4(byte[].class, "getAlpnSelectedProtocol", new Class[0], i4);
            lx4 lx4Var4 = new lx4(obj, "setAlpnProtocols", new Class[]{byte[].class}, i4);
            try {
                Class<?> cls = Class.forName("android.net.TrafficStats");
                cls.getMethod("tagSocket", Socket.class);
                cls.getMethod("untagSocket", Socket.class);
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
            }
            if (!provider.getName().equals("GmsCore_OpenSSL") && !provider.getName().equals("Conscrypt") && !provider.getName().equals("Ssl_Guard")) {
                try {
                    ub3.class.getClassLoader().loadClass("android.net.Network");
                } catch (ClassNotFoundException e) {
                    logger.log(Level.FINE, "Can't find class", (Throwable) e);
                    try {
                        ub3.class.getClassLoader().loadClass("android.app.ActivityOptions");
                    } catch (ClassNotFoundException e2) {
                        logger.log(Level.FINE, "Can't find class", (Throwable) e2);
                        i3 = 3;
                    }
                    i = i3;
                }
            }
            i = 1;
            ub3Var = new qb3(lx4Var, lx4Var2, lx4Var3, lx4Var4, provider, i);
        } else {
            try {
                Provider provider4 = SSLContext.getDefault().getProvider();
                try {
                    try {
                        SSLContext sSLContext = SSLContext.getInstance("TLS", provider4);
                        sSLContext.init(null, null, null);
                        ((Method) AccessController.doPrivileged(new pb3(0))).invoke(sSLContext.createSSLEngine(), null);
                        ub3Var = new rb3(provider4, (Method) AccessController.doPrivileged(new pb3(1)), (Method) AccessController.doPrivileged(new pb3(2)));
                    } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                        provider2 = provider4;
                        ub3Var = new ub3(provider2);
                    }
                } catch (IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException unused3) {
                    Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN");
                    try {
                        ub3Var = new sb3(cls2.getMethod("put", SSLSocket.class, Class.forName("org.eclipse.jetty.alpn.ALPN$Provider")), cls2.getMethod("get", SSLSocket.class), cls2.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"), provider4);
                    } catch (ClassNotFoundException | NoSuchMethodException unused4) {
                        provider2 = provider4;
                        ub3Var = new ub3(provider2);
                    }
                }
            } catch (NoSuchAlgorithmException e3) {
                qg1.m9205m(e3);
                return;
            }
        }
        f16875d = ub3Var;
    }

    public ub3(Provider provider) {
        this.f16876a = provider;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m10357b(List list) {
        C2714qs c2714qs = new C2714qs();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            rh3 rh3Var = (rh3) list.get(i);
            if (rh3Var != rh3.HTTP_1_0) {
                c2714qs.m9337c0(rh3Var.f14760a.length());
                c2714qs.m9342h0(rh3Var.f14760a);
            }
        }
        return c2714qs.m9328T(c2714qs.f14365b);
    }

    /* JADX INFO: renamed from: d */
    public String mo9184d(SSLSocket sSLSocket) {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public int mo9185e() {
        return 3;
    }

    /* JADX INFO: renamed from: a */
    public void mo9803a(SSLSocket sSLSocket) {
    }

    /* JADX INFO: renamed from: c */
    public void mo9183c(SSLSocket sSLSocket, String str, List list) {
    }
}
