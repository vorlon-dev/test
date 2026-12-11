package io.ktor.network.sockets;

import io.ktor.network.selector.SelectInterest;
import io.ktor.network.selector.SelectorManager;
import io.ktor.network.util.PoolsKt;
import io.ktor.utils.p007io.core.BytePacketBuilderExtensions_jvmKt;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2757rs;
import p000.EnumC2805ss;
import p000.ba1;
import p000.cj0;
import p000.in0;
import p000.kh0;
import p000.kj0;
import p000.nw3;
import p000.og3;
import p000.pd6;
import p000.pl3;
import p000.sa0;
import p000.vx5;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DatagramSocketImpl extends NIOSocketImpl<DatagramChannel> implements BoundDatagramSocket, ConnectedDatagramSocket {
    private final DatagramChannel channel;
    private final pl3 receiver;
    private final nw3 sender;

    /* JADX INFO: renamed from: io.ktor.network.sockets.DatagramSocketImpl$receiveSuspend$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.network.sockets.DatagramSocketImpl", m6770f = "DatagramSocketImpl.kt", m6771l = {90}, m6772m = "receiveSuspend")
    public static final class C19991 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C19991(Continuation<? super C19991> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DatagramSocketImpl.this.receiveSuspend(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatagramSocketImpl(DatagramChannel datagramChannel, SelectorManager selectorManager) {
        super(datagramChannel, selectorManager, PoolsKt.getDefaultDatagramByteBufferPool(), null, 8, null);
        datagramChannel.getClass();
        selectorManager.getClass();
        this.channel = datagramChannel;
        this.sender = new DatagramSendChannel(getChannel(), this);
        kj0 kj0Var = in0.f7320a;
        cj0 cj0Var = cj0.f2297b;
        ba1 datagramSocketImpl$receiver$1 = new DatagramSocketImpl$receiver$1(this, null);
        og3 og3Var = new og3(vx5.m10770i(this, cj0Var), pd6.m8854a(0, EnumC2805ss.f15665a, 4), true, true);
        og3Var.m10544Q(sa0.f15290a, og3Var, datagramSocketImpl$receiver$1);
        this.receiver = og3Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object receiveImpl(Continuation<? super Datagram> continuation) {
        ByteBuffer byteBufferBorrow = PoolsKt.getDefaultDatagramByteBufferPool().borrow();
        try {
            java.net.SocketAddress socketAddressReceive = getChannel().receive(byteBufferBorrow);
            if (socketAddressReceive == null) {
                return receiveSuspend(byteBufferBorrow, continuation);
            }
            interestOp(SelectInterest.READ, false);
            byteBufferBorrow.flip();
            C2757rs c2757rs = new C2757rs();
            BytePacketBuilderExtensions_jvmKt.writeFully(c2757rs, byteBufferBorrow);
            Datagram datagram = new Datagram(c2757rs, JavaSocketAddressUtilsKt.toSocketAddress(socketAddressReceive));
            PoolsKt.getDefaultDatagramByteBufferPool().recycle(byteBufferBorrow);
            return datagram;
        } catch (Throwable th) {
            PoolsKt.getDefaultDatagramByteBufferPool().recycle(byteBufferBorrow);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0050 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004e -> B:26:0x0051). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object receiveSuspend(java.nio.ByteBuffer r5, kotlin.coroutines.Continuation<? super io.ktor.network.sockets.Datagram> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof io.ktor.network.sockets.DatagramSocketImpl.C19991
            if (r0 == 0) goto L13
            r0 = r6
            io.ktor.network.sockets.DatagramSocketImpl$receiveSuspend$1 r0 = (io.ktor.network.sockets.DatagramSocketImpl.C19991) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.network.sockets.DatagramSocketImpl$receiveSuspend$1 r0 = new io.ktor.network.sockets.DatagramSocketImpl$receiveSuspend$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L31
            java.lang.Object r4 = r0.L$1
            io.ktor.network.sockets.DatagramSocketImpl r4 = (io.ktor.network.sockets.DatagramSocketImpl) r4
            java.lang.Object r5 = r0.L$0
            java.nio.ByteBuffer r5 = (java.nio.ByteBuffer) r5
            kotlin.AbstractC2425a.m6890b(r6)
            goto L51
        L31:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r4)
            r4 = 0
            return r4
        L38:
            kotlin.AbstractC2425a.m6890b(r6)
        L3b:
            io.ktor.network.selector.SelectInterest r6 = io.ktor.network.selector.SelectInterest.READ
            r4.interestOp(r6, r3)
            io.ktor.network.selector.SelectorManager r2 = r4.getSelector()
            r0.L$0 = r5
            r0.L$1 = r4
            r0.label = r3
            java.lang.Object r6 = r2.select(r4, r6, r0)
            if (r6 != r1) goto L51
            return r1
        L51:
            java.nio.channels.DatagramChannel r6 = r4.getChannel()     // Catch: java.lang.Throwable -> L7e
            java.net.SocketAddress r6 = r6.receive(r5)     // Catch: java.lang.Throwable -> L7e
            if (r6 != 0) goto L5c
            goto L3b
        L5c:
            io.ktor.network.selector.SelectInterest r0 = io.ktor.network.selector.SelectInterest.READ
            r1 = 0
            r4.interestOp(r0, r1)
            r5.flip()
            rs r4 = new rs
            r4.<init>()
            io.ktor.utils.p007io.core.BytePacketBuilderExtensions_jvmKt.writeFully(r4, r5)
            io.ktor.network.sockets.SocketAddress r6 = io.ktor.network.sockets.JavaSocketAddressUtilsKt.toSocketAddress(r6)
            io.ktor.network.sockets.Datagram r0 = new io.ktor.network.sockets.Datagram
            r0.<init>(r4, r6)
            io.ktor.utils.io.pool.ObjectPool r4 = io.ktor.network.util.PoolsKt.getDefaultDatagramByteBufferPool()
            r4.recycle(r5)
            return r0
        L7e:
            r4 = move-exception
            io.ktor.utils.io.pool.ObjectPool r6 = io.ktor.network.util.PoolsKt.getDefaultDatagramByteBufferPool()
            r6.recycle(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.DatagramSocketImpl.receiveSuspend(java.nio.ByteBuffer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // io.ktor.network.sockets.SocketBase, io.ktor.network.selector.SelectableBase, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.receiver.cancel(null);
        super.close();
        this.sender.close(null);
    }

    @Override // io.ktor.network.sockets.DatagramReadChannel
    public pl3 getIncoming() {
        return this.receiver;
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

    @Override // io.ktor.network.sockets.DatagramWriteChannel
    public nw3 getOutgoing() {
        return this.sender;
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

    @Override // io.ktor.network.sockets.DatagramReadChannel
    public Object receive(Continuation<? super Datagram> continuation) {
        return BoundDatagramSocket.DefaultImpls.receive(this, continuation);
    }

    @Override // io.ktor.network.sockets.DatagramWriteChannel
    public Object send(Datagram datagram, Continuation<? super Unit> continuation) {
        return BoundDatagramSocket.DefaultImpls.send(this, datagram, continuation);
    }

    @Override // io.ktor.network.sockets.NIOSocketImpl, io.ktor.network.selector.Selectable
    public DatagramChannel getChannel() {
        return this.channel;
    }

    private static /* synthetic */ void getReceiver$annotations() {
    }
}
