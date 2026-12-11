package io.ktor.network.sockets;

import io.ktor.utils.p007io.core.ByteReadPacketKt;
import p000.i44;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Datagram {
    private final SocketAddress address;
    private final i44 packet;

    public Datagram(i44 i44Var, SocketAddress socketAddress) {
        i44Var.getClass();
        socketAddress.getClass();
        this.packet = i44Var;
        this.address = socketAddress;
        if (ByteReadPacketKt.getRemaining(i44Var) <= 65535) {
            return;
        }
        throw new IllegalArgumentException(("Datagram size limit exceeded: " + ByteReadPacketKt.getRemaining(i44Var) + " of possible 65535").toString());
    }

    public final SocketAddress getAddress() {
        return this.address;
    }

    public final i44 getPacket() {
        return this.packet;
    }
}
