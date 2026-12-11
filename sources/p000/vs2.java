package p000;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vs2 extends ProxySelector {
    @Override // java.net.ProxySelector
    public final List select(URI uri) {
        ty4 ty4Var = ty4.f16606a;
        ty4.f16607b.getClass();
        Proxy proxy = Proxy.NO_PROXY;
        return proxy != null ? jd1.m6413S(proxy) : mr0.f10746a;
    }

    @Override // java.net.ProxySelector
    public final void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
    }
}
