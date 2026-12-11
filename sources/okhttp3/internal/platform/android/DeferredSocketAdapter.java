package okhttp3.internal.platform.android;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DeferredSocketAdapter implements SocketAdapter {

    /* JADX INFO: renamed from: a */
    public final Factory f12655a;

    /* JADX INFO: renamed from: b */
    public SocketAdapter f12656b;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface Factory {
        /* JADX INFO: renamed from: a */
        boolean mo8507a(SSLSocket sSLSocket);

        /* JADX INFO: renamed from: b */
        SocketAdapter mo8508b(SSLSocket sSLSocket);
    }

    public DeferredSocketAdapter(Factory factory) {
        this.f12655a = factory;
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    /* JADX INFO: renamed from: a */
    public final boolean mo8502a(SSLSocket sSLSocket) {
        return this.f12655a.mo8507a(sSLSocket);
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    /* JADX INFO: renamed from: b */
    public final String mo8503b(SSLSocket sSLSocket) {
        SocketAdapter socketAdapterM8510d = m8510d(sSLSocket);
        if (socketAdapterM8510d != null) {
            return socketAdapterM8510d.mo8503b(sSLSocket);
        }
        return null;
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    /* JADX INFO: renamed from: c */
    public final void mo8504c(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        SocketAdapter socketAdapterM8510d = m8510d(sSLSocket);
        if (socketAdapterM8510d != null) {
            socketAdapterM8510d.mo8504c(sSLSocket, str, list);
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized SocketAdapter m8510d(SSLSocket sSLSocket) {
        try {
            if (this.f12656b == null && this.f12655a.mo8507a(sSLSocket)) {
                this.f12656b = this.f12655a.mo8508b(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f12656b;
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public final boolean isSupported() {
        return true;
    }
}
