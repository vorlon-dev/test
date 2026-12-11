package io.ktor.network.sockets;

import androidx.media3.extractor.p003ts.TsExtractor;
import io.ktor.network.util.PoolsKt;
import io.ktor.utils.p007io.core.ByteReadPacketKt;
import io.ktor.utils.p007io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0497bx;
import p000.C0522cg;
import p000.C1289cx;
import p000.C1334dx;
import p000.C2757rs;
import p000.cj0;
import p000.dr2;
import p000.fr2;
import p000.gw3;
import p000.in0;
import p000.j54;
import p000.kh0;
import p000.kj0;
import p000.lu2;
import p000.n91;
import p000.nw3;
import p000.vz1;
import p000.xv3;
import p000.ym4;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DatagramSendChannel implements nw3 {
    private final DatagramChannel channel;
    private volatile /* synthetic */ int closed;
    private volatile /* synthetic */ Object closedCause;
    private final dr2 lock;
    private volatile /* synthetic */ Object onCloseHandler;
    private final DatagramSocketImpl socket;
    private static final /* synthetic */ AtomicReferenceFieldUpdater onCloseHandler$FU = AtomicReferenceFieldUpdater.newUpdater(DatagramSendChannel.class, Object.class, "onCloseHandler");
    private static final /* synthetic */ AtomicIntegerFieldUpdater closed$FU = AtomicIntegerFieldUpdater.newUpdater(DatagramSendChannel.class, "closed");

    /* JADX INFO: renamed from: io.ktor.network.sockets.DatagramSendChannel$send$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.network.sockets.DatagramSendChannel", m6770f = "DatagramSendChannel.kt", m6771l = {201, 95}, m6772m = "send")
    public static final class C19971 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C19971(Continuation<? super C19971> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DatagramSendChannel.this.send((Datagram) null, (Continuation<? super Unit>) this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.network.sockets.DatagramSendChannel$sendSuspend$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.network.sockets.DatagramSendChannel", m6770f = "DatagramSendChannel.kt", m6771l = {TsExtractor.TS_STREAM_TYPE_DTS_HD}, m6772m = "sendSuspend")
    public static final class C19981 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C19981(Continuation<? super C19981> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DatagramSendChannel.this.sendSuspend(null, null, this);
        }
    }

    public DatagramSendChannel(DatagramChannel datagramChannel, DatagramSocketImpl datagramSocketImpl) {
        datagramChannel.getClass();
        datagramSocketImpl.getClass();
        this.channel = datagramChannel;
        this.socket = datagramSocketImpl;
        this.onCloseHandler = null;
        this.closed = 0;
        this.closedCause = null;
        this.lock = new fr2();
    }

    private final void closeAndCheckHandler() {
        while (true) {
            n91 n91Var = (n91) this.onCloseHandler;
            if (n91Var != DatagramSendChannelKt.CLOSED_INVOKED) {
                if (n91Var == null) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = onCloseHandler$FU;
                    n91 n91Var2 = DatagramSendChannelKt.CLOSED;
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, null, n91Var2)) {
                        if (atomicReferenceFieldUpdater.get(this) != null) {
                        }
                    }
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = onCloseHandler$FU;
                n91 n91Var3 = DatagramSendChannelKt.CLOSED_INVOKED;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, n91Var, n91Var3)) {
                    if (atomicReferenceFieldUpdater2.get(this) != n91Var) {
                        C0522cg.m1952l("Failed requirement.");
                        return;
                    }
                }
                n91Var.invoke(this.closedCause);
                return;
            }
            return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0066  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0057 -> B:18:0x005a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object sendSuspend(java.nio.ByteBuffer r7, io.ktor.network.sockets.SocketAddress r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof io.ktor.network.sockets.DatagramSendChannel.C19981
            if (r0 == 0) goto L13
            r0 = r9
            io.ktor.network.sockets.DatagramSendChannel$sendSuspend$1 r0 = (io.ktor.network.sockets.DatagramSendChannel.C19981) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.network.sockets.DatagramSendChannel$sendSuspend$1 r0 = new io.ktor.network.sockets.DatagramSendChannel$sendSuspend$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L34
            java.lang.Object r7 = r0.L$1
            io.ktor.network.sockets.SocketAddress r7 = (io.ktor.network.sockets.SocketAddress) r7
            java.lang.Object r8 = r0.L$0
            java.nio.ByteBuffer r8 = (java.nio.ByteBuffer) r8
            kotlin.AbstractC2425a.m6890b(r9)
            r5 = r8
            r8 = r7
            r7 = r5
            goto L5a
        L34:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r6)
            r6 = 0
            return r6
        L3b:
            kotlin.AbstractC2425a.m6890b(r9)
        L3e:
            io.ktor.network.sockets.DatagramSocketImpl r9 = r6.socket
            io.ktor.network.selector.SelectInterest r2 = io.ktor.network.selector.SelectInterest.WRITE
            r9.interestOp(r2, r3)
            io.ktor.network.sockets.DatagramSocketImpl r9 = r6.socket
            io.ktor.network.selector.SelectorManager r9 = r9.getSelector()
            io.ktor.network.sockets.DatagramSocketImpl r4 = r6.socket
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r3
            java.lang.Object r9 = r9.select(r4, r2, r0)
            if (r9 != r1) goto L5a
            return r1
        L5a:
            java.nio.channels.DatagramChannel r9 = r6.channel
            java.net.SocketAddress r2 = io.ktor.network.sockets.JavaSocketAddressUtilsKt.toJavaAddress(r8)
            int r9 = r9.send(r7, r2)
            if (r9 == 0) goto L3e
            io.ktor.network.sockets.DatagramSocketImpl r6 = r6.socket
            io.ktor.network.selector.SelectInterest r7 = io.ktor.network.selector.SelectInterest.WRITE
            r8 = 0
            r6.interestOp(r7, r8)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.DatagramSendChannel.sendSuspend(java.nio.ByteBuffer, io.ktor.network.sockets.SocketAddress, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // p000.nw3
    public boolean close(Throwable th) {
        if (!closed$FU.compareAndSet(this, 0, 1)) {
            return false;
        }
        this.closedCause = th;
        if (!this.socket.isClosed()) {
            this.socket.close();
        }
        closeAndCheckHandler();
        return true;
    }

    public final DatagramChannel getChannel() {
        return this.channel;
    }

    public gw3 getOnSend() {
        throw new lu2("An operation is not implemented: [DatagramSendChannel] doesn't support [onSend] select clause");
    }

    public final DatagramSocketImpl getSocket() {
        return this.socket;
    }

    @Override // p000.nw3
    public void invokeOnClose(n91 n91Var) {
        n91Var.getClass();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = onCloseHandler$FU;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, null, n91Var)) {
            if (atomicReferenceFieldUpdater.get(this) != null) {
                if (this.onCloseHandler != DatagramSendChannelKt.CLOSED) {
                    DatagramSendChannelKt.failInvokeOnClose((n91) this.onCloseHandler);
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = onCloseHandler$FU;
                n91 n91Var2 = DatagramSendChannelKt.CLOSED;
                n91 n91Var3 = DatagramSendChannelKt.CLOSED_INVOKED;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, n91Var2, n91Var3)) {
                    if (atomicReferenceFieldUpdater2.get(this) != n91Var2) {
                        C0522cg.m1952l("Failed requirement.");
                        return;
                    }
                }
                n91Var.invoke(this.closedCause);
                return;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [boolean, int] */
    @Override // p000.nw3
    public boolean isClosedForSend() {
        return this.closed;
    }

    public boolean offer(Datagram datagram) throws Throwable {
        Object objMo12216trySendJP2dKIU = mo12216trySendJP2dKIU((Object) datagram);
        if (!(objMo12216trySendJP2dKIU instanceof C1289cx)) {
            return true;
        }
        Throwable thM3229a = C1334dx.m3229a(objMo12216trySendJP2dKIU);
        if (thM3229a == null) {
            return false;
        }
        int i = j54.f8192a;
        throw thM3229a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object send(Datagram datagram, Continuation<? super Unit> continuation) throws Throwable {
        C19971 c19971;
        Datagram datagram2;
        dr2 dr2Var;
        Throwable th;
        dr2 dr2Var2;
        if (continuation instanceof C19971) {
            c19971 = (C19971) continuation;
            int i = c19971.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c19971.label = i - Integer.MIN_VALUE;
            } else {
                c19971 = new C19971(continuation);
            }
        } else {
            c19971 = new C19971(continuation);
        }
        Object obj = c19971.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c19971.label;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                dr2 dr2Var3 = this.lock;
                c19971.L$0 = datagram;
                c19971.L$1 = dr2Var3;
                c19971.label = 1;
                fr2 fr2Var = (fr2) dr2Var3;
                if (fr2Var.m3855d(c19971) != coroutine_suspended) {
                    datagram2 = datagram;
                    dr2Var = fr2Var;
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                dr2Var2 = (dr2) c19971.L$0;
                try {
                    AbstractC2425a.m6890b(obj);
                    Unit unit = Unit.INSTANCE;
                    ((fr2) dr2Var2).m3857f(null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    ((fr2) dr2Var2).m3857f(null);
                    throw th;
                }
            }
            dr2Var = (dr2) c19971.L$1;
            datagram2 = (Datagram) c19971.L$0;
            AbstractC2425a.m6890b(obj);
            kj0 kj0Var = in0.f7320a;
            cj0 cj0Var = cj0.f2297b;
            DatagramSendChannel$send$2$1 datagramSendChannel$send$2$1 = new DatagramSendChannel$send$2$1(datagram2, this, null);
            c19971.L$0 = dr2Var;
            c19971.L$1 = null;
            c19971.label = 2;
            if (ym4.m11678K(cj0Var, datagramSendChannel$send$2$1, c19971) != coroutine_suspended) {
                dr2Var2 = dr2Var;
                Unit unit2 = Unit.INSTANCE;
                ((fr2) dr2Var2).m3857f(null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            dr2 dr2Var4 = dr2Var;
            th = th3;
            dr2Var2 = dr2Var4;
            ((fr2) dr2Var2).m3857f(null);
            throw th;
        }
    }

    @Override // p000.nw3
    /* JADX INFO: renamed from: trySend-JP2dKIU, reason: not valid java name and merged with bridge method [inline-methods] */
    public Object mo12216trySendJP2dKIU(Datagram datagram) {
        boolean z;
        datagram.getClass();
        if (!((fr2) this.lock).m3856e()) {
            C1334dx.Companion.getClass();
            return C1334dx.f3939b;
        }
        try {
            long remaining = ByteReadPacketKt.getRemaining(datagram.getPacket());
            C2757rs c2757rsMo4808a = datagram.getPacket().mo4808a();
            if (c2757rsMo4808a.mo4810e()) {
                throw new IllegalArgumentException("Buffer is empty");
            }
            xv3 xv3Var = c2757rsMo4808a.f14973a;
            xv3Var.getClass();
            byte[] bArr = xv3Var.f19216a;
            int i = xv3Var.f19217b;
            ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(bArr, i, xv3Var.f19218c - i).slice().asReadOnlyBuffer();
            byteBufferAsReadOnlyBuffer.getClass();
            if (byteBufferAsReadOnlyBuffer.remaining() < remaining) {
                z = true;
            } else {
                z = false;
                if (this.channel.send(byteBufferAsReadOnlyBuffer, JavaSocketAddressUtilsKt.toJavaAddress(datagram.getAddress())) == 0) {
                    byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.limit());
                } else {
                    byteBufferAsReadOnlyBuffer.position(0);
                }
            }
            int iPosition = byteBufferAsReadOnlyBuffer.position();
            if (iPosition != 0) {
                if (iPosition < 0) {
                    throw new IllegalStateException("Returned negative read bytes count");
                }
                if (iPosition > xv3Var.m11419b()) {
                    throw new IllegalStateException("Returned too many bytes");
                }
                c2757rsMo4808a.skip(iPosition);
            }
            if (z) {
                ObjectPool<ByteBuffer> defaultDatagramByteBufferPool = PoolsKt.getDefaultDatagramByteBufferPool();
                ByteBuffer byteBufferBorrow = defaultDatagramByteBufferPool.borrow();
                try {
                    ByteBuffer byteBuffer = byteBufferBorrow;
                    DatagramSendChannelKt.writeMessageTo(datagram.getPacket().peek(), byteBuffer);
                    if (this.channel.send(byteBuffer, JavaSocketAddressUtilsKt.toJavaAddress(datagram.getAddress())) == 0) {
                        ByteReadPacketKt.discard$default(datagram.getPacket(), 0L, 1, null);
                    }
                    Unit unit = Unit.INSTANCE;
                    defaultDatagramByteBufferPool.recycle(byteBufferBorrow);
                } catch (Throwable th) {
                    defaultDatagramByteBufferPool.recycle(byteBufferBorrow);
                    throw th;
                }
            }
            ((fr2) this.lock).m3857f(null);
            C0497bx c0497bx = C1334dx.Companion;
            Unit unit2 = Unit.INSTANCE;
            c0497bx.getClass();
            return unit2;
        } catch (Throwable th2) {
            ((fr2) this.lock).m3857f(null);
            throw th2;
        }
    }

    public static /* synthetic */ void isClosedForSend$annotations() {
    }

    @Override // p000.nw3
    public /* bridge */ /* synthetic */ Object send(Object obj, Continuation continuation) {
        return send((Datagram) obj, (Continuation<? super Unit>) continuation);
    }
}
