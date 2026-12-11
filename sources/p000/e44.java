package p000;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class e44 extends C2412kf {

    /* JADX INFO: renamed from: m */
    public final Socket f4072m;

    public e44(Socket socket) {
        this.f4072m = socket;
    }

    @Override // p000.C2412kf
    /* JADX INFO: renamed from: l */
    public final void mo3298l() {
        Socket socket = this.f4072m;
        try {
            socket.close();
        } catch (AssertionError e) {
            Logger logger = j15.f8112a;
            boolean z = false;
            if (e.getCause() != null) {
                String message = e.getMessage();
                if (message != null ? o74.m7975V0(message, "getsockname failed", false) : false) {
                    z = true;
                }
            }
            if (!z) {
                throw e;
            }
            j15.f8112a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e);
        } catch (Exception e2) {
            j15.f8112a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e2);
        }
    }

    /* JADX INFO: renamed from: m */
    public final IOException m3299m(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
