package io.ktor.network.sockets;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p000.C0522cg;
import p000.nz1;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class UnixSocketAddress extends SocketAddress {
    private static final Companion Companion = new Companion(0 == true ? 1 : 0);
    private static final Class<?> unixDomainSocketAddressClass;
    private final java.net.SocketAddress address;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Class<?> cls = null;
        try {
            cls = Class.forName(SocketAddressJvmKt.UNIX_DOMAIN_SOCKET_ADDRESS_CLASS);
        } catch (ClassNotFoundException unused) {
        }
        unixDomainSocketAddressClass = cls;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UnixSocketAddress(String str) throws IllegalAccessException, InvocationTargetException {
        str.getClass();
        Object objInvoke = Companion.checkSupportForUnixDomainSockets().getMethod("of", String.class).invoke(null, str);
        objInvoke.getClass();
        this((java.net.SocketAddress) objInvoke);
    }

    public static /* synthetic */ UnixSocketAddress copy$default(UnixSocketAddress unixSocketAddress, String str, int i, Object obj) throws NoSuchMethodException {
        if ((i & 1) != 0) {
            str = unixSocketAddress.getPath();
        }
        return unixSocketAddress.copy(str);
    }

    public final String component1() {
        return getPath();
    }

    public final UnixSocketAddress copy(String str) {
        str.getClass();
        return new UnixSocketAddress(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!UnixSocketAddress.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        return nz1.m7903b(getAddress$ktor_network(), ((UnixSocketAddress) obj).getAddress$ktor_network());
    }

    @Override // io.ktor.network.sockets.SocketAddress
    public java.net.SocketAddress getAddress$ktor_network() {
        return this.address;
    }

    public final String getPath() throws NoSuchMethodException {
        Method method = Companion.checkSupportForUnixDomainSockets().getMethod("getPath", null);
        method.getClass();
        return method.invoke(getAddress$ktor_network(), null).toString();
    }

    public int hashCode() {
        return getAddress$ktor_network().hashCode();
    }

    public String toString() {
        return getAddress$ktor_network().toString();
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Class<?> checkSupportForUnixDomainSockets() {
            Class<?> cls = UnixSocketAddress.unixDomainSocketAddressClass;
            if (cls != null) {
                return cls;
            }
            C0522cg.m1953m("Unix domain sockets are unsupported before Java 16.");
            return null;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnixSocketAddress(java.net.SocketAddress socketAddress) {
        super(null);
        socketAddress.getClass();
        this.address = socketAddress;
        if (getAddress$ktor_network().getClass().getName().equals(SocketAddressJvmKt.UNIX_DOMAIN_SOCKET_ADDRESS_CLASS)) {
            return;
        }
        C0522cg.m1953m("address should be java.net.UnixDomainSocketAddress");
        throw null;
    }
}
