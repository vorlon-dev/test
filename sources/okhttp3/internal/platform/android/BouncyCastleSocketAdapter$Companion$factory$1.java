package okhttp3.internal.platform.android;

import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class BouncyCastleSocketAdapter$Companion$factory$1 implements DeferredSocketAdapter.Factory {
    @Override // okhttp3.internal.platform.android.DeferredSocketAdapter.Factory
    /* JADX INFO: renamed from: a */
    public final boolean mo8507a(SSLSocket sSLSocket) {
        BouncyCastleSocketAdapter.Companion.getClass();
        boolean z = BouncyCastleSocketAdapter.f12652b;
        return false;
    }

    @Override // okhttp3.internal.platform.android.DeferredSocketAdapter.Factory
    /* JADX INFO: renamed from: b */
    public final SocketAdapter mo8508b(SSLSocket sSLSocket) {
        return new BouncyCastleSocketAdapter();
    }
}
