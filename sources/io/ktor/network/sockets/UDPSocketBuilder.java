package io.ktor.network.sockets;

import io.ktor.network.selector.SelectorManager;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.n91;
import p000.rd2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class UDPSocketBuilder implements Configurable<UDPSocketBuilder, SocketOptions.UDPSocketOptions> {
    private SocketOptions.UDPSocketOptions options;
    private final SelectorManager selector;

    public UDPSocketBuilder(SelectorManager selectorManager, SocketOptions.UDPSocketOptions uDPSocketOptions) {
        selectorManager.getClass();
        uDPSocketOptions.getClass();
        this.selector = selectorManager;
        this.options = uDPSocketOptions;
    }

    public static /* synthetic */ Object bind$default(UDPSocketBuilder uDPSocketBuilder, String str, int i, n91 n91Var, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "0.0.0.0";
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            n91Var = new rd2(23);
        }
        return uDPSocketBuilder.bind(str, i, n91Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$0(SocketOptions.UDPSocketOptions uDPSocketOptions) {
        uDPSocketOptions.getClass();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$1(SocketOptions.UDPSocketOptions uDPSocketOptions) {
        uDPSocketOptions.getClass();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object connect$default(UDPSocketBuilder uDPSocketBuilder, SocketAddress socketAddress, SocketAddress socketAddress2, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            socketAddress2 = null;
        }
        if ((i & 4) != 0) {
            n91Var = new rd2(25);
        }
        return uDPSocketBuilder.connect(socketAddress, socketAddress2, n91Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit connect$lambda$2(SocketOptions.UDPSocketOptions uDPSocketOptions) {
        uDPSocketOptions.getClass();
        return Unit.INSTANCE;
    }

    public final Object bind(SocketAddress socketAddress, n91 n91Var, Continuation<? super BoundDatagramSocket> continuation) {
        SelectorManager selectorManager = this.selector;
        SocketOptions.UDPSocketOptions uDPSocketOptionsUdp$ktor_network = getOptions().udp$ktor_network();
        n91Var.invoke(uDPSocketOptionsUdp$ktor_network);
        return UDPSocketBuilderJvmKt.udpBind(selectorManager, socketAddress, uDPSocketOptionsUdp$ktor_network, continuation);
    }

    @Override // io.ktor.network.sockets.Configurable
    public UDPSocketBuilder configure(n91 n91Var) {
        return (UDPSocketBuilder) Configurable.DefaultImpls.configure(this, n91Var);
    }

    public final Object connect(SocketAddress socketAddress, SocketAddress socketAddress2, n91 n91Var, Continuation<? super ConnectedDatagramSocket> continuation) {
        SelectorManager selectorManager = this.selector;
        SocketOptions.UDPSocketOptions uDPSocketOptionsUdp$ktor_network = getOptions().udp$ktor_network();
        n91Var.invoke(uDPSocketOptionsUdp$ktor_network);
        return UDPSocketBuilderJvmKt.udpConnect(selectorManager, socketAddress, socketAddress2, uDPSocketOptionsUdp$ktor_network, continuation);
    }

    @Override // io.ktor.network.sockets.Configurable
    public SocketOptions.UDPSocketOptions getOptions() {
        return this.options;
    }

    @Override // io.ktor.network.sockets.Configurable
    public void setOptions(SocketOptions.UDPSocketOptions uDPSocketOptions) {
        uDPSocketOptions.getClass();
        this.options = uDPSocketOptions;
    }

    public final Object bind(String str, int i, n91 n91Var, Continuation<? super BoundDatagramSocket> continuation) {
        return bind(new InetSocketAddress(str, i), n91Var, continuation);
    }

    public static /* synthetic */ Object bind$default(UDPSocketBuilder uDPSocketBuilder, SocketAddress socketAddress, n91 n91Var, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            socketAddress = null;
        }
        if ((i & 2) != 0) {
            n91Var = new rd2(24);
        }
        return uDPSocketBuilder.bind(socketAddress, n91Var, continuation);
    }
}
