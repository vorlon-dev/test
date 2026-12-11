package okhttp3;

import androidx.webkit.ProxyConfig;
import java.io.EOFException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.internal._HostnamesCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.url._UrlKt;
import p000.C0522cg;
import p000.ba0;
import p000.n32;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Address {

    /* JADX INFO: renamed from: a */
    public final Dns f11903a;

    /* JADX INFO: renamed from: b */
    public final SocketFactory f11904b;

    /* JADX INFO: renamed from: c */
    public final SSLSocketFactory f11905c;

    /* JADX INFO: renamed from: d */
    public final HostnameVerifier f11906d;

    /* JADX INFO: renamed from: e */
    public final CertificatePinner f11907e;

    /* JADX INFO: renamed from: f */
    public final Authenticator f11908f;

    /* JADX INFO: renamed from: g */
    public final Proxy f11909g;

    /* JADX INFO: renamed from: h */
    public final ProxySelector f11910h;

    /* JADX INFO: renamed from: i */
    public final HttpUrl f11911i;

    /* JADX INFO: renamed from: j */
    public final List f11912j;

    /* JADX INFO: renamed from: k */
    public final List f11913k;

    public Address(String str, int i, Dns dns, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, CertificatePinner certificatePinner, Authenticator authenticator, Proxy proxy, List list, List list2, ProxySelector proxySelector) throws EOFException {
        str.getClass();
        dns.getClass();
        socketFactory.getClass();
        authenticator.getClass();
        list.getClass();
        list2.getClass();
        proxySelector.getClass();
        this.f11903a = dns;
        this.f11904b = socketFactory;
        this.f11905c = sSLSocketFactory;
        this.f11906d = hostnameVerifier;
        this.f11907e = certificatePinner;
        this.f11908f = authenticator;
        this.f11909g = proxy;
        this.f11910h = proxySelector;
        HttpUrl.Builder builder = new HttpUrl.Builder();
        String str2 = sSLSocketFactory != null ? ProxyConfig.MATCH_HTTPS : ProxyConfig.MATCH_HTTP;
        if (str2.equalsIgnoreCase(ProxyConfig.MATCH_HTTP)) {
            builder.f12032a = ProxyConfig.MATCH_HTTP;
        } else {
            if (!str2.equalsIgnoreCase(ProxyConfig.MATCH_HTTPS)) {
                C0522cg.m1952l("unexpected scheme: ".concat(str2));
                throw null;
            }
            builder.f12032a = ProxyConfig.MATCH_HTTPS;
        }
        String strM8255b = _HostnamesCommonKt.m8255b(_UrlKt.m8526c(0, 0, 7, str));
        if (strM8255b == null) {
            C0522cg.m1952l("unexpected host: ".concat(str));
            throw null;
        }
        builder.f12035d = strM8255b;
        if (1 > i || i >= 65536) {
            C0522cg.m1951k(n32.m7629e(i, "unexpected port: "));
            throw null;
        }
        builder.f12036e = i;
        this.f11911i = builder.m8222a();
        this.f11912j = _UtilJvmKt.m8282j(list);
        this.f11913k = _UtilJvmKt.m8282j(list2);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8162a(Address address) {
        address.getClass();
        return nz1.m7903b(this.f11903a, address.f11903a) && nz1.m7903b(this.f11908f, address.f11908f) && nz1.m7903b(this.f11912j, address.f11912j) && nz1.m7903b(this.f11913k, address.f11913k) && nz1.m7903b(this.f11910h, address.f11910h) && nz1.m7903b(this.f11909g, address.f11909g) && nz1.m7903b(this.f11905c, address.f11905c) && nz1.m7903b(this.f11906d, address.f11906d) && nz1.m7903b(this.f11907e, address.f11907e) && this.f11911i.f12028e == address.f11911i.f12028e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Address)) {
            return false;
        }
        Address address = (Address) obj;
        return nz1.m7903b(this.f11911i, address.f11911i) && m8162a(address);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f11907e) + ((Objects.hashCode(this.f11906d) + ((Objects.hashCode(this.f11905c) + ((Objects.hashCode(this.f11909g) + ((this.f11910h.hashCode() + n32.m7627c(this.f11913k, n32.m7627c(this.f11912j, (this.f11908f.hashCode() + ((this.f11903a.hashCode() + ba0.m1367f(527, 31, this.f11911i.f12031h)) * 31)) * 31, 31), 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Address{");
        HttpUrl httpUrl = this.f11911i;
        sb.append(httpUrl.f12027d);
        sb.append(':');
        sb.append(httpUrl.f12028e);
        sb.append(", ");
        Proxy proxy = this.f11909g;
        if (proxy != null) {
            str = "proxy=" + proxy;
        } else {
            str = "proxySelector=" + this.f11910h;
        }
        return ba0.m1379r(sb, str, '}');
    }
}
