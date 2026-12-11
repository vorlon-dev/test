package okhttp3.internal.platform;

import android.os.Build;
import android.util.Log;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.internal.platform.android.AndroidLog;
import okhttp3.internal.platform.android.AndroidLogHandler;
import okhttp3.internal.tls.BasicCertificateChainCleaner;
import okhttp3.internal.tls.BasicTrustRootIndex;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.TrustRootIndex;
import p000.C2714qs;
import p000.a73;
import p000.j10;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class Platform {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: a */
    public static volatile Platform f12639a;

    /* JADX INFO: renamed from: b */
    public static final Logger f12640b;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        /* JADX INFO: renamed from: a */
        public static ArrayList m8500a(List list) {
            list.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((Protocol) obj) != Protocol.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(j10.m6215t0(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Protocol) it.next()).f12119a);
            }
            return arrayList2;
        }

        /* JADX INFO: renamed from: b */
        public static byte[] m8501b(List list) {
            list.getClass();
            C2714qs c2714qs = new C2714qs();
            for (String str : m8500a(list)) {
                c2714qs.m9337c0(str.length());
                c2714qs.m9342h0(str);
            }
            return c2714qs.m9328T(c2714qs.f14365b);
        }
    }

    static {
        try {
            for (Map.Entry entry : AndroidLog.f12644b.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                Logger logger = Logger.getLogger(str);
                if (AndroidLog.f12643a.add(logger)) {
                    logger.setUseParentHandlers(false);
                    logger.setLevel(Log.isLoggable(str2, 3) ? Level.FINE : Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING);
                    logger.addHandler(AndroidLogHandler.f12645a);
                }
            }
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
        Android10Platform.Companion.getClass();
        Platform android10Platform = Android10Platform.f12630e ? new Android10Platform() : null;
        if (android10Platform == null) {
            AndroidPlatform.Companion.getClass();
            android10Platform = AndroidPlatform.f12633e ? new AndroidPlatform() : null;
        }
        if (android10Platform == null) {
            a73.m194e(Build.VERSION.SDK_INT, "Expected Android API level 21+ but was ");
        } else {
            f12639a = android10Platform;
            f12640b = Logger.getLogger(OkHttpClient.class.getName());
        }
    }

    /* JADX INFO: renamed from: c */
    public CertificateChainCleaner mo8489c(X509TrustManager x509TrustManager) {
        return new BasicCertificateChainCleaner(mo8490d(x509TrustManager));
    }

    /* JADX INFO: renamed from: d */
    public TrustRootIndex mo8490d(X509TrustManager x509TrustManager) {
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        return new BasicTrustRootIndex((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    /* JADX INFO: renamed from: e */
    public void mo8491e(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
    }

    /* JADX INFO: renamed from: f */
    public void mo8497f(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        inetSocketAddress.getClass();
        socket.connect(inetSocketAddress, i);
    }

    /* JADX INFO: renamed from: g */
    public String mo8492g(SSLSocket sSLSocket) {
        return null;
    }

    /* JADX INFO: renamed from: h */
    public Object mo8493h() {
        if (f12640b.isLoggable(Level.FINE)) {
            return new Throwable("response.body().close()");
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public boolean mo8494i(String str) {
        str.getClass();
        return true;
    }

    /* JADX INFO: renamed from: j */
    public void mo8498j(String str, Throwable th, int i) {
        f12640b.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    /* JADX INFO: renamed from: k */
    public void mo8495k(Object obj, String str) {
        if (obj == null) {
            str = str.concat(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        mo8498j(str, (Throwable) obj, 5);
    }

    /* JADX INFO: renamed from: l */
    public SSLContext mo8496l() {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.getClass();
        return sSLContext;
    }

    public final String toString() {
        return getClass().getSimpleName();
    }
}
