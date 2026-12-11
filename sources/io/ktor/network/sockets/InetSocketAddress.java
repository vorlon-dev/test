package io.ktor.network.sockets;

import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InetSocketAddress extends SocketAddress {
    private final java.net.InetSocketAddress address;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InetSocketAddress(String str, int i) {
        this(new java.net.InetSocketAddress(str, i));
        str.getClass();
    }

    public static /* synthetic */ InetSocketAddress copy$default(InetSocketAddress inetSocketAddress, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = inetSocketAddress.getHostname();
        }
        if ((i2 & 2) != 0) {
            i = inetSocketAddress.getPort();
        }
        return inetSocketAddress.copy(str, i);
    }

    public final String component1() {
        return getHostname();
    }

    public final int component2() {
        return getPort();
    }

    public final InetSocketAddress copy(String str, int i) {
        str.getClass();
        return new InetSocketAddress(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!InetSocketAddress.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        return nz1.m7903b(getAddress$ktor_network(), ((InetSocketAddress) obj).getAddress$ktor_network());
    }

    public final String getHostname() {
        String hostName = getAddress$ktor_network().getHostName();
        hostName.getClass();
        return hostName;
    }

    public final int getPort() {
        return getAddress$ktor_network().getPort();
    }

    public int hashCode() {
        return getAddress$ktor_network().hashCode();
    }

    public String toString() {
        String string = getAddress$ktor_network().toString();
        string.getClass();
        return string;
    }

    @Override // io.ktor.network.sockets.SocketAddress
    public java.net.InetSocketAddress getAddress$ktor_network() {
        return this.address;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InetSocketAddress(java.net.InetSocketAddress inetSocketAddress) {
        super(null);
        inetSocketAddress.getClass();
        this.address = inetSocketAddress;
    }
}
