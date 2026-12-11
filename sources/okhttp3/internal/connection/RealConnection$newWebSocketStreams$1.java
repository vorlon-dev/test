package okhttp3.internal.connection;

import okhttp3.internal.p011ws.RealWebSocket;
import p000.InterfaceC0444at;
import p000.InterfaceC3105zs;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RealConnection$newWebSocketStreams$1 extends RealWebSocket.Streams {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Exchange f12387c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealConnection$newWebSocketStreams$1(Exchange exchange, InterfaceC0444at interfaceC0444at, InterfaceC3105zs interfaceC3105zs) {
        super(interfaceC0444at, interfaceC3105zs);
        this.f12387c = exchange;
    }

    /* JADX INFO: renamed from: b */
    public final void m8393b() {
        this.f12387c.f12321d.cancel();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f12387c.m8359a(true, true, null);
    }
}
