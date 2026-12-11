package io.ktor.network.sockets;

import io.ktor.network.selector.SelectInterest;
import io.ktor.network.selector.SelectorManager;
import java.io.IOException;
import java.net.InetAddress;
import java.nio.channels.SocketChannel;
import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.nz1;
import p000.si0;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SocketImpl<S extends SocketChannel> extends NIOSocketImpl<S> implements Socket {
    private final S channel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocketImpl(S s, SelectorManager selectorManager, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
        super(s, selectorManager, null, tCPClientSocketOptions);
        s.getClass();
        selectorManager.getClass();
        this.channel = s;
        if (getChannel().isBlocking()) {
            C0522cg.m1952l("Channel need to be configured as non-blocking.");
            throw null;
        }
    }

    private final boolean inetSelfConnect() {
        String hostAddress;
        InetAddress address;
        InetAddress address2;
        String hostAddress2;
        InetAddress address3;
        java.net.SocketAddress localAddress = JavaSocketOptionsKt.getJava7NetworkApisAvailable() ? getChannel().getLocalAddress() : getChannel().socket().getLocalSocketAddress();
        java.net.SocketAddress remoteAddress = JavaSocketOptionsKt.getJava7NetworkApisAvailable() ? getChannel().getRemoteAddress() : getChannel().socket().getRemoteSocketAddress();
        if (localAddress == null || remoteAddress == null) {
            C0522cg.m1953m("localAddress and remoteAddress should not be null.");
            return false;
        }
        java.net.InetSocketAddress inetSocketAddress = localAddress instanceof java.net.InetSocketAddress ? (java.net.InetSocketAddress) localAddress : null;
        java.net.InetSocketAddress inetSocketAddress2 = remoteAddress instanceof java.net.InetSocketAddress ? (java.net.InetSocketAddress) remoteAddress : null;
        if (inetSocketAddress == null && inetSocketAddress2 == null) {
            return false;
        }
        String str = "";
        if (inetSocketAddress == null || (address3 = inetSocketAddress.getAddress()) == null || (hostAddress = address3.getHostAddress()) == null) {
            hostAddress = "";
        }
        if (inetSocketAddress2 != null && (address2 = inetSocketAddress2.getAddress()) != null && (hostAddress2 = address2.getHostAddress()) != null) {
            str = hostAddress2;
        }
        return nz1.m7903b(inetSocketAddress != null ? Integer.valueOf(inetSocketAddress.getPort()) : null, inetSocketAddress2 != null ? Integer.valueOf(inetSocketAddress2.getPort()) : null) && (((inetSocketAddress2 == null || (address = inetSocketAddress2.getAddress()) == null) ? false : address.isAnyLocalAddress()) || hostAddress.equals(str));
    }

    private final void wantConnect(boolean z) {
        interestOp(SelectInterest.CONNECT, z);
    }

    public static /* synthetic */ void wantConnect$default(SocketImpl socketImpl, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        socketImpl.wantConnect(z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object connect$ktor_network(java.net.SocketAddress socketAddress, Continuation<? super Socket> continuation) throws IOException {
        SocketImpl$connect$1 socketImpl$connect$1;
        if (continuation instanceof SocketImpl$connect$1) {
            socketImpl$connect$1 = (SocketImpl$connect$1) continuation;
            int i = socketImpl$connect$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                socketImpl$connect$1.label = i - Integer.MIN_VALUE;
            } else {
                socketImpl$connect$1 = new SocketImpl$connect$1(this, continuation);
            }
        } else {
            socketImpl$connect$1 = new SocketImpl$connect$1(this, continuation);
        }
        Object obj = socketImpl$connect$1.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = socketImpl$connect$1.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            if (getChannel().connect(socketAddress)) {
                return this;
            }
            wantConnect(true);
            SelectorManager selector = getSelector();
            SelectInterest selectInterest = SelectInterest.CONNECT;
            socketImpl$connect$1.label = 1;
            if (selector.select(this, selectInterest, socketImpl$connect$1) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1 && i2 != 2) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC2425a.m6890b(obj);
        while (true) {
            if (!getChannel().finishConnect()) {
                wantConnect(true);
                SelectorManager selector2 = getSelector();
                SelectInterest selectInterest2 = SelectInterest.CONNECT;
                socketImpl$connect$1.label = 2;
                if (selector2.select(this, selectInterest2, socketImpl$connect$1) == coroutine_suspended) {
                    break;
                }
            } else {
                if (!inetSelfConnect()) {
                    wantConnect(false);
                    return this;
                }
                if (JavaSocketOptionsKt.getJava7NetworkApisAvailable()) {
                    getChannel().close();
                } else {
                    getChannel().socket().close();
                }
            }
        }
        return coroutine_suspended;
    }

    @Override // io.ktor.network.sockets.ABoundSocket
    public SocketAddress getLocalAddress() {
        SocketAddress socketAddress;
        java.net.SocketAddress localAddress = JavaSocketOptionsKt.getJava7NetworkApisAvailable() ? getChannel().getLocalAddress() : getChannel().socket().getLocalSocketAddress();
        if (localAddress != null && (socketAddress = JavaSocketAddressUtilsKt.toSocketAddress(localAddress)) != null) {
            return socketAddress;
        }
        C0522cg.m1953m("Channel is not yet bound");
        return null;
    }

    @Override // io.ktor.network.sockets.AConnectedSocket
    public SocketAddress getRemoteAddress() {
        SocketAddress socketAddress;
        java.net.SocketAddress remoteAddress = JavaSocketOptionsKt.getJava7NetworkApisAvailable() ? getChannel().getRemoteAddress() : getChannel().socket().getRemoteSocketAddress();
        if (remoteAddress != null && (socketAddress = JavaSocketAddressUtilsKt.toSocketAddress(remoteAddress)) != null) {
            return socketAddress;
        }
        C0522cg.m1953m("Channel is not yet connected");
        return null;
    }

    @Override // io.ktor.network.sockets.NIOSocketImpl, io.ktor.network.selector.Selectable
    public S getChannel() {
        return this.channel;
    }

    public /* synthetic */ SocketImpl(SocketChannel socketChannel, SelectorManager selectorManager, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, int i, si0 si0Var) {
        this(socketChannel, selectorManager, (i & 4) != 0 ? null : tCPClientSocketOptions);
    }
}
