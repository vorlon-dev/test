package io.ktor.network.sockets;

import kotlin.coroutines.Continuation;
import p000.pl3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface DatagramReadChannel {

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class DefaultImpls {
        public static Object receive(DatagramReadChannel datagramReadChannel, Continuation<? super Datagram> continuation) {
            return datagramReadChannel.getIncoming().receive(continuation);
        }
    }

    pl3 getIncoming();

    Object receive(Continuation<? super Datagram> continuation);
}
