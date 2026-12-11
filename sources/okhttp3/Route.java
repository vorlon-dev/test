package okhttp3;

import io.ktor.sse.ServerSentEventKt;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import okhttp3.internal._HostnamesCommonKt;
import p000.nz1;
import p000.o74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Route {

    /* JADX INFO: renamed from: a */
    public final Address f12177a;

    /* JADX INFO: renamed from: b */
    public final Proxy f12178b;

    /* JADX INFO: renamed from: c */
    public final InetSocketAddress f12179c;

    public Route(Address address, Proxy proxy, InetSocketAddress inetSocketAddress) {
        address.getClass();
        inetSocketAddress.getClass();
        this.f12177a = address;
        this.f12178b = proxy;
        this.f12179c = inetSocketAddress;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Route)) {
            return false;
        }
        Route route = (Route) obj;
        return nz1.m7903b(route.f12177a, this.f12177a) && route.f12178b.equals(this.f12178b) && nz1.m7903b(route.f12179c, this.f12179c);
    }

    public final int hashCode() {
        return this.f12179c.hashCode() + ((this.f12178b.hashCode() + ((this.f12177a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        String hostAddress;
        StringBuilder sb = new StringBuilder();
        Address address = this.f12177a;
        HttpUrl httpUrl = address.f11911i;
        HttpUrl httpUrl2 = address.f11911i;
        String str = httpUrl.f12027d;
        InetSocketAddress inetSocketAddress = this.f12179c;
        InetAddress address2 = inetSocketAddress.getAddress();
        String strM8255b = (address2 == null || (hostAddress = address2.getHostAddress()) == null) ? null : _HostnamesCommonKt.m8255b(hostAddress);
        if (o74.m7976W0(str, ':')) {
            sb.append("[");
            sb.append(str);
            sb.append("]");
        } else {
            sb.append(str);
        }
        if (httpUrl2.f12028e != inetSocketAddress.getPort() || str.equals(strM8255b)) {
            sb.append(ServerSentEventKt.COLON);
            sb.append(httpUrl2.f12028e);
        }
        if (!str.equals(strM8255b)) {
            if (this.f12178b.equals(Proxy.NO_PROXY)) {
                sb.append(" at ");
            } else {
                sb.append(" via proxy ");
            }
            if (strM8255b == null) {
                sb.append("<unresolved>");
            } else if (o74.m7976W0(strM8255b, ':')) {
                sb.append("[");
                sb.append(strM8255b);
                sb.append("]");
            } else {
                sb.append(strM8255b);
            }
            sb.append(ServerSentEventKt.COLON);
            sb.append(inetSocketAddress.getPort());
        }
        return sb.toString();
    }
}
