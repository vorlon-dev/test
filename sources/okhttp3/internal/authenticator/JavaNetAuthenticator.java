package okhttp3.internal.authenticator;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import io.ktor.http.auth.AuthScheme;
import io.ktor.http.auth.HttpAuthHeader;
import java.io.EOFException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Address;
import okhttp3.Authenticator;
import okhttp3.Challenge;
import okhttp3.Dns;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.platform.Platform;
import p000.C1545hu;
import p000.C2542my;
import p000.C2714qs;
import p000.h10;
import p000.mr0;
import p000.qg1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaNetAuthenticator implements Authenticator {

    /* JADX INFO: renamed from: a */
    public final Dns f12196a = Dns.f12013l;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12197a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f12197a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static InetAddress m8284a(Proxy proxy, HttpUrl httpUrl, Dns dns) {
        Proxy.Type type = proxy.type();
        if ((type == null ? -1 : WhenMappings.f12197a[type.ordinal()]) == 1) {
            return (InetAddress) h10.m4361C0(dns.mo6499b(httpUrl.f12027d));
        }
        SocketAddress socketAddressAddress = proxy.address();
        socketAddressAddress.getClass();
        InetAddress address = ((InetSocketAddress) socketAddressAddress).getAddress();
        address.getClass();
        return address;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:25:0x0063  */
    /* JADX WARN: Code duplicated, block: B:29:0x0070  */
    /* JADX WARN: Code duplicated, block: B:37:0x008b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0098  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:55:0x0104  */
    /* JADX WARN: Code duplicated, block: B:56:0x0107  */
    /* JADX WARN: Code duplicated, block: B:61:0x0130  */
    /* JADX WARN: Code duplicated, block: B:75:0x0128 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0069 A[SYNTHETIC] */
    @Override // okhttp3.Authenticator
    /* JADX INFO: renamed from: c */
    public final Request mo8163c(Route route, Response response) {
        String str;
        List<Challenge> list;
        Request request;
        HttpUrl httpUrl;
        boolean z;
        Proxy proxy;
        Dns dns;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        String str2;
        String str3;
        Charset charsetForName;
        Address address;
        Dns dns2;
        Headers headers = response.f12154f;
        int i = response.f12152d;
        if (i != 401) {
            if (i != 407) {
                list = mr0.f10746a;
            } else {
                str = RtspHeaders.PROXY_AUTHENTICATE;
            }
            request = response.f12149a;
            httpUrl = request.f12120a;
            z = response.f12152d == 407;
            if (route != null) {
                proxy = route.f12178b;
            } else {
                proxy = Proxy.NO_PROXY;
            }
            for (Challenge challenge : list) {
                if (AuthScheme.Basic.equalsIgnoreCase(challenge.f11959a)) {
                    dns = (route != null || (address = route.f12177a) == null || (dns2 = address.f11903a) == null) ? this.f12196a : dns2;
                    if (z) {
                        SocketAddress socketAddressAddress = proxy.address();
                        socketAddressAddress.getClass();
                        InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                        try {
                            passwordAuthenticationRequestPasswordAuthentication = java.net.Authenticator.requestPasswordAuthentication(inetSocketAddress.getHostName(), m8284a(proxy, httpUrl, dns), inetSocketAddress.getPort(), httpUrl.f12024a, (String) challenge.f11960b.get("realm"), challenge.f11959a, new URL(httpUrl.f12031h), java.net.Authenticator.RequestorType.PROXY);
                        } catch (MalformedURLException e) {
                            qg1.m9205m(e);
                            return null;
                        }
                    } else {
                        String str4 = httpUrl.f12027d;
                        proxy.getClass();
                        try {
                            try {
                                passwordAuthenticationRequestPasswordAuthentication = java.net.Authenticator.requestPasswordAuthentication(str4, m8284a(proxy, httpUrl, dns), httpUrl.f12028e, httpUrl.f12024a, (String) challenge.f11960b.get("realm"), challenge.f11959a, new URL(httpUrl.f12031h), java.net.Authenticator.RequestorType.SERVER);
                            } catch (MalformedURLException e2) {
                                e = e2;
                                qg1.m9205m(e);
                                return 0;
                            }
                        } catch (MalformedURLException e3) {
                            e = e3;
                        }
                    }
                    if (passwordAuthenticationRequestPasswordAuthentication != null) {
                        if (z) {
                            str2 = "Proxy-Authorization";
                        } else {
                            str2 = RtspHeaders.AUTHORIZATION;
                        }
                        String userName = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                        userName.getClass();
                        char[] password = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                        password.getClass();
                        String str5 = new String(password);
                        str3 = (String) challenge.f11960b.get(HttpAuthHeader.Parameters.Charset);
                        if (str3 != null) {
                            try {
                                charsetForName = Charset.forName(str3);
                                charsetForName.getClass();
                            } catch (Exception unused) {
                                charsetForName = C2542my.f10868e;
                            }
                        } else {
                            charsetForName = C2542my.f10868e;
                        }
                        charsetForName.getClass();
                        C1545hu.Companion.getClass();
                        byte[] bytes = (userName + ':' + str5).getBytes(charsetForName);
                        bytes.getClass();
                        String strConcat = "Basic ".concat(new C1545hu(bytes).mo3211a());
                        Request.Builder builderM8233a = request.m8233a();
                        builderM8233a.m8234a(str2, strConcat);
                        return new Request(builderM8233a);
                    }
                }
            }
            return null;
        }
        str = RtspHeaders.WWW_AUTHENTICATE;
        String str6 = str;
        C1545hu c1545hu = HttpHeaders.f12435a;
        ArrayList arrayList = new ArrayList();
        int size = headers.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (str6.equalsIgnoreCase(headers.m8204b(i2))) {
                C2714qs c2714qs = new C2714qs();
                c2714qs.m9342h0(headers.m8207e(i2));
                try {
                    HttpHeaders.m8411b(c2714qs, arrayList);
                } catch (EOFException e4) {
                    Platform.Companion.getClass();
                    Platform.f12639a.mo8498j("Unable to parse challenge", e4, 5);
                }
            }
        }
        list = arrayList;
        request = response.f12149a;
        httpUrl = request.f12120a;
        if (response.f12152d == 407) {
        }
        if (route != null) {
            proxy = route.f12178b;
        } else {
            proxy = Proxy.NO_PROXY;
        }
        while (r0.hasNext()) {
            if (AuthScheme.Basic.equalsIgnoreCase(challenge.f11959a)) {
                if (route != null) {
                }
                if (z) {
                    SocketAddress socketAddressAddress2 = proxy.address();
                    socketAddressAddress2.getClass();
                    InetSocketAddress inetSocketAddress2 = (InetSocketAddress) socketAddressAddress2;
                    passwordAuthenticationRequestPasswordAuthentication = java.net.Authenticator.requestPasswordAuthentication(inetSocketAddress2.getHostName(), m8284a(proxy, httpUrl, dns), inetSocketAddress2.getPort(), httpUrl.f12024a, (String) challenge.f11960b.get("realm"), challenge.f11959a, new URL(httpUrl.f12031h), java.net.Authenticator.RequestorType.PROXY);
                } else {
                    String str7 = httpUrl.f12027d;
                    proxy.getClass();
                    passwordAuthenticationRequestPasswordAuthentication = java.net.Authenticator.requestPasswordAuthentication(str7, m8284a(proxy, httpUrl, dns), httpUrl.f12028e, httpUrl.f12024a, (String) challenge.f11960b.get("realm"), challenge.f11959a, new URL(httpUrl.f12031h), java.net.Authenticator.RequestorType.SERVER);
                }
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    if (z) {
                        str2 = "Proxy-Authorization";
                    } else {
                        str2 = RtspHeaders.AUTHORIZATION;
                    }
                    String userName2 = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                    userName2.getClass();
                    char[] password2 = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                    password2.getClass();
                    String str8 = new String(password2);
                    str3 = (String) challenge.f11960b.get(HttpAuthHeader.Parameters.Charset);
                    if (str3 != null) {
                        charsetForName = Charset.forName(str3);
                        charsetForName.getClass();
                    } else {
                        charsetForName = C2542my.f10868e;
                    }
                    charsetForName.getClass();
                    C1545hu.Companion.getClass();
                    byte[] bytes2 = (userName2 + ':' + str8).getBytes(charsetForName);
                    bytes2.getClass();
                    String strConcat2 = "Basic ".concat(new C1545hu(bytes2).mo3211a());
                    Request.Builder builderM8233a2 = request.m8233a();
                    builderM8233a2.m8234a(str2, strConcat2);
                    return new Request(builderM8233a2);
                }
            }
        }
        return null;
    }
}
