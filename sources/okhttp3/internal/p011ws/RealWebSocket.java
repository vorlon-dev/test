package okhttp3.internal.p011ws;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.Lockable;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection$newWebSocketStreams$1;
import p000.C0522cg;
import p000.C1331du;
import p000.C1545hu;
import p000.C2465le;
import p000.C2714qs;
import p000.InterfaceC0444at;
import p000.InterfaceC3105zs;
import p000.ba0;
import p000.bm3;
import p000.is0;
import p000.jd1;
import p000.n32;
import p000.nz1;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RealWebSocket implements WebSocket, WebSocketReader.FrameCallback, Lockable {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: M */
    public static final List f12688M = jd1.m6413S(Protocol.HTTP_1_1);

    /* JADX INFO: renamed from: A */
    public final TaskQueue f12689A;

    /* JADX INFO: renamed from: B */
    public String f12690B;

    /* JADX INFO: renamed from: C */
    public RealConnection$newWebSocketStreams$1 f12691C;

    /* JADX INFO: renamed from: D */
    public final ArrayDeque f12692D;

    /* JADX INFO: renamed from: E */
    public final ArrayDeque f12693E;

    /* JADX INFO: renamed from: F */
    public long f12694F;

    /* JADX INFO: renamed from: G */
    public boolean f12695G;

    /* JADX INFO: renamed from: H */
    public int f12696H;

    /* JADX INFO: renamed from: I */
    public String f12697I;

    /* JADX INFO: renamed from: J */
    public boolean f12698J;

    /* JADX INFO: renamed from: K */
    public int f12699K;

    /* JADX INFO: renamed from: L */
    public boolean f12700L;

    /* JADX INFO: renamed from: a */
    public final WebSocketListener f12701a;

    /* JADX INFO: renamed from: b */
    public final Random f12702b;

    /* JADX INFO: renamed from: c */
    public final long f12703c;

    /* JADX INFO: renamed from: d */
    public WebSocketExtensions f12704d;

    /* JADX INFO: renamed from: e */
    public final long f12705e;

    /* JADX INFO: renamed from: f */
    public final long f12706f;

    /* JADX INFO: renamed from: v */
    public final String f12707v;

    /* JADX INFO: renamed from: w */
    public RealCall f12708w;

    /* JADX INFO: renamed from: x */
    public Task f12709x;

    /* JADX INFO: renamed from: y */
    public WebSocketReader f12710y;

    /* JADX INFO: renamed from: z */
    public WebSocketWriter f12711z;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Close {

        /* JADX INFO: renamed from: a */
        public final int f12712a;

        /* JADX INFO: renamed from: b */
        public final C1545hu f12713b;

        /* JADX INFO: renamed from: c */
        public final long f12714c;

        public Close(int i, C1545hu c1545hu, long j) {
            this.f12712a = i;
            this.f12713b = c1545hu;
            this.f12714c = j;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Message {

        /* JADX INFO: renamed from: a */
        public final int f12715a;

        /* JADX INFO: renamed from: b */
        public final C1545hu f12716b;

        public Message(int i, C1545hu c1545hu) {
            this.f12715a = i;
            this.f12716b = c1545hu;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static abstract class Streams implements Closeable {

        /* JADX INFO: renamed from: a */
        public final InterfaceC0444at f12717a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC3105zs f12718b;

        public Streams(InterfaceC0444at interfaceC0444at, InterfaceC3105zs interfaceC3105zs) {
            interfaceC0444at.getClass();
            interfaceC3105zs.getClass();
            this.f12717a = interfaceC0444at;
            this.f12718b = interfaceC3105zs;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class WriterTask extends Task {
        public WriterTask() {
            super(vc4.m10665r(new StringBuilder(), RealWebSocket.this.f12690B, " writer"), true);
        }

        @Override // okhttp3.internal.concurrent.Task
        /* JADX INFO: renamed from: a */
        public final long mo8306a() {
            RealWebSocket realWebSocket = RealWebSocket.this;
            try {
                return realWebSocket.m8537n() ? 0L : -1L;
            } catch (IOException e) {
                RealWebSocket.m8527j(realWebSocket, e, null, 2);
                return -1L;
            }
        }
    }

    public RealWebSocket(TaskRunner taskRunner, Request request, WebSocketListener webSocketListener, Random random, long j, long j2, long j3) {
        taskRunner.getClass();
        request.getClass();
        webSocketListener.getClass();
        this.f12701a = webSocketListener;
        this.f12702b = random;
        this.f12703c = j;
        this.f12704d = null;
        this.f12705e = j2;
        this.f12706f = j3;
        this.f12689A = taskRunner.m8319d();
        this.f12692D = new ArrayDeque();
        this.f12693E = new ArrayDeque();
        this.f12696H = -1;
        String str = request.f12121b;
        if (!"GET".equals(str)) {
            C0522cg.m1951k(n32.m7632h("Request must be GET: ", str));
            throw null;
        }
        C1331du c1331du = C1545hu.Companion;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        Unit unit = Unit.INSTANCE;
        this.f12707v = C1331du.m3194e(c1331du, bArr).mo3211a();
    }

    /* JADX INFO: renamed from: j */
    public static void m8527j(RealWebSocket realWebSocket, Exception exc, Response response, int i) {
        RealConnection$newWebSocketStreams$1 realConnection$newWebSocketStreams$1 = null;
        if ((i & 2) != 0) {
            response = null;
        }
        boolean z = (i & 4) == 0;
        realWebSocket.getClass();
        bm3 bm3Var = new bm3();
        bm3 bm3Var2 = new bm3();
        synchronized (realWebSocket) {
            try {
                if (realWebSocket.f12698J) {
                    return;
                }
                realWebSocket.f12698J = true;
                RealConnection$newWebSocketStreams$1 realConnection$newWebSocketStreams$2 = realWebSocket.f12691C;
                WebSocketWriter webSocketWriter = realWebSocket.f12711z;
                bm3Var2.f1638a = webSocketWriter;
                realWebSocket.f12711z = null;
                if (webSocketWriter != null && realWebSocket.f12710y == null) {
                    realConnection$newWebSocketStreams$1 = realConnection$newWebSocketStreams$2;
                }
                bm3Var.f1638a = realConnection$newWebSocketStreams$1;
                if (!z && bm3Var2.f1638a != null) {
                    TaskQueue.m8309c(realWebSocket.f12689A, realWebSocket.f12690B + " writer close", 0L, new is0(7, bm3Var2, bm3Var), 2);
                }
                realWebSocket.f12689A.m8315g();
                Unit unit = Unit.INSTANCE;
                try {
                    realWebSocket.f12701a.onFailure(realWebSocket, exc, response);
                } finally {
                    if (realConnection$newWebSocketStreams$2 != null) {
                        realConnection$newWebSocketStreams$2.m8393b();
                    }
                    if (z) {
                        WebSocketWriter webSocketWriter2 = (WebSocketWriter) bm3Var2.f1638a;
                        if (webSocketWriter2 != null) {
                            _UtilCommonKt.m8257b(webSocketWriter2);
                        }
                        Streams streams = (Streams) bm3Var.f1638a;
                        if (streams != null) {
                            _UtilCommonKt.m8257b(streams);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // okhttp3.WebSocket
    /* JADX INFO: renamed from: a */
    public final boolean mo8247a(String str) {
        C1545hu.Companion.getClass();
        return m8536m(1, C1331du.m3192c(str));
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    /* JADX INFO: renamed from: b */
    public final void mo8528b(String str) {
        this.f12701a.onMessage(this, str);
    }

    @Override // okhttp3.WebSocket
    /* JADX INFO: renamed from: c */
    public final boolean mo8248c(C1545hu c1545hu) {
        return m8536m(2, c1545hu);
    }

    @Override // okhttp3.WebSocket
    public final void cancel() {
        RealCall realCall = this.f12708w;
        realCall.getClass();
        realCall.cancel();
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    /* JADX INFO: renamed from: d */
    public final void mo8529d(C1545hu c1545hu) {
        c1545hu.getClass();
        this.f12701a.onMessage(this, c1545hu);
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    /* JADX INFO: renamed from: e */
    public final synchronized void mo8530e(C1545hu c1545hu) {
        try {
            c1545hu.getClass();
            if (!this.f12698J && (!this.f12695G || !this.f12693E.isEmpty())) {
                this.f12692D.add(c1545hu);
                m8535l();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // okhttp3.WebSocket
    /* JADX INFO: renamed from: f */
    public final boolean mo8249f(int i, String str) {
        C1545hu c1545huM3192c;
        long j = this.f12706f;
        synchronized (this) {
            try {
                String strM8538a = WebSocketProtocol.m8538a(i);
                if (strM8538a != null) {
                    throw new IllegalArgumentException(strM8538a.toString());
                }
                if (str != null) {
                    C1545hu.Companion.getClass();
                    c1545huM3192c = C1331du.m3192c(str);
                    if (c1545huM3192c.f6800a.length > 123) {
                        throw new IllegalArgumentException("reason.size() > 123: ".concat(str).toString());
                    }
                } else {
                    c1545huM3192c = null;
                }
                if (!this.f12698J && !this.f12695G) {
                    this.f12695G = true;
                    this.f12693E.add(new Close(i, c1545huM3192c, j));
                    m8535l();
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    /* JADX INFO: renamed from: g */
    public final synchronized void mo8531g(C1545hu c1545hu) {
        c1545hu.getClass();
        this.f12700L = false;
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    /* JADX INFO: renamed from: h */
    public final void mo8532h(int i, String str) {
        if (i == -1) {
            C0522cg.m1952l("Failed requirement.");
            return;
        }
        synchronized (this) {
            if (this.f12696H != -1) {
                throw new IllegalStateException("already closed");
            }
            this.f12696H = i;
            this.f12697I = str;
            Unit unit = Unit.INSTANCE;
        }
        this.f12701a.onClosing(this, i, str);
    }

    /* JADX INFO: renamed from: i */
    public final void m8533i(Response response, Exchange exchange) throws ProtocolException {
        int i = response.f12152d;
        if (i != 101) {
            StringBuilder sb = new StringBuilder("Expected HTTP 101 response but was '");
            sb.append(i);
            sb.append(' ');
            throw new ProtocolException(ba0.m1379r(sb, response.f12151c, '\''));
        }
        String strM8240i = Response.m8240i(RtspHeaders.CONNECTION, response);
        if (!"Upgrade".equalsIgnoreCase(strM8240i)) {
            throw new ProtocolException(ba0.m1371j('\'', "Expected 'Connection' header value 'Upgrade' but was '", strM8240i));
        }
        String strM8240i2 = Response.m8240i("Upgrade", response);
        if (!"websocket".equalsIgnoreCase(strM8240i2)) {
            throw new ProtocolException(ba0.m1371j('\'', "Expected 'Upgrade' header value 'websocket' but was '", strM8240i2));
        }
        String strM8240i3 = Response.m8240i("Sec-WebSocket-Accept", response);
        C1331du c1331du = C1545hu.Companion;
        String str = this.f12707v + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";
        c1331du.getClass();
        String strMo3211a = C1331du.m3192c(str).mo3212c("SHA-1").mo3211a();
        if (nz1.m7903b(strMo3211a, strM8240i3)) {
            if (exchange == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strMo3211a + "' but was '" + strM8240i3 + '\'');
    }

    /* JADX INFO: renamed from: k */
    public final void m8534k() {
        boolean z;
        int i;
        String str;
        WebSocketReader webSocketReader;
        RealConnection$newWebSocketStreams$1 realConnection$newWebSocketStreams$1;
        synchronized (this) {
            try {
                z = this.f12698J;
                i = this.f12696H;
                str = this.f12697I;
                webSocketReader = this.f12710y;
                this.f12710y = null;
                if (this.f12695G && this.f12693E.isEmpty()) {
                    WebSocketWriter webSocketWriter = this.f12711z;
                    if (webSocketWriter != null) {
                        this.f12711z = null;
                        TaskQueue.m8309c(this.f12689A, this.f12690B + " writer close", 0L, new C2465le(webSocketWriter, 17), 2);
                    }
                    this.f12689A.m8315g();
                }
                realConnection$newWebSocketStreams$1 = this.f12711z == null ? this.f12691C : null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z && realConnection$newWebSocketStreams$1 != null && this.f12696H != -1) {
            WebSocketListener webSocketListener = this.f12701a;
            str.getClass();
            webSocketListener.onClosed(this, i, str);
        }
        if (webSocketReader != null) {
            _UtilCommonKt.m8257b(webSocketReader);
        }
        if (realConnection$newWebSocketStreams$1 != null) {
            _UtilCommonKt.m8257b(realConnection$newWebSocketStreams$1);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m8535l() {
        TimeZone timeZone = _UtilJvmKt.f12194a;
        Task task = this.f12709x;
        if (task != null) {
            this.f12689A.m8313d(task, 0L);
        }
    }

    /* JADX INFO: renamed from: m */
    public final synchronized boolean m8536m(int i, C1545hu c1545hu) {
        if (!this.f12698J && !this.f12695G) {
            long j = this.f12694F;
            byte[] bArr = c1545hu.f6800a;
            if (((long) bArr.length) + j > 16777216) {
                mo8249f(1001, null);
                return false;
            }
            this.f12694F = j + ((long) bArr.length);
            this.f12693E.add(new Message(i, c1545hu));
            m8535l();
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0085 A[Catch: all -> 0x0090, TRY_ENTER, TryCatch #0 {all -> 0x0090, blocks: (B:35:0x0085, B:38:0x0093, B:40:0x0097, B:41:0x00a3, B:43:0x00af, B:46:0x00b2, B:47:0x00b3, B:48:0x00b4, B:50:0x00b8, B:65:0x00f2, B:67:0x00f6, B:74:0x010a, B:75:0x010c, B:54:0x00c9, B:57:0x00d0, B:58:0x00d9, B:59:0x00da, B:61:0x00e4, B:62:0x00e7, B:76:0x010d, B:77:0x0112, B:42:0x00a4, B:64:0x00ef), top: B:85:0x0083, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0093 A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:35:0x0085, B:38:0x0093, B:40:0x0097, B:41:0x00a3, B:43:0x00af, B:46:0x00b2, B:47:0x00b3, B:48:0x00b4, B:50:0x00b8, B:65:0x00f2, B:67:0x00f6, B:74:0x010a, B:75:0x010c, B:54:0x00c9, B:57:0x00d0, B:58:0x00d9, B:59:0x00da, B:61:0x00e4, B:62:0x00e7, B:76:0x010d, B:77:0x0112, B:42:0x00a4, B:64:0x00ef), top: B:85:0x0083, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0097 A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:35:0x0085, B:38:0x0093, B:40:0x0097, B:41:0x00a3, B:43:0x00af, B:46:0x00b2, B:47:0x00b3, B:48:0x00b4, B:50:0x00b8, B:65:0x00f2, B:67:0x00f6, B:74:0x010a, B:75:0x010c, B:54:0x00c9, B:57:0x00d0, B:58:0x00d9, B:59:0x00da, B:61:0x00e4, B:62:0x00e7, B:76:0x010d, B:77:0x0112, B:42:0x00a4, B:64:0x00ef), top: B:85:0x0083, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b4 A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:35:0x0085, B:38:0x0093, B:40:0x0097, B:41:0x00a3, B:43:0x00af, B:46:0x00b2, B:47:0x00b3, B:48:0x00b4, B:50:0x00b8, B:65:0x00f2, B:67:0x00f6, B:74:0x010a, B:75:0x010c, B:54:0x00c9, B:57:0x00d0, B:58:0x00d9, B:59:0x00da, B:61:0x00e4, B:62:0x00e7, B:76:0x010d, B:77:0x0112, B:42:0x00a4, B:64:0x00ef), top: B:85:0x0083, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00b8 A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:35:0x0085, B:38:0x0093, B:40:0x0097, B:41:0x00a3, B:43:0x00af, B:46:0x00b2, B:47:0x00b3, B:48:0x00b4, B:50:0x00b8, B:65:0x00f2, B:67:0x00f6, B:74:0x010a, B:75:0x010c, B:54:0x00c9, B:57:0x00d0, B:58:0x00d9, B:59:0x00da, B:61:0x00e4, B:62:0x00e7, B:76:0x010d, B:77:0x0112, B:42:0x00a4, B:64:0x00ef), top: B:85:0x0083, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c9 A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:35:0x0085, B:38:0x0093, B:40:0x0097, B:41:0x00a3, B:43:0x00af, B:46:0x00b2, B:47:0x00b3, B:48:0x00b4, B:50:0x00b8, B:65:0x00f2, B:67:0x00f6, B:74:0x010a, B:75:0x010c, B:54:0x00c9, B:57:0x00d0, B:58:0x00d9, B:59:0x00da, B:61:0x00e4, B:62:0x00e7, B:76:0x010d, B:77:0x0112, B:42:0x00a4, B:64:0x00ef), top: B:85:0x0083, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00e4 A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:35:0x0085, B:38:0x0093, B:40:0x0097, B:41:0x00a3, B:43:0x00af, B:46:0x00b2, B:47:0x00b3, B:48:0x00b4, B:50:0x00b8, B:65:0x00f2, B:67:0x00f6, B:74:0x010a, B:75:0x010c, B:54:0x00c9, B:57:0x00d0, B:58:0x00d9, B:59:0x00da, B:61:0x00e4, B:62:0x00e7, B:76:0x010d, B:77:0x0112, B:42:0x00a4, B:64:0x00ef), top: B:85:0x0083, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00f6 A[Catch: all -> 0x0090, TRY_LEAVE, TryCatch #0 {all -> 0x0090, blocks: (B:35:0x0085, B:38:0x0093, B:40:0x0097, B:41:0x00a3, B:43:0x00af, B:46:0x00b2, B:47:0x00b3, B:48:0x00b4, B:50:0x00b8, B:65:0x00f2, B:67:0x00f6, B:74:0x010a, B:75:0x010c, B:54:0x00c9, B:57:0x00d0, B:58:0x00d9, B:59:0x00da, B:61:0x00e4, B:62:0x00e7, B:76:0x010d, B:77:0x0112, B:42:0x00a4, B:64:0x00ef), top: B:85:0x0083, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0100  */
    /* JADX WARN: Code duplicated, block: B:71:0x0105  */
    /* JADX WARN: Code duplicated, block: B:76:0x010d A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:35:0x0085, B:38:0x0093, B:40:0x0097, B:41:0x00a3, B:43:0x00af, B:46:0x00b2, B:47:0x00b3, B:48:0x00b4, B:50:0x00b8, B:65:0x00f2, B:67:0x00f6, B:74:0x010a, B:75:0x010c, B:54:0x00c9, B:57:0x00d0, B:58:0x00d9, B:59:0x00da, B:61:0x00e4, B:62:0x00e7, B:76:0x010d, B:77:0x0112, B:42:0x00a4, B:64:0x00ef), top: B:85:0x0083, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX INFO: renamed from: n */
    public final boolean m8537n() {
        Object obj;
        String str;
        int i;
        ?? r5;
        ?? r2;
        int i2;
        C1545hu c1545hu;
        C1545hu c1545huMo1218A;
        C2714qs c2714qs;
        String strM8538a;
        Message message;
        synchronized (this) {
            try {
                if (this.f12698J) {
                    return false;
                }
                WebSocketWriter webSocketWriter = this.f12711z;
                Object objPoll = this.f12692D.poll();
                Object obj2 = null;
                try {
                    if (objPoll == null) {
                        Object objPoll2 = this.f12693E.poll();
                        if (objPoll2 instanceof Close) {
                            int i3 = this.f12696H;
                            str = this.f12697I;
                            if (i3 != -1) {
                                WebSocketWriter webSocketWriter2 = this.f12711z;
                                this.f12711z = null;
                                if (webSocketWriter2 != null && this.f12710y == null) {
                                    obj2 = this.f12691C;
                                }
                                this.f12689A.m8315g();
                                i = i3;
                                r2 = obj2;
                                obj2 = objPoll2;
                                r5 = webSocketWriter2;
                            } else {
                                long j = ((Close) objPoll2).f12714c;
                                TaskQueue.m8309c(this.f12689A, this.f12690B + " cancel", TimeUnit.MILLISECONDS.toNanos(j), new C2465le(this, 16), 4);
                                r5 = 0;
                                obj2 = objPoll2;
                                i = i3;
                                r2 = 0;
                            }
                        } else {
                            if (objPoll2 == null) {
                                return false;
                            }
                            obj = null;
                            str = null;
                            obj2 = objPoll2;
                        }
                        Unit unit = Unit.INSTANCE;
                        if (objPoll != null) {
                            webSocketWriter.getClass();
                            webSocketWriter.m8543b(10, (C1545hu) objPoll);
                        } else if (obj2 instanceof Message) {
                            message = (Message) obj2;
                            webSocketWriter.getClass();
                            webSocketWriter.m8544i(message.f12715a, message.f12716b);
                            synchronized (this) {
                                this.f12694F -= (long) message.f12716b.f6800a.length;
                            }
                        } else {
                            if (obj2 instanceof Close) {
                                throw new AssertionError();
                            }
                            Close close = (Close) obj2;
                            webSocketWriter.getClass();
                            i2 = close.f12712a;
                            c1545hu = close.f12713b;
                            c1545huMo1218A = C1545hu.f6799d;
                            if (i2 == 0 || c1545hu != null) {
                                if (i2 != 0 && (strM8538a = WebSocketProtocol.m8538a(i2)) != null) {
                                    throw new IllegalArgumentException(strM8538a.toString());
                                }
                                c2714qs = new C2714qs();
                                c2714qs.m9340f0(i2);
                                if (c1545hu != null) {
                                    c2714qs.m9336b0(c1545hu);
                                }
                                c1545huMo1218A = c2714qs.mo1218A(c2714qs.f14365b);
                            }
                            try {
                                webSocketWriter.m8543b(8, c1545huMo1218A);
                                webSocketWriter.f12749w = true;
                                if (r2 != 0) {
                                    WebSocketListener webSocketListener = this.f12701a;
                                    str.getClass();
                                    webSocketListener.onClosed(this, i, str);
                                }
                            } catch (Throwable th) {
                                webSocketWriter.f12749w = true;
                                throw th;
                            }
                        }
                        if (r5 != 0) {
                            _UtilCommonKt.m8257b(r5);
                        }
                        if (r2 != 0) {
                            _UtilCommonKt.m8257b(r2);
                        }
                        return true;
                    }
                    obj = null;
                    str = null;
                    if (objPoll != null) {
                        webSocketWriter.getClass();
                        webSocketWriter.m8543b(10, (C1545hu) objPoll);
                    } else if (obj2 instanceof Message) {
                        message = (Message) obj2;
                        webSocketWriter.getClass();
                        webSocketWriter.m8544i(message.f12715a, message.f12716b);
                        synchronized (this) {
                            this.f12694F -= (long) message.f12716b.f6800a.length;
                        }
                    } else {
                        if (obj2 instanceof Close) {
                            throw new AssertionError();
                        }
                        Close close2 = (Close) obj2;
                        webSocketWriter.getClass();
                        i2 = close2.f12712a;
                        c1545hu = close2.f12713b;
                        c1545huMo1218A = C1545hu.f6799d;
                        if (i2 == 0) {
                            if (i2 != 0) {
                                throw new IllegalArgumentException(strM8538a.toString());
                            }
                            c2714qs = new C2714qs();
                            c2714qs.m9340f0(i2);
                            if (c1545hu != null) {
                                c2714qs.m9336b0(c1545hu);
                            }
                            c1545huMo1218A = c2714qs.mo1218A(c2714qs.f14365b);
                        } else {
                            if (i2 != 0) {
                                throw new IllegalArgumentException(strM8538a.toString());
                            }
                            c2714qs = new C2714qs();
                            c2714qs.m9340f0(i2);
                            if (c1545hu != null) {
                                c2714qs.m9336b0(c1545hu);
                            }
                            c1545huMo1218A = c2714qs.mo1218A(c2714qs.f14365b);
                        }
                        webSocketWriter.m8543b(8, c1545huMo1218A);
                        webSocketWriter.f12749w = true;
                        if (r2 != 0) {
                            WebSocketListener webSocketListener2 = this.f12701a;
                            str.getClass();
                            webSocketListener2.onClosed(this, i, str);
                        }
                    }
                    if (r5 != 0) {
                        _UtilCommonKt.m8257b(r5);
                    }
                    if (r2 != 0) {
                        _UtilCommonKt.m8257b(r2);
                    }
                    return true;
                } catch (Throwable th2) {
                    if (r5 != 0) {
                        _UtilCommonKt.m8257b(r5);
                    }
                    if (r2 != 0) {
                        _UtilCommonKt.m8257b(r2);
                    }
                    throw th2;
                }
                i = -1;
                r5 = str;
                r2 = obj;
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
