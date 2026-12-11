package io.ktor.network.sockets;

import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteWriteChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Connection {
    private final ByteReadChannel input;
    private final ByteWriteChannel output;
    private final Socket socket;

    public Connection(Socket socket, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel) {
        socket.getClass();
        byteReadChannel.getClass();
        byteWriteChannel.getClass();
        this.socket = socket;
        this.input = byteReadChannel;
        this.output = byteWriteChannel;
    }

    public final ByteReadChannel getInput() {
        return this.input;
    }

    public final ByteWriteChannel getOutput() {
        return this.output;
    }

    public final Socket getSocket() {
        return this.socket;
    }
}
