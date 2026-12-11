package io.ktor.network.sockets;

import io.ktor.network.selector.SelectorManager;
import kotlin.Unit;
import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class BuildersKt {
    public static final SocketBuilder aSocket(SelectorManager selectorManager) {
        selectorManager.getClass();
        return new SocketBuilder(selectorManager, SocketOptions.Companion.create$ktor_network());
    }

    public static final <T extends Configurable<? extends T, ?>> T tcpNoDelay(T t) {
        t.getClass();
        return (T) t.configure(new n91() { // from class: io.ktor.network.sockets.BuildersKt.tcpNoDelay.1
            public final void invoke(SocketOptions socketOptions) {
                socketOptions.getClass();
                if (socketOptions instanceof SocketOptions.TCPClientSocketOptions) {
                    ((SocketOptions.TCPClientSocketOptions) socketOptions).setNoDelay(true);
                }
            }

            @Override // p000.n91
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SocketOptions) obj);
                return Unit.INSTANCE;
            }
        });
    }
}
