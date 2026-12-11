package io.ktor.network.sockets;

import io.ktor.utils.p007io.ByteChannel;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteWriteChannel;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.f12;
import p000.kh0;
import p000.vz1;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SocketsKt {

    /* JADX INFO: renamed from: io.ktor.network.sockets.SocketsKt$awaitClosed$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.network.sockets.SocketsKt", m6770f = "Sockets.kt", m6771l = {46}, m6772m = "awaitClosed")
    public static final class C20011 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C20011(Continuation<? super C20011> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SocketsKt.awaitClosed(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object awaitClosed(ASocket aSocket, Continuation<? super Unit> continuation) {
        C20011 c20011;
        if (continuation instanceof C20011) {
            c20011 = (C20011) continuation;
            int i = c20011.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20011.label = i - Integer.MIN_VALUE;
            } else {
                c20011 = new C20011(continuation);
            }
        } else {
            c20011 = new C20011(continuation);
        }
        Object obj = c20011.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20011.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            f12 socketContext = aSocket.getSocketContext();
            c20011.L$0 = aSocket;
            c20011.label = 1;
            if (socketContext.join(c20011) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            aSocket = (ASocket) c20011.L$0;
            AbstractC2425a.m6890b(obj);
        }
        if (aSocket.getSocketContext().isCancelled()) {
            throw aSocket.getSocketContext().getCancellationException();
        }
        return Unit.INSTANCE;
    }

    public static final Connection connection(Socket socket) {
        socket.getClass();
        return new Connection(socket, openReadChannel(socket), openWriteChannel$default(socket, false, 1, null));
    }

    public static final int getPort(ServerSocket serverSocket) {
        serverSocket.getClass();
        return SocketAddressKt.port(serverSocket.getLocalAddress());
    }

    public static final boolean isClosed(ASocket aSocket) {
        aSocket.getClass();
        return aSocket.getSocketContext().isCompleted();
    }

    public static final ByteReadChannel openReadChannel(AReadable aReadable) {
        aReadable.getClass();
        ByteChannel byteChannel = new ByteChannel(false);
        aReadable.attachForReading(byteChannel);
        return byteChannel;
    }

    public static final ByteWriteChannel openWriteChannel(AWritable aWritable, boolean z) {
        aWritable.getClass();
        ByteChannel byteChannel = new ByteChannel(z);
        aWritable.attachForWriting(byteChannel);
        return byteChannel;
    }

    public static /* synthetic */ ByteWriteChannel openWriteChannel$default(AWritable aWritable, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return openWriteChannel(aWritable, z);
    }
}
