package io.ktor.network.sockets;

import io.ktor.utils.p007io.ByteChannel;
import io.ktor.utils.p007io.WriterJob;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface AReadable {
    WriterJob attachForReading(ByteChannel byteChannel);
}
