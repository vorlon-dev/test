package io.ktor.network.sockets;

import io.ktor.network.selector.SelectorManager;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.n91;
import p000.rd2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class TcpSocketBuilder implements Configurable<TcpSocketBuilder, SocketOptions.PeerSocketOptions> {
    private SocketOptions.PeerSocketOptions options;
    private final SelectorManager selector;

    public TcpSocketBuilder(SelectorManager selectorManager, SocketOptions.PeerSocketOptions peerSocketOptions) {
        selectorManager.getClass();
        peerSocketOptions.getClass();
        this.selector = selectorManager;
        this.options = peerSocketOptions;
    }

    public static /* synthetic */ Object bind$default(TcpSocketBuilder tcpSocketBuilder, String str, int i, n91 n91Var, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "0.0.0.0";
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            n91Var = new rd2(21);
        }
        return tcpSocketBuilder.bind(str, i, n91Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$1(SocketOptions.AcceptorOptions acceptorOptions) {
        acceptorOptions.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$3(SocketOptions.AcceptorOptions acceptorOptions) {
        acceptorOptions.getClass();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object connect$default(TcpSocketBuilder tcpSocketBuilder, String str, int i, n91 n91Var, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            n91Var = new rd2(18);
        }
        return tcpSocketBuilder.connect(str, i, n91Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit connect$lambda$0(SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
        tCPClientSocketOptions.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit connect$lambda$2(SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
        tCPClientSocketOptions.getClass();
        return Unit.INSTANCE;
    }

    public final Object bind(SocketAddress socketAddress, n91 n91Var, Continuation<? super ServerSocket> continuation) {
        SelectorManager selectorManager = this.selector;
        SocketOptions.AcceptorOptions acceptorOptionsTcpAccept$ktor_network = getOptions().tcpAccept$ktor_network();
        n91Var.invoke(acceptorOptionsTcpAccept$ktor_network);
        return ConnectUtilsJvmKt.tcpBind(selectorManager, socketAddress, acceptorOptionsTcpAccept$ktor_network, continuation);
    }

    @Override // io.ktor.network.sockets.Configurable
    public TcpSocketBuilder configure(n91 n91Var) {
        return (TcpSocketBuilder) Configurable.DefaultImpls.configure(this, n91Var);
    }

    public final Object connect(SocketAddress socketAddress, n91 n91Var, Continuation<? super Socket> continuation) {
        SelectorManager selectorManager = this.selector;
        SocketOptions.TCPClientSocketOptions tCPClientSocketOptionsTcpConnect$ktor_network = getOptions().tcpConnect$ktor_network();
        n91Var.invoke(tCPClientSocketOptionsTcpConnect$ktor_network);
        return ConnectUtilsJvmKt.tcpConnect(selectorManager, socketAddress, tCPClientSocketOptionsTcpConnect$ktor_network, continuation);
    }

    @Override // io.ktor.network.sockets.Configurable
    public SocketOptions.PeerSocketOptions getOptions() {
        return this.options;
    }

    @Override // io.ktor.network.sockets.Configurable
    public void setOptions(SocketOptions.PeerSocketOptions peerSocketOptions) {
        peerSocketOptions.getClass();
        this.options = peerSocketOptions;
    }

    public static /* synthetic */ Object connect$default(TcpSocketBuilder tcpSocketBuilder, SocketAddress socketAddress, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            n91Var = new rd2(20);
        }
        return tcpSocketBuilder.connect(socketAddress, n91Var, continuation);
    }

    public final Object bind(String str, int i, n91 n91Var, Continuation<? super ServerSocket> continuation) {
        return bind(new InetSocketAddress(str, i), n91Var, continuation);
    }

    public final Object connect(String str, int i, n91 n91Var, Continuation<? super Socket> continuation) {
        return connect(new InetSocketAddress(str, i), n91Var, continuation);
    }

    public static /* synthetic */ Object bind$default(TcpSocketBuilder tcpSocketBuilder, SocketAddress socketAddress, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            socketAddress = null;
        }
        if ((i & 2) != 0) {
            n91Var = new rd2(19);
        }
        return tcpSocketBuilder.bind(socketAddress, n91Var, continuation);
    }
}
