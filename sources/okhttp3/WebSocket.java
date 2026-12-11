package okhttp3;

import okhttp3.internal.p011ws.RealWebSocket;
import p000.C1545hu;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface WebSocket {

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface Factory {
        /* JADX INFO: renamed from: a */
        RealWebSocket mo8229a(Request request, WebSocketListener webSocketListener);
    }

    /* JADX INFO: renamed from: a */
    boolean mo8247a(String str);

    /* JADX INFO: renamed from: c */
    boolean mo8248c(C1545hu c1545hu);

    void cancel();

    /* JADX INFO: renamed from: f */
    boolean mo8249f(int i, String str);
}
