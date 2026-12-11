package io.ktor.network.sockets;

import io.ktor.network.selector.SelectorManager;
import io.ktor.utils.p007io.ReaderJob;
import io.ktor.utils.p007io.WriterJob;
import io.ktor.utils.p007io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SelectableChannel;
import java.nio.channels.WritableByteChannel;
import p000.jr0;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class NIOSocketImpl<S extends SelectableChannel & ByteChannel> extends SocketBase implements ReadWriteSocket {
    private final S channel;
    private final ObjectPool<ByteBuffer> pool;
    private final SelectorManager selector;
    private final SocketOptions.TCPClientSocketOptions socketOptions;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NIOSocketImpl(S s, SelectorManager selectorManager, ObjectPool<ByteBuffer> objectPool, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
        super(jr0.f8629a);
        s.getClass();
        selectorManager.getClass();
        this.channel = s;
        this.selector = selectorManager;
        this.pool = objectPool;
        this.socketOptions = tCPClientSocketOptions;
    }

    @Override // io.ktor.network.sockets.SocketBase
    public Throwable actualClose$ktor_network() {
        try {
            getChannel().close();
            super.close();
            this.selector.notifyClosed(this);
            return null;
        } catch (Throwable th) {
            this.selector.notifyClosed(this);
            return th;
        }
    }

    @Override // io.ktor.network.sockets.SocketBase
    public final WriterJob attachForReadingImpl(io.ktor.utils.p007io.ByteChannel byteChannel) {
        byteChannel.getClass();
        return this.pool != null ? CIOReaderKt.attachForReadingImpl(this, byteChannel, (ReadableByteChannel) getChannel(), this, this.selector, this.pool, this.socketOptions) : CIOReaderKt.attachForReadingDirectImpl(this, byteChannel, (ReadableByteChannel) getChannel(), this, this.selector, this.socketOptions);
    }

    @Override // io.ktor.network.sockets.SocketBase
    public final ReaderJob attachForWritingImpl(io.ktor.utils.p007io.ByteChannel byteChannel) {
        byteChannel.getClass();
        return CIOWriterKt.attachForWritingDirectImpl(this, byteChannel, (WritableByteChannel) getChannel(), this, this.selector, this.socketOptions);
    }

    @Override // io.ktor.network.selector.Selectable
    public S getChannel() {
        return this.channel;
    }

    public final ObjectPool<ByteBuffer> getPool() {
        return this.pool;
    }

    public final SelectorManager getSelector() {
        return this.selector;
    }

    public /* synthetic */ NIOSocketImpl(SelectableChannel selectableChannel, SelectorManager selectorManager, ObjectPool objectPool, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, int i, si0 si0Var) {
        this(selectableChannel, selectorManager, objectPool, (i & 8) != 0 ? null : tCPClientSocketOptions);
    }
}
