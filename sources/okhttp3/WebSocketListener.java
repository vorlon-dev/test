package okhttp3;

import p000.C1545hu;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class WebSocketListener {
    public void onClosed(WebSocket webSocket, int i, String str) {
        webSocket.getClass();
        str.getClass();
    }

    public void onFailure(WebSocket webSocket, Throwable th, Response response) {
        webSocket.getClass();
    }

    public void onMessage(WebSocket webSocket, C1545hu c1545hu) {
        c1545hu.getClass();
    }

    public void onMessage(WebSocket webSocket, String str) {
    }

    public void onOpen(WebSocket webSocket, Response response) {
    }

    public void onClosing(WebSocket webSocket, int i, String str) {
    }
}
