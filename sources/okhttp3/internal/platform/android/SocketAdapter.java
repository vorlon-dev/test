package okhttp3.internal.platform.android;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface SocketAdapter {

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: a */
    boolean mo8502a(SSLSocket sSLSocket);

    /* JADX INFO: renamed from: b */
    String mo8503b(SSLSocket sSLSocket);

    /* JADX INFO: renamed from: c */
    void mo8504c(SSLSocket sSLSocket, String str, List list);

    boolean isSupported();
}
