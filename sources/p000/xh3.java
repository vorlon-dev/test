package p000;

import androidx.webkit.ProxyConfig;
import io.ktor.sse.ServerSentEventKt;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xh3 {

    /* JADX INFO: renamed from: d */
    public static final Logger f18980d = Logger.getLogger(xh3.class.getName());

    /* JADX INFO: renamed from: e */
    public static final jc4 f18981e = new jc4(24);

    /* JADX INFO: renamed from: f */
    public static final if1 f18982f = new if1(1);

    /* JADX INFO: renamed from: a */
    public final x94 f18983a;

    /* JADX INFO: renamed from: b */
    public final jc4 f18984b;

    /* JADX INFO: renamed from: c */
    public final InetSocketAddress f18985c;

    public xh3() {
        String str = System.getenv("GRPC_PROXY_EXP");
        if1 if1Var = f18982f;
        if1Var.getClass();
        this.f18983a = if1Var;
        jc4 jc4Var = f18981e;
        jc4Var.getClass();
        this.f18984b = jc4Var;
        if (str == null) {
            this.f18985c = null;
            return;
        }
        String[] strArrSplit = str.split(ServerSentEventKt.COLON, 2);
        int i = strArrSplit.length > 1 ? Integer.parseInt(strArrSplit[1]) : 80;
        f18980d.warning("Detected GRPC_PROXY_EXP and will honor it, but this feature will be removed in a future release. Use the JVM flags \"-Dhttps.proxyHost=HOST -Dhttps.proxyPort=PORT\" to set the https proxy for this JVM.");
        this.f18985c = new InetSocketAddress(strArrSplit[0], i);
    }

    /* JADX INFO: renamed from: a */
    public final dj1 m11310a(InetSocketAddress inetSocketAddress) {
        URL url;
        dj1 dj1Var;
        if (inetSocketAddress != null) {
            InetSocketAddress inetSocketAddress2 = this.f18985c;
            if (inetSocketAddress2 != null) {
                return new dj1(inetSocketAddress2, inetSocketAddress, null, null);
            }
            Logger logger = f18980d;
            try {
                try {
                    URI uri = new URI(ProxyConfig.MATCH_HTTPS, null, kf1.m6756d(inetSocketAddress), inetSocketAddress.getPort(), null, null, null);
                    ProxySelector proxySelector = (ProxySelector) this.f18983a.get();
                    if (proxySelector == null) {
                        logger.log(Level.FINE, "proxy selector is null, so continuing without proxy lookup");
                        return null;
                    }
                    List<Proxy> listSelect = proxySelector.select(uri);
                    if (listSelect.size() > 1) {
                        logger.warning("More than 1 proxy detected, gRPC will select the first one");
                    }
                    Proxy proxy = listSelect.get(0);
                    if (proxy.type() != Proxy.Type.DIRECT) {
                        InetSocketAddress inetSocketAddress3 = (InetSocketAddress) proxy.address();
                        String strM6756d = kf1.m6756d(inetSocketAddress3);
                        InetAddress address = inetSocketAddress3.getAddress();
                        int port = inetSocketAddress3.getPort();
                        this.f18984b.getClass();
                        try {
                            url = new URL(ProxyConfig.MATCH_HTTPS, strM6756d, port, "");
                        } catch (MalformedURLException unused) {
                            logger.log(Level.WARNING, "failed to create URL for Authenticator: {0} {1}", new Object[]{ProxyConfig.MATCH_HTTPS, strM6756d});
                            url = null;
                        }
                        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(strM6756d, address, port, ProxyConfig.MATCH_HTTPS, "", null, url, Authenticator.RequestorType.PROXY);
                        if (inetSocketAddress3.isUnresolved()) {
                            inetSocketAddress3 = new InetSocketAddress(InetAddress.getByName(inetSocketAddress3.getHostName()), inetSocketAddress3.getPort());
                        }
                        int i = dj1.f3733e;
                        if (passwordAuthenticationRequestPasswordAuthentication == null) {
                            dj1Var = new dj1(inetSocketAddress3, inetSocketAddress, null, null);
                        } else {
                            dj1Var = new dj1(inetSocketAddress3, inetSocketAddress, passwordAuthenticationRequestPasswordAuthentication.getUserName(), passwordAuthenticationRequestPasswordAuthentication.getPassword() != null ? new String(passwordAuthenticationRequestPasswordAuthentication.getPassword()) : null);
                        }
                        return dj1Var;
                    }
                } catch (URISyntaxException e) {
                    logger.log(Level.WARNING, "Failed to construct URI for proxy lookup, proceeding without proxy", (Throwable) e);
                    return null;
                }
            } catch (Throwable th) {
                logger.log(Level.WARNING, "Failed to get host for proxy lookup, proceeding without proxy", th);
                return null;
            }
        }
        return null;
    }
}
