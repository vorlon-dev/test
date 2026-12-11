package p000;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import androidx.webkit.ProxyConfig;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.sse.ServerSentEventKt;
import java.io.EOFException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.IDN;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class k23 implements l60 {

    /* JADX INFO: renamed from: P */
    public static final Map f8873P;

    /* JADX INFO: renamed from: Q */
    public static final Logger f8874Q;

    /* JADX INFO: renamed from: A */
    public final SocketFactory f8875A;

    /* JADX INFO: renamed from: B */
    public final SSLSocketFactory f8876B;

    /* JADX INFO: renamed from: C */
    public int f8877C;

    /* JADX INFO: renamed from: D */
    public final LinkedList f8878D;

    /* JADX INFO: renamed from: E */
    public final p60 f8879E;

    /* JADX INFO: renamed from: F */
    public b52 f8880F;

    /* JADX INFO: renamed from: G */
    public boolean f8881G;

    /* JADX INFO: renamed from: H */
    public long f8882H;

    /* JADX INFO: renamed from: I */
    public long f8883I;

    /* JADX INFO: renamed from: J */
    public final RunnableC0022af f8884J;

    /* JADX INFO: renamed from: K */
    public final int f8885K;

    /* JADX INFO: renamed from: L */
    public final wx4 f8886L;

    /* JADX INFO: renamed from: M */
    public final zy1 f8887M;

    /* JADX INFO: renamed from: N */
    public final dj1 f8888N;

    /* JADX INFO: renamed from: O */
    public final int f8889O;

    /* JADX INFO: renamed from: a */
    public final InetSocketAddress f8890a;

    /* JADX INFO: renamed from: b */
    public final String f8891b;

    /* JADX INFO: renamed from: c */
    public final String f8892c;

    /* JADX INFO: renamed from: d */
    public final Random f8893d;

    /* JADX INFO: renamed from: e */
    public final x94 f8894e;

    /* JADX INFO: renamed from: f */
    public final int f8895f;

    /* JADX INFO: renamed from: g */
    public final oi1 f8896g;

    /* JADX INFO: renamed from: h */
    public pe6 f8897h;

    /* JADX INFO: renamed from: i */
    public tt0 f8898i;

    /* JADX INFO: renamed from: j */
    public u96 f8899j;

    /* JADX INFO: renamed from: k */
    public final Object f8900k;

    /* JADX INFO: renamed from: l */
    public final vy1 f8901l;

    /* JADX INFO: renamed from: m */
    public int f8902m;

    /* JADX INFO: renamed from: n */
    public final HashMap f8903n;

    /* JADX INFO: renamed from: o */
    public final Executor f8904o;

    /* JADX INFO: renamed from: p */
    public final nx3 f8905p;

    /* JADX INFO: renamed from: q */
    public final ScheduledExecutorService f8906q;

    /* JADX INFO: renamed from: r */
    public final int f8907r;

    /* JADX INFO: renamed from: s */
    public int f8908s;

    /* JADX INFO: renamed from: t */
    public j23 f8909t;

    /* JADX INFO: renamed from: u */
    public C3045yf f8910u;

    /* JADX INFO: renamed from: v */
    public j64 f8911v;

    /* JADX INFO: renamed from: w */
    public boolean f8912w;

    /* JADX INFO: renamed from: x */
    public ti1 f8913x;

    /* JADX INFO: renamed from: y */
    public boolean f8914y;

    /* JADX INFO: renamed from: z */
    public boolean f8915z;

    static {
        EnumMap enumMap = new EnumMap(ms0.class);
        j64 j64Var = j64.f8226n;
        enumMap.put(ms0.NO_ERROR, j64Var.m6334h("No error: A GRPC status of OK should have been sent"));
        enumMap.put(ms0.PROTOCOL_ERROR, j64Var.m6334h("Protocol error"));
        enumMap.put(ms0.INTERNAL_ERROR, j64Var.m6334h("Internal error"));
        enumMap.put(ms0.FLOW_CONTROL_ERROR, j64Var.m6334h("Flow control error"));
        enumMap.put(ms0.STREAM_CLOSED, j64Var.m6334h("Stream closed"));
        enumMap.put(ms0.FRAME_TOO_LARGE, j64Var.m6334h("Frame too large"));
        enumMap.put(ms0.REFUSED_STREAM, j64.f8227o.m6334h("Refused stream"));
        enumMap.put(ms0.CANCEL, j64.f8218f.m6334h("Cancelled"));
        enumMap.put(ms0.COMPRESSION_ERROR, j64Var.m6334h("Compression error"));
        enumMap.put(ms0.CONNECT_ERROR, j64Var.m6334h("Connect error"));
        enumMap.put(ms0.ENHANCE_YOUR_CALM, j64.f8223k.m6334h("Enhance your calm"));
        enumMap.put(ms0.INADEQUATE_SECURITY, j64.f8221i.m6334h("Inadequate security"));
        f8873P = Collections.unmodifiableMap(enumMap);
        f8874Q = Logger.getLogger(k23.class.getName());
    }

    public k23(d23 d23Var, InetSocketAddress inetSocketAddress, String str, C3045yf c3045yf, dj1 dj1Var, RunnableC0022af runnableC0022af) {
        if1 if1Var = kf1.f9175r;
        oi1 oi1Var = new oi1();
        this.f8893d = new Random();
        Object obj = new Object();
        this.f8900k = obj;
        this.f8903n = new HashMap();
        this.f8877C = 0;
        this.f8878D = new LinkedList();
        this.f8887M = new zy1(this, 2);
        this.f8889O = 30000;
        jd1.m6448t(inetSocketAddress, "address");
        this.f8890a = inetSocketAddress;
        this.f8891b = str;
        this.f8907r = d23Var.f3403w;
        this.f8895f = d23Var.f3393A;
        Executor executor = d23Var.f3397b;
        jd1.m6448t(executor, "executor");
        this.f8904o = executor;
        this.f8905p = new nx3(d23Var.f3397b);
        ScheduledExecutorService scheduledExecutorService = d23Var.f3399d;
        jd1.m6448t(scheduledExecutorService, "scheduledExecutorService");
        this.f8906q = scheduledExecutorService;
        this.f8902m = 3;
        this.f8875A = SocketFactory.getDefault();
        this.f8876B = d23Var.f3401f;
        p60 p60Var = d23Var.f3402v;
        jd1.m6448t(p60Var, "connectionSpec");
        this.f8879E = p60Var;
        jd1.m6448t(if1Var, "stopwatchFactory");
        this.f8894e = if1Var;
        this.f8896g = oi1Var;
        this.f8892c = "grpc-java-okhttp/1.62.2";
        this.f8888N = dj1Var;
        this.f8884J = runnableC0022af;
        this.f8885K = d23Var.f3394B;
        d23Var.f3400e.getClass();
        this.f8886L = new wx4(1);
        this.f8901l = vy1.m10788a(k23.class, inetSocketAddress.toString());
        C3045yf c3045yf2 = C3045yf.f19635b;
        C2956wf c2956wf = g36.f5582b;
        IdentityHashMap identityHashMap = new IdentityHashMap(1);
        identityHashMap.put(c2956wf, c3045yf);
        for (Map.Entry entry : c3045yf2.f19636a.entrySet()) {
            if (!identityHashMap.containsKey(entry.getKey())) {
                identityHashMap.put((C2956wf) entry.getKey(), entry.getValue());
            }
        }
        this.f8910u = new C3045yf(identityHashMap);
        synchronized (obj) {
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m6658f(k23 k23Var, String str) {
        ms0 ms0Var = ms0.PROTOCOL_ERROR;
        k23Var.m6671r(0, ms0Var, m6661v(ms0Var).m6331b(str));
    }

    /* JADX INFO: renamed from: g */
    public static Socket m6659g(k23 k23Var, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, String str, String str2) throws k64 {
        Socket socket = null;
        try {
            InetAddress address = inetSocketAddress2.getAddress();
            SocketFactory socketFactory = k23Var.f8875A;
            Socket socketCreateSocket = address != null ? socketFactory.createSocket(inetSocketAddress2.getAddress(), inetSocketAddress2.getPort()) : socketFactory.createSocket(inetSocketAddress2.getHostName(), inetSocketAddress2.getPort());
            try {
                socketCreateSocket.setTcpNoDelay(true);
                socketCreateSocket.setSoTimeout(k23Var.f8889O);
                C2363jf c2363jfM11675H = ym4.m11675H(socketCreateSocket);
                kl3 kl3Var = new kl3(ym4.m11673F(socketCreateSocket));
                se3 se3VarM6662h = k23Var.m6662h(inetSocketAddress, str, str2);
                r55 r55Var = (r55) se3VarM6662h.f15405c;
                mj1 mj1Var = (mj1) se3VarM6662h.f15404b;
                Locale locale = Locale.US;
                kl3Var.mo6862m("CONNECT " + mj1Var.f10646a + ServerSentEventKt.COLON + mj1Var.f10647b + " HTTP/1.1");
                kl3Var.mo6862m(ServerSentEventKt.END_OF_LINE);
                String[] strArr = (String[]) r55Var.f14600b;
                String[] strArr2 = (String[]) r55Var.f14600b;
                int length = strArr.length / 2;
                for (int i = 0; i < length; i++) {
                    int i2 = i * 2;
                    kl3Var.mo6862m((i2 < 0 || i2 >= strArr2.length) ? null : strArr2[i2]);
                    kl3Var.mo6862m(": ");
                    int i3 = i2 + 1;
                    kl3Var.mo6862m((i3 < 0 || i3 >= strArr2.length) ? null : strArr2[i3]);
                    kl3Var.mo6862m(ServerSentEventKt.END_OF_LINE);
                }
                kl3Var.mo6862m(ServerSentEventKt.END_OF_LINE);
                kl3Var.flush();
                C1474gb c1474gbM4099i = C1474gb.m4099i(m6660p(c2363jfM11675H));
                int i4 = c1474gbM4099i.f5730b;
                while (!m6660p(c2363jfM11675H).equals("")) {
                }
                if (i4 >= 200 && i4 < 300) {
                    socketCreateSocket.setSoTimeout(0);
                    return socketCreateSocket;
                }
                C2714qs c2714qs = new C2714qs();
                try {
                    socketCreateSocket.shutdownOutput();
                    c2363jfM11675H.mo4419u(PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID, c2714qs);
                } catch (IOException e) {
                    c2714qs.m9342h0("Unable to read body: " + e.toString());
                }
                try {
                    socketCreateSocket.close();
                } catch (IOException unused) {
                }
                Locale locale2 = Locale.US;
                throw new k64(j64.f8227o.m6334h("Response returned from proxy was not successful (expected 2xx, got " + i4 + ServerSentEventKt.SPACE + ((String) c1474gbM4099i.f5732d) + "). Response body:\n" + c2714qs.m9332X()));
            } catch (IOException e2) {
                e = e2;
                socket = socketCreateSocket;
                if (socket != null) {
                    kf1.m6754b(socket);
                }
                throw new k64(j64.f8227o.m6334h("Failed trying to connect with proxy").m6333g(e));
            }
        } catch (IOException e3) {
            e = e3;
        }
    }

    /* JADX INFO: renamed from: p */
    public static String m6660p(C2363jf c2363jf) throws EOFException {
        long j;
        C2714qs c2714qs = new C2714qs();
        do {
            long jMo4419u = c2363jf.mo4419u(1L, c2714qs);
            j = c2714qs.f14365b;
            if (jMo4419u == -1) {
                throw new EOFException("\\n not found: " + c2714qs.mo1218A(j).mo3214e());
            }
        } while (c2714qs.m9347z(j - 1) != 10);
        return c2714qs.mo1225j(Long.MAX_VALUE);
    }

    /* JADX INFO: renamed from: v */
    public static j64 m6661v(ms0 ms0Var) {
        j64 j64Var = (j64) f8873P.get(ms0Var);
        if (j64Var != null) {
            return j64Var;
        }
        return j64.f8219g.m6334h("Unknown http2 error code: " + ms0Var.f10776a);
    }

    @Override // p000.n00
    /* JADX INFO: renamed from: a */
    public final j00 mo1994a(sl2 sl2Var, fl2 fl2Var, C0447av c0447av, nz1[] nz1VarArr) {
        h23 h23Var;
        jd1.m6448t(sl2Var, Constants.METHOD);
        jd1.m6448t(fl2Var, "headers");
        C3045yf c3045yf = this.f8910u;
        h64 h64Var = new h64(nz1VarArr);
        for (nz1 nz1Var : nz1VarArr) {
            nz1Var.mo7420H(c3045yf, fl2Var);
        }
        synchronized (this.f8900k) {
            h23Var = new h23(sl2Var, fl2Var, this.f8898i, this, this.f8899j, this.f8900k, this.f8907r, this.f8895f, this.f8891b, this.f8892c, h64Var, this.f8886L, c0447av);
        }
        return h23Var;
    }

    @Override // p000.ng2
    /* JADX INFO: renamed from: b */
    public final void mo1995b(j64 j64Var) {
        synchronized (this.f8900k) {
            try {
                if (this.f8911v != null) {
                    return;
                }
                this.f8911v = j64Var;
                this.f8897h.m8892c(j64Var);
                m6674u();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.ry1
    /* JADX INFO: renamed from: c */
    public final vy1 mo1996c() {
        return this.f8901l;
    }

    @Override // p000.ng2
    /* JADX INFO: renamed from: d */
    public final void mo1997d(j64 j64Var) {
        mo1995b(j64Var);
        synchronized (this.f8900k) {
            try {
                Iterator it = this.f8903n.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    it.remove();
                    ((h23) entry.getValue()).f6306l.m4006m(j64Var, false, new fl2());
                    m6668n((h23) entry.getValue());
                }
                for (h23 h23Var : this.f8878D) {
                    h23Var.f6306l.m4005l(j64Var, k00.f8820d, true, new fl2());
                    m6668n(h23Var);
                }
                this.f8878D.clear();
                m6674u();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.ng2
    /* JADX INFO: renamed from: e */
    public final Runnable mo1998e(mg2 mg2Var) {
        this.f8897h = (pe6) mg2Var;
        if (this.f8881G) {
            b52 b52Var = new b52(new kd1(this, 13), this.f8906q, this.f8882H, this.f8883I);
            this.f8880F = b52Var;
            synchronized (b52Var) {
            }
        }
        C1313df c1313df = new C1313df(this.f8905p, this);
        oi1 oi1Var = this.f8896g;
        kl3 kl3Var = new kl3(c1313df);
        oi1Var.getClass();
        C0477bf c0477bf = new C0477bf(c1313df, new ni1(kl3Var));
        synchronized (this.f8900k) {
            tt0 tt0Var = new tt0(this, c0477bf);
            this.f8898i = tt0Var;
            this.f8899j = new u96(this, tt0Var);
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.f8905p.execute(new uk0(this, countDownLatch, c1313df, 4));
        try {
            m6670q();
            countDownLatch.countDown();
            this.f8905p.execute(new RunnableC0022af(this, 16));
            return null;
        } catch (Throwable th) {
            countDownLatch.countDown();
            throw th;
        }
    }

    @Override // p000.l60
    public final C3045yf getAttributes() {
        return this.f8910u;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01a5 A[EDGE_INSN: B:107:0x01a5->B:158:0x024d BREAK  A[LOOP:9: B:146:0x022b->B:157:0x024a], PHI: r19
  0x01a5: PHI (r19v3 java.lang.String) = 
  (r19v1 java.lang.String)
  (r19v1 java.lang.String)
  (r19v1 java.lang.String)
  (r19v1 java.lang.String)
  (r19v1 java.lang.String)
  (r19v6 java.lang.String)
 binds: [B:187:0x01a5, B:232:0x01a5, B:152:0x023d, B:234:0x01a5, B:144:0x0228, B:106:0x01a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:108:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:110:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:113:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:115:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:127:0x01de  */
    /* JADX WARN: Code duplicated, block: B:134:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:137:0x020e  */
    /* JADX WARN: Code duplicated, block: B:207:0x0163 A[EDGE_INSN: B:207:0x0163->B:93:0x0163 BREAK  A[LOOP:3: B:88:0x014f->B:92:0x015d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x01d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x01ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x01e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x01db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0151  */
    /* JADX WARN: Code duplicated, block: B:92:0x015d A[LOOP:3: B:88:0x014f->B:92:0x015d, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.net.InetAddress] */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX INFO: renamed from: h */
    public final se3 m6662h(InetSocketAddress inetSocketAddress, String str, String str2) {
        se3 se3Var;
        String strSubstring;
        ?? lowerCase;
        int i;
        int i2;
        ?? byAddress;
        byte[] address;
        int i3;
        int i4;
        int i5;
        int i6;
        C2714qs c2714qs;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int iM7511a;
        int i12;
        int i13 = 2;
        int i14 = 0;
        C1474gb c1474gb = new C1474gb(2, (byte) 0);
        c1474gb.f5730b = -1;
        c1474gb.f5731c = ProxyConfig.MATCH_HTTPS;
        String hostName = inetSocketAddress.getHostName();
        String str3 = "host == null";
        if (hostName == null) {
            C0522cg.m1952l("host == null");
            return null;
        }
        int length = hostName.length();
        int iCharCount = 0;
        while (true) {
            if (iCharCount >= length) {
                se3Var = null;
                strSubstring = hostName.substring(0, length);
                break;
            }
            if (hostName.charAt(iCharCount) == '%') {
                C2714qs c2714qs2 = new C2714qs();
                c2714qs2.m9341g0(0, iCharCount, hostName);
                while (iCharCount < length) {
                    int iCodePointAt = hostName.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i12 = iCharCount + 2) < length) {
                        int iM7511a2 = mj1.m7511a(hostName.charAt(iCharCount + 1));
                        int iM7511a3 = mj1.m7511a(hostName.charAt(i12));
                        if (iM7511a2 != -1 && iM7511a3 != -1) {
                            c2714qs2.m9337c0((iM7511a2 << 4) + iM7511a3);
                            iCharCount = i12;
                        }
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                    c2714qs2.m9344i0(iCodePointAt);
                    iCharCount += Character.charCount(iCodePointAt);
                }
                se3Var = null;
                strSubstring = c2714qs2.m9332X();
                break;
            }
            iCharCount++;
        }
        if (!strSubstring.startsWith("[") || !strSubstring.endsWith("]")) {
            str3 = "host == null";
            try {
                lowerCase = IDN.toASCII(strSubstring).toLowerCase(Locale.US);
                if (!lowerCase.isEmpty()) {
                    while (i < lowerCase.length()) {
                        char cCharAt = lowerCase.charAt(i);
                        i = (cCharAt > 31 && cCharAt < 127 && " #%/:?@[\\]".indexOf(cCharAt) == -1) ? i + 1 : 0;
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
            lowerCase = se3Var;
            break;
        }
        int length2 = strSubstring.length() - 1;
        int i15 = 16;
        byte[] bArr = new byte[16];
        int i16 = 0;
        int i17 = -1;
        int i18 = 1;
        int i19 = -1;
        while (true) {
            try {
                if (i18 < length2) {
                    if (i16 != i15) {
                        int i20 = i18 + 2;
                        if (i20 > length2 || !strSubstring.regionMatches(i18, "::", i14, i13)) {
                            if (i16 != 0) {
                                if (strSubstring.regionMatches(i18, ServerSentEventKt.COLON, i14, 1)) {
                                    i18++;
                                } else if (strSubstring.regionMatches(i18, ".", i14, 1)) {
                                    int i21 = i16 - 2;
                                    int i22 = i21;
                                    int i23 = i17;
                                    while (true) {
                                        if (i23 < length2) {
                                            if (i22 != 16) {
                                                if (i22 != i21) {
                                                    if (strSubstring.charAt(i23) == '.') {
                                                        i23++;
                                                    }
                                                }
                                                int i24 = i23;
                                                int i25 = 0;
                                                while (true) {
                                                    int i26 = i21;
                                                    if (i24 < length2) {
                                                        char cCharAt2 = strSubstring.charAt(i24);
                                                        str3 = str3;
                                                        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                                                            if ((i25 != 0 || i23 == i24) && (i25 = ((i25 * 10) + cCharAt2) - 48) <= 255) {
                                                                i24++;
                                                                i21 = i26;
                                                                str3 = str3;
                                                            }
                                                        }
                                                    } else {
                                                        str3 = str3;
                                                    }
                                                    if (i24 - i23 != 0) {
                                                        bArr[i22] = (byte) i25;
                                                        i22++;
                                                        i23 = i24;
                                                        i21 = i26;
                                                        str3 = str3;
                                                    }
                                                }
                                            }
                                            str3 = str3;
                                        } else {
                                            str3 = str3;
                                            if (i22 == i16 + 2) {
                                                i16 += 2;
                                                i2 = 16;
                                            }
                                            if (byAddress == 0) {
                                                lowerCase = se3Var;
                                                break;
                                            }
                                            address = byAddress.getAddress();
                                            i3 = 16;
                                            if (address.length != 16) {
                                                a73.m199j();
                                                return se3Var;
                                            }
                                            i4 = 0;
                                            i5 = 0;
                                            i6 = -1;
                                            while (i4 < address.length) {
                                                i8 = i4;
                                                while (i8 < i3 && address[i8] == 0 && address[i8 + 1] == 0) {
                                                    i8 += 2;
                                                    i3 = 16;
                                                }
                                                i9 = i8 - i4;
                                                if (i9 > i5) {
                                                    i6 = i4;
                                                    i5 = i9;
                                                }
                                                i4 = i8 + 2;
                                                i3 = 16;
                                            }
                                            c2714qs = new C2714qs();
                                            i7 = 0;
                                            while (i7 < address.length) {
                                                if (i7 == i6) {
                                                    c2714qs.m9337c0(58);
                                                    i7 += i5;
                                                    if (i7 == 16) {
                                                        c2714qs.m9337c0(58);
                                                    }
                                                } else {
                                                    if (i7 > 0) {
                                                        c2714qs.m9337c0(58);
                                                    }
                                                    c2714qs.m9339e0(((address[i7] & 255) << 8) | (address[i7 + 1] & 255));
                                                    i7 += 2;
                                                }
                                            }
                                            lowerCase = c2714qs.m9332X();
                                        }
                                    }
                                }
                            }
                            i17 = i18;
                            i18 = i17;
                            i10 = 0;
                            while (i18 < length2) {
                                iM7511a = mj1.m7511a(strSubstring.charAt(i18));
                                if (iM7511a == -1) {
                                    break;
                                }
                                i10 = (i10 << 4) + iM7511a;
                                i18++;
                            }
                            i11 = i18 - i17;
                            if (i11 == 0 && i11 <= 4) {
                                int i27 = i16 + 1;
                                bArr[i16] = (byte) (255 & (i10 >>> 8));
                                i16 += 2;
                                bArr[i27] = (byte) (i10 & 255);
                                str3 = str3;
                                i13 = i13;
                                i14 = 0;
                                i15 = 16;
                            }
                        } else if (i19 == -1) {
                            i16 += 2;
                            if (i20 == length2) {
                                str3 = str3;
                                i19 = i16;
                                i2 = 16;
                            } else {
                                i17 = i20;
                                str3 = str3;
                                i19 = i16;
                                i18 = i17;
                                i10 = 0;
                                while (i18 < length2) {
                                    iM7511a = mj1.m7511a(strSubstring.charAt(i18));
                                    if (iM7511a == -1) {
                                        break;
                                        break;
                                    }
                                    i10 = (i10 << 4) + iM7511a;
                                    i18++;
                                }
                                i11 = i18 - i17;
                                if (i11 == 0) {
                                }
                            }
                        }
                        byAddress = se3Var;
                        if (byAddress == 0) {
                            lowerCase = se3Var;
                            break;
                        }
                        address = byAddress.getAddress();
                        i3 = 16;
                        if (address.length != 16) {
                            a73.m199j();
                            return se3Var;
                        }
                        i4 = 0;
                        i5 = 0;
                        i6 = -1;
                        while (i4 < address.length) {
                            i8 = i4;
                            while (i8 < i3) {
                                i8 += 2;
                                i3 = 16;
                            }
                            i9 = i8 - i4;
                            if (i9 > i5) {
                                i6 = i4;
                                i5 = i9;
                            }
                            i4 = i8 + 2;
                            i3 = 16;
                        }
                        c2714qs = new C2714qs();
                        i7 = 0;
                        while (i7 < address.length) {
                            if (i7 == i6) {
                                c2714qs.m9337c0(58);
                                i7 += i5;
                                if (i7 == 16) {
                                    c2714qs.m9337c0(58);
                                }
                            } else {
                                if (i7 > 0) {
                                    c2714qs.m9337c0(58);
                                }
                                c2714qs.m9339e0(((address[i7] & 255) << 8) | (address[i7 + 1] & 255));
                                i7 += 2;
                            }
                        }
                        lowerCase = c2714qs.m9332X();
                    }
                    str3 = str3;
                    byAddress = se3Var;
                    if (byAddress == 0) {
                        lowerCase = se3Var;
                        break;
                    }
                    address = byAddress.getAddress();
                    i3 = 16;
                    if (address.length != 16) {
                        a73.m199j();
                        return se3Var;
                    }
                    i4 = 0;
                    i5 = 0;
                    i6 = -1;
                    while (i4 < address.length) {
                        i8 = i4;
                        while (i8 < i3) {
                            i8 += 2;
                            i3 = 16;
                        }
                        i9 = i8 - i4;
                        if (i9 > i5) {
                            i6 = i4;
                            i5 = i9;
                        }
                        i4 = i8 + 2;
                        i3 = 16;
                    }
                    c2714qs = new C2714qs();
                    i7 = 0;
                    while (i7 < address.length) {
                        if (i7 == i6) {
                            c2714qs.m9337c0(58);
                            i7 += i5;
                            if (i7 == 16) {
                                c2714qs.m9337c0(58);
                            }
                        } else {
                            if (i7 > 0) {
                                c2714qs.m9337c0(58);
                            }
                            c2714qs.m9339e0(((address[i7] & 255) << 8) | (address[i7 + 1] & 255));
                            i7 += 2;
                        }
                    }
                    lowerCase = c2714qs.m9332X();
                } else {
                    str3 = str3;
                    i2 = i15;
                }
                if (i16 != i2) {
                    if (i19 == -1) {
                        byAddress = se3Var;
                    } else {
                        int i28 = i16 - i19;
                        System.arraycopy(bArr, i19, bArr, 16 - i28, i28);
                        Arrays.fill(bArr, i19, (16 - i16) + i19, (byte) 0);
                    }
                    if (byAddress == 0) {
                        lowerCase = se3Var;
                        break;
                    }
                    address = byAddress.getAddress();
                    i3 = 16;
                    if (address.length != 16) {
                        a73.m199j();
                        return se3Var;
                    }
                    i4 = 0;
                    i5 = 0;
                    i6 = -1;
                    while (i4 < address.length) {
                        i8 = i4;
                        while (i8 < i3) {
                            i8 += 2;
                            i3 = 16;
                        }
                        i9 = i8 - i4;
                        if (i9 > i5) {
                            i6 = i4;
                            i5 = i9;
                        }
                        i4 = i8 + 2;
                        i3 = 16;
                    }
                    c2714qs = new C2714qs();
                    i7 = 0;
                    while (i7 < address.length) {
                        if (i7 == i6) {
                            c2714qs.m9337c0(58);
                            i7 += i5;
                            if (i7 == 16) {
                                c2714qs.m9337c0(58);
                            }
                        } else {
                            if (i7 > 0) {
                                c2714qs.m9337c0(58);
                            }
                            c2714qs.m9339e0(((address[i7] & 255) << 8) | (address[i7 + 1] & 255));
                            i7 += 2;
                        }
                    }
                    lowerCase = c2714qs.m9332X();
                }
                byAddress = InetAddress.getByAddress(bArr);
                if (byAddress == 0) {
                    lowerCase = se3Var;
                    break;
                }
                address = byAddress.getAddress();
                i3 = 16;
                if (address.length != 16) {
                    a73.m199j();
                    return se3Var;
                }
                i4 = 0;
                i5 = 0;
                i6 = -1;
                while (i4 < address.length) {
                    i8 = i4;
                    while (i8 < i3) {
                        i8 += 2;
                        i3 = 16;
                    }
                    i9 = i8 - i4;
                    if (i9 > i5) {
                        i6 = i4;
                        i5 = i9;
                    }
                    i4 = i8 + 2;
                    i3 = 16;
                }
                c2714qs = new C2714qs();
                i7 = 0;
                while (i7 < address.length) {
                    if (i7 == i6) {
                        c2714qs.m9337c0(58);
                        i7 += i5;
                        if (i7 == 16) {
                            c2714qs.m9337c0(58);
                        }
                    } else {
                        if (i7 > 0) {
                            c2714qs.m9337c0(58);
                        }
                        c2714qs.m9339e0(((address[i7] & 255) << 8) | (address[i7 + 1] & 255));
                        i7 += 2;
                    }
                }
                lowerCase = c2714qs.m9332X();
            } catch (UnknownHostException unused2) {
                a73.m199j();
                return se3Var;
            }
        }
        if (lowerCase == 0) {
            C0522cg.m1952l("unexpected host: ".concat(hostName));
            return se3Var;
        }
        c1474gb.f5732d = lowerCase;
        int port = inetSocketAddress.getPort();
        if (port <= 0 || port > 65535) {
            C0522cg.m1952l(n32.m7629e(port, "unexpected port: "));
            return se3Var;
        }
        c1474gb.f5730b = port;
        if (((String) c1474gb.f5732d) == null) {
            C0522cg.m1953m(str3);
            return se3Var;
        }
        mj1 mj1Var = new mj1(c1474gb);
        bm0 bm0Var = new bm0(14, false);
        bm0Var.f1637c = new eg1(0);
        bm0Var.f1636b = mj1Var;
        bm0Var.m1560p("Host", mj1Var.f10646a + ServerSentEventKt.COLON + mj1Var.f10647b);
        bm0Var.m1560p(RtspHeaders.USER_AGENT, this.f8892c);
        if (str != null && str2 != null) {
            try {
                byte[] bytes = (str + ServerSentEventKt.COLON + str2).getBytes("ISO-8859-1");
                C1545hu.Companion.getClass();
                bm0Var.m1560p("Proxy-Authorization", "Basic " + C1331du.m3193d(bytes).mo3211a());
            } catch (UnsupportedEncodingException unused3) {
                a73.m199j();
                return se3Var;
            }
        }
        if (((mj1) bm0Var.f1636b) != null) {
            return new se3(bm0Var);
        }
        C0522cg.m1953m("url == null");
        return se3Var;
    }

    /* JADX INFO: renamed from: i */
    public final void m6663i(int i, j64 j64Var, k00 k00Var, boolean z, ms0 ms0Var, fl2 fl2Var) {
        synchronized (this.f8900k) {
            try {
                h23 h23Var = (h23) this.f8903n.remove(Integer.valueOf(i));
                if (h23Var != null) {
                    if (ms0Var != null) {
                        this.f8898i.m10128p(i, ms0.CANCEL);
                    }
                    if (j64Var != null) {
                        g23 g23Var = h23Var.f6306l;
                        if (fl2Var == null) {
                            fl2Var = new fl2();
                        }
                        g23Var.m4005l(j64Var, k00Var, z, fl2Var);
                    }
                    if (!m6672s()) {
                        m6674u();
                        m6668n(h23Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final e73[] m6664j() {
        e73[] e73VarArr;
        e73 e73Var;
        synchronized (this.f8900k) {
            e73VarArr = new e73[this.f8903n.size()];
            Iterator it = this.f8903n.values().iterator();
            int i = 0;
            while (it.hasNext()) {
                int i2 = i + 1;
                g23 g23Var = ((h23) it.next()).f6306l;
                synchronized (g23Var.f5557v) {
                    e73Var = g23Var.f5533I;
                }
                e73VarArr[i] = e73Var;
                i = i2;
            }
        }
        return e73VarArr;
    }

    /* JADX INFO: renamed from: k */
    public final int m6665k() {
        URI uriM6753a = kf1.m6753a(this.f8891b);
        return uriM6753a.getPort() != -1 ? uriM6753a.getPort() : this.f8890a.getPort();
    }

    /* JADX INFO: renamed from: l */
    public final k64 m6666l() {
        synchronized (this.f8900k) {
            try {
                j64 j64Var = this.f8911v;
                if (j64Var != null) {
                    return new k64(j64Var);
                }
                return new k64(j64.f8227o.m6334h("Connection closed"));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000c  */
    /* JADX INFO: renamed from: m */
    public final boolean m6667m(int i) {
        boolean z;
        synchronized (this.f8900k) {
            if (i < this.f8902m) {
                z = true;
                if ((i & 1) != 1) {
                    z = false;
                }
            } else {
                z = false;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: n */
    public final void m6668n(h23 h23Var) {
        if (this.f8915z && this.f8878D.isEmpty() && this.f8903n.isEmpty()) {
            this.f8915z = false;
            b52 b52Var = this.f8880F;
            if (b52Var != null) {
                synchronized (b52Var) {
                    int i = b52Var.f1325d;
                    if (i == 2 || i == 3) {
                        b52Var.f1325d = 1;
                    }
                    if (b52Var.f1325d == 4) {
                        b52Var.f1325d = 5;
                    }
                }
            }
        }
        if (h23Var.f14484c) {
            this.f8887M.m11322j(h23Var, false);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m6669o(Exception exc) {
        m6671r(0, ms0.INTERNAL_ERROR, j64.f8227o.m6333g(exc));
    }

    /* JADX INFO: renamed from: q */
    public final void m6670q() {
        synchronized (this.f8900k) {
            try {
                tt0 tt0Var = this.f8898i;
                tt0Var.getClass();
                try {
                    tt0Var.f16488b.m1439i();
                } catch (IOException e) {
                    tt0Var.f16487a.m6669o(e);
                }
                C2581nx c2581nx = new C2581nx(1);
                c2581nx.m7884i(7, this.f8895f);
                tt0 tt0Var2 = this.f8898i;
                tt0Var2.f16489c.m6997r(2, c2581nx);
                try {
                    tt0Var2.f16488b.m1436L(c2581nx);
                } catch (IOException e2) {
                    tt0Var2.f16487a.m6669o(e2);
                }
                int i = this.f8895f;
                if (i > 65535) {
                    this.f8898i.m10129z(0, i - 65535);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m6671r(int i, ms0 ms0Var, j64 j64Var) {
        synchronized (this.f8900k) {
            try {
                if (this.f8911v == null) {
                    this.f8911v = j64Var;
                    this.f8897h.m8892c(j64Var);
                }
                if (ms0Var != null && !this.f8912w) {
                    this.f8912w = true;
                    this.f8898i.m10126i(ms0Var, new byte[0]);
                }
                Iterator it = this.f8903n.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((Integer) entry.getKey()).intValue() > i) {
                        it.remove();
                        ((h23) entry.getValue()).f6306l.m4005l(j64Var, k00.f8818b, false, new fl2());
                        m6668n((h23) entry.getValue());
                    }
                }
                for (h23 h23Var : this.f8878D) {
                    h23Var.f6306l.m4005l(j64Var, k00.f8820d, true, new fl2());
                    m6668n(h23Var);
                }
                this.f8878D.clear();
                m6674u();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final boolean m6672s() {
        boolean z = false;
        while (true) {
            LinkedList linkedList = this.f8878D;
            if (linkedList.isEmpty() || this.f8903n.size() >= this.f8877C) {
                break;
            }
            m6673t((h23) linkedList.poll());
            z = true;
        }
        return z;
    }

    /* JADX INFO: renamed from: t */
    public final void m6673t(h23 h23Var) {
        boolean zM4002i;
        jd1.m6401A(h23Var.f6306l.f5534J == -1, "StreamId already assigned");
        this.f8903n.put(Integer.valueOf(this.f8902m), h23Var);
        if (!this.f8915z) {
            this.f8915z = true;
            b52 b52Var = this.f8880F;
            if (b52Var != null) {
                b52Var.m1331b();
            }
        }
        if (h23Var.f14484c) {
            this.f8887M.m11322j(h23Var, true);
        }
        g23 g23Var = h23Var.f6306l;
        int i = this.f8902m;
        jd1.m6452x(i, "the stream has been started with id %s", g23Var.f5534J == -1);
        g23Var.f5534J = i;
        u96 u96Var = g23Var.f5529E;
        g23Var.f5533I = new e73(u96Var, i, u96Var.f16848b, g23Var);
        g23 g23Var2 = g23Var.f5535K.f6306l;
        jd1.m6454z(g23Var2.f5545j != null);
        synchronized (g23Var2.f5537b) {
            jd1.m6401A(!g23Var2.f5541f, "Already allocated");
            g23Var2.f5541f = true;
        }
        synchronized (g23Var2.f5537b) {
            zM4002i = g23Var2.m4002i();
        }
        if (zM4002i) {
            g23Var2.f5545j.mo1552g();
        }
        wx4 wx4Var = g23Var2.f5538c;
        wx4Var.getClass();
        ((xp0) wx4Var.f18595b).m11360h();
        if (g23Var.f5531G) {
            tt0 tt0Var = g23Var.f5528D;
            boolean z = g23Var.f5535K.f6309o;
            int i2 = g23Var.f5534J;
            ArrayList arrayList = g23Var.f5558w;
            tt0Var.getClass();
            try {
                ni1 ni1Var = tt0Var.f16488b.f1494a;
                synchronized (ni1Var) {
                    if (ni1Var.f11174e) {
                        throw new IOException("closed");
                    }
                    ni1Var.m7736i(i2, arrayList, z);
                }
            } catch (IOException e) {
                tt0Var.f16487a.m6669o(e);
            }
            for (nz1 nz1Var : g23Var.f5535K.f6304j.f6392a) {
                nz1Var.mo7415A();
            }
            g23Var.f5558w = null;
            C2714qs c2714qs = g23Var.f5559x;
            if (c2714qs.f14365b > 0) {
                g23Var.f5529E.m10343a(g23Var.f5560y, g23Var.f5533I, c2714qs, g23Var.f5561z);
            }
            g23Var.f5531G = false;
        }
        rl2 rl2Var = h23Var.f6302h.f15522a;
        if ((rl2Var != rl2.f14862a && rl2Var != rl2.f14863b) || h23Var.f6309o) {
            this.f8898i.flush();
        }
        int i3 = this.f8902m;
        if (i3 < 2147483645) {
            this.f8902m = i3 + 2;
        } else {
            this.f8902m = Integer.MAX_VALUE;
            m6671r(Integer.MAX_VALUE, ms0.NO_ERROR, j64.f8227o.m6334h("Stream ids exhausted"));
        }
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10229a(this.f8901l.f17961c, "logId");
        u11VarM9565A.m10230b(this.f8890a, "address");
        return u11VarM9565A.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m6674u() {
        if (this.f8911v == null || !this.f8903n.isEmpty() || !this.f8878D.isEmpty() || this.f8914y) {
            return;
        }
        this.f8914y = true;
        b52 b52Var = this.f8880F;
        if (b52Var != null) {
            synchronized (b52Var) {
                try {
                    if (b52Var.f1325d != 6) {
                        b52Var.f1325d = 6;
                        ScheduledFuture scheduledFuture = b52Var.f1326e;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        ScheduledFuture scheduledFuture2 = b52Var.f1327f;
                        if (scheduledFuture2 != null) {
                            scheduledFuture2.cancel(false);
                            b52Var.f1327f = null;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        ti1 ti1Var = this.f8913x;
        if (ti1Var != null) {
            k64 k64VarM6666l = m6666l();
            synchronized (ti1Var) {
                try {
                    if (!ti1Var.f16125d) {
                        ti1Var.f16125d = true;
                        ti1Var.f16126e = k64VarM6666l;
                        LinkedHashMap linkedHashMap = ti1Var.f16124c;
                        ti1Var.f16124c = null;
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            try {
                                ((Executor) entry.getValue()).execute(new si1((a52) entry.getKey(), k64VarM6666l));
                            } catch (Throwable th2) {
                                ti1.f16121g.log(Level.SEVERE, "Failed to execute PingCallback", th2);
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            this.f8913x = null;
        }
        if (!this.f8912w) {
            this.f8912w = true;
            this.f8898i.m10126i(ms0.NO_ERROR, new byte[0]);
        }
        this.f8898i.close();
    }
}
