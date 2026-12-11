package p000;

import java.io.IOException;
import java.net.SocketTimeoutException;
import kotlin.Unit;
import okhttp3.internal.concurrent.Lockable;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.p011ws.RealWebSocket;
import okhttp3.internal.p011ws.WebSocketWriter;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pi1 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13460a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f13461b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Lockable f13462c;

    public /* synthetic */ pi1(Lockable lockable, long j, int i) {
        this.f13460a = i;
        this.f13462c = lockable;
        this.f13461b = j;
    }

    @Override // p000.l91
    public final Object invoke() {
        boolean z;
        WebSocketWriter webSocketWriter;
        switch (this.f13460a) {
            case 0:
                Http2Connection http2Connection = (Http2Connection) this.f13462c;
                long j = this.f13461b;
                Http2Connection.Companion companion = Http2Connection.Companion;
                synchronized (http2Connection) {
                    long j2 = http2Connection.f12519B;
                    long j3 = http2Connection.f12518A;
                    if (j2 < j3) {
                        z = true;
                    } else {
                        http2Connection.f12518A = j3 + 1;
                        z = false;
                    }
                }
                if (!z) {
                    try {
                        http2Connection.f12530M.m8472L(1, 0, false);
                    } catch (IOException e) {
                        ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
                        http2Connection.m8447b(errorCode, errorCode, e);
                    }
                    break;
                } else {
                    ErrorCode errorCode2 = ErrorCode.PROTOCOL_ERROR;
                    http2Connection.m8447b(errorCode2, errorCode2, null);
                    j = -1;
                }
                return Long.valueOf(j);
            default:
                RealWebSocket realWebSocket = (RealWebSocket) this.f13462c;
                long j4 = this.f13461b;
                RealWebSocket.Companion companion2 = RealWebSocket.Companion;
                synchronized (realWebSocket) {
                    try {
                        if (!realWebSocket.f12698J && (webSocketWriter = realWebSocket.f12711z) != null) {
                            int i = realWebSocket.f12700L ? realWebSocket.f12699K : -1;
                            realWebSocket.f12699K++;
                            realWebSocket.f12700L = true;
                            Unit unit = Unit.INSTANCE;
                            if (i != -1) {
                                StringBuilder sb = new StringBuilder("sent ping but didn't receive pong within ");
                                sb.append(realWebSocket.f12703c);
                                sb.append("ms (after ");
                                RealWebSocket.m8527j(realWebSocket, new SocketTimeoutException(n32.m7630f(i - 1, " successful ping/pongs)", sb)), null, 2);
                            } else {
                                try {
                                    C1545hu c1545hu = C1545hu.f6799d;
                                    c1545hu.getClass();
                                    webSocketWriter.m8543b(9, c1545hu);
                                } catch (IOException e2) {
                                    RealWebSocket.m8527j(realWebSocket, e2, null, 2);
                                }
                            }
                            break;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return Long.valueOf(j4);
        }
    }
}
