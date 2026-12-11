package okhttp3.internal.http2;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.common.C0104C;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.TimeZone;
import kotlin.Unit;
import okhttp3.Headers;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.Lockable;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.http2.flowcontrol.WindowCounter;
import p000.C0522cg;
import p000.C2412kf;
import p000.C2465le;
import p000.C2714qs;
import p000.ba0;
import p000.gu0;
import p000.h44;
import p000.vc4;
import p000.x34;
import p000.ze4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Http2Stream implements Lockable {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: A */
    public ErrorCode f12574A;

    /* JADX INFO: renamed from: B */
    public IOException f12575B;

    /* JADX INFO: renamed from: a */
    public final int f12576a;

    /* JADX INFO: renamed from: b */
    public final Http2Connection f12577b;

    /* JADX INFO: renamed from: c */
    public final WindowCounter f12578c;

    /* JADX INFO: renamed from: d */
    public long f12579d;

    /* JADX INFO: renamed from: e */
    public long f12580e;

    /* JADX INFO: renamed from: f */
    public final ArrayDeque f12581f;

    /* JADX INFO: renamed from: v */
    public boolean f12582v;

    /* JADX INFO: renamed from: w */
    public final FramingSource f12583w;

    /* JADX INFO: renamed from: x */
    public final FramingSink f12584x;

    /* JADX INFO: renamed from: y */
    public final StreamTimeout f12585y;

    /* JADX INFO: renamed from: z */
    public final StreamTimeout f12586z;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class FramingSink implements x34 {

        /* JADX INFO: renamed from: a */
        public final boolean f12587a;

        /* JADX INFO: renamed from: b */
        public final C2714qs f12588b = new C2714qs();

        /* JADX INFO: renamed from: c */
        public boolean f12589c;

        public FramingSink(boolean z) {
            this.f12587a = z;
        }

        /* JADX INFO: renamed from: b */
        public final void m8470b(boolean z) throws SocketTimeoutException {
            long jMin;
            boolean z2;
            Http2Stream http2Stream = Http2Stream.this;
            synchronized (http2Stream) {
                try {
                    http2Stream.f12586z.m6751j();
                    while (http2Stream.f12579d >= http2Stream.f12580e && !this.f12587a && !this.f12589c && http2Stream.m8466f() == null) {
                        try {
                            try {
                                http2Stream.wait();
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                throw new InterruptedIOException();
                            }
                        } catch (Throwable th) {
                            http2Stream.f12586z.m8471m();
                            throw th;
                        }
                    }
                    http2Stream.f12586z.m8471m();
                    http2Stream.m8462b();
                    jMin = Math.min(http2Stream.f12580e - http2Stream.f12579d, this.f12588b.f14365b);
                    http2Stream.f12579d += jMin;
                    z2 = z && jMin == this.f12588b.f14365b;
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            Http2Stream.this.f12586z.m6751j();
            try {
                Http2Stream http2Stream2 = Http2Stream.this;
                http2Stream2.f12577b.m8444L(http2Stream2.f12576a, z2, this.f12588b, jMin);
            } finally {
                Http2Stream.this.f12586z.m8471m();
            }
        }

        @Override // p000.x34
        /* JADX INFO: renamed from: c */
        public final ze4 mo3070c() {
            return Http2Stream.this.f12586z;
        }

        @Override // p000.x34, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws SocketTimeoutException {
            Http2Stream http2Stream = Http2Stream.this;
            TimeZone timeZone = _UtilJvmKt.f12194a;
            synchronized (http2Stream) {
                if (this.f12589c) {
                    return;
                }
                boolean z = http2Stream.m8466f() == null;
                Unit unit = Unit.INSTANCE;
                Http2Stream http2Stream2 = Http2Stream.this;
                if (!http2Stream2.f12584x.f12587a) {
                    if (this.f12588b.f14365b > 0) {
                        while (this.f12588b.f14365b > 0) {
                            m8470b(true);
                        }
                    } else if (z) {
                        http2Stream2.f12577b.m8444L(http2Stream2.f12576a, true, null, 0L);
                    }
                }
                Http2Stream http2Stream3 = Http2Stream.this;
                synchronized (http2Stream3) {
                    this.f12589c = true;
                    http2Stream3.notifyAll();
                    Unit unit2 = Unit.INSTANCE;
                }
                Http2Stream.this.f12577b.f12530M.flush();
                Http2Stream.this.m8461a();
            }
        }

        @Override // p000.x34, java.io.Flushable
        public final void flush() throws SocketTimeoutException {
            Http2Stream http2Stream = Http2Stream.this;
            TimeZone timeZone = _UtilJvmKt.f12194a;
            synchronized (http2Stream) {
                http2Stream.m8462b();
                Unit unit = Unit.INSTANCE;
            }
            while (this.f12588b.f14365b > 0) {
                m8470b(false);
                Http2Stream.this.f12577b.f12530M.flush();
            }
        }

        @Override // p000.x34
        /* JADX INFO: renamed from: v */
        public final void mo3071v(long j, C2714qs c2714qs) throws SocketTimeoutException {
            TimeZone timeZone = _UtilJvmKt.f12194a;
            C2714qs c2714qs2 = this.f12588b;
            c2714qs2.mo3071v(j, c2714qs);
            while (c2714qs2.f14365b >= PlaybackStateCompat.ACTION_PREPARE) {
                m8470b(false);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class FramingSource implements h44 {

        /* JADX INFO: renamed from: a */
        public final long f12591a;

        /* JADX INFO: renamed from: b */
        public boolean f12592b;

        /* JADX INFO: renamed from: c */
        public final C2714qs f12593c = new C2714qs();

        /* JADX INFO: renamed from: d */
        public final C2714qs f12594d = new C2714qs();

        /* JADX INFO: renamed from: e */
        public boolean f12595e;

        public FramingSource(long j, boolean z) {
            this.f12591a = j;
            this.f12592b = z;
        }

        @Override // p000.h44
        /* JADX INFO: renamed from: c */
        public final ze4 mo4418c() {
            return Http2Stream.this.f12585y;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            long j;
            Http2Stream http2Stream = Http2Stream.this;
            synchronized (http2Stream) {
                this.f12595e = true;
                C2714qs c2714qs = this.f12594d;
                j = c2714qs.f14365b;
                c2714qs.m9343i();
                http2Stream.notifyAll();
                Unit unit = Unit.INSTANCE;
            }
            if (j > 0) {
                Http2Stream http2Stream2 = Http2Stream.this;
                TimeZone timeZone = _UtilJvmKt.f12194a;
                http2Stream2.f12577b.m8451z(j);
            }
            Http2Stream.this.m8461a();
        }

        @Override // p000.h44
        /* JADX INFO: renamed from: u */
        public final long mo4419u(long j, C2714qs c2714qs) throws Throwable {
            boolean z;
            Throwable streamResetException;
            long j2;
            long jMo4419u;
            c2714qs.getClass();
            long j3 = 0;
            if (j < 0) {
                C0522cg.m1951k(ba0.m1372k(j, "byteCount < 0: "));
                return 0L;
            }
            while (true) {
                Http2Stream http2Stream = Http2Stream.this;
                synchronized (http2Stream) {
                    http2Stream.f12577b.getClass();
                    FramingSink framingSink = http2Stream.f12584x;
                    z = true;
                    boolean z2 = framingSink.f12589c || framingSink.f12587a;
                    if (z2) {
                        http2Stream.f12585y.m6751j();
                    }
                    try {
                        if (http2Stream.m8466f() == null || this.f12592b) {
                            streamResetException = null;
                        } else {
                            streamResetException = http2Stream.f12575B;
                            if (streamResetException == null) {
                                ErrorCode errorCodeM8466f = http2Stream.m8466f();
                                errorCodeM8466f.getClass();
                                streamResetException = new StreamResetException(errorCodeM8466f);
                            }
                        }
                        if (this.f12595e) {
                            throw new IOException("stream closed");
                        }
                        C2714qs c2714qs2 = this.f12594d;
                        long j4 = c2714qs2.f14365b;
                        if (j4 > j3) {
                            jMo4419u = c2714qs2.mo4419u(Math.min(j, j4), c2714qs);
                            WindowCounter.m8482b(http2Stream.f12578c, jMo4419u, 0L, 2);
                            long jM8483a = http2Stream.f12578c.m8483a();
                            if (streamResetException == null) {
                                j2 = j3;
                                if (jM8483a >= http2Stream.f12577b.f12524G.m8480a() / 2) {
                                    http2Stream.f12577b.m8446S(http2Stream.f12576a, jM8483a);
                                    WindowCounter.m8482b(http2Stream.f12578c, 0L, jM8483a, 1);
                                }
                            } else {
                                j2 = j3;
                            }
                            z = false;
                        } else {
                            j2 = j3;
                            if (this.f12592b || streamResetException != null) {
                                z = false;
                            } else {
                                try {
                                    http2Stream.wait();
                                } catch (InterruptedException unused) {
                                    Thread.currentThread().interrupt();
                                    throw new InterruptedIOException();
                                }
                            }
                            jMo4419u = -1;
                        }
                        if (z2) {
                            http2Stream.f12585y.m8471m();
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        if (z2) {
                            http2Stream.f12585y.m8471m();
                        }
                        throw th;
                    }
                }
                Http2Stream http2Stream2 = Http2Stream.this;
                http2Stream2.f12577b.f12523F.mo8428a(http2Stream2.f12578c);
                if (!z) {
                    if (jMo4419u != -1) {
                        return jMo4419u;
                    }
                    if (streamResetException == null) {
                        return -1L;
                    }
                    throw streamResetException;
                }
                j3 = j2;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class StreamTimeout extends C2412kf {
        public StreamTimeout() {
        }

        @Override // p000.C2412kf
        /* JADX INFO: renamed from: l */
        public final void mo3298l() {
            Http2Stream.this.m8465e(ErrorCode.CANCEL);
            Http2Connection http2Connection = Http2Stream.this.f12577b;
            synchronized (http2Connection) {
                long j = http2Connection.f12521D;
                long j2 = http2Connection.f12520C;
                if (j < j2) {
                    return;
                }
                http2Connection.f12520C = j2 + 1;
                http2Connection.f12522E = System.nanoTime() + C0104C.NANOS_PER_SECOND;
                Unit unit = Unit.INSTANCE;
                TaskQueue.m8309c(http2Connection.f12540w, vc4.m10665r(new StringBuilder(), http2Connection.f12535c, " ping"), 0L, new C2465le(http2Connection, 6), 6);
            }
        }

        /* JADX INFO: renamed from: m */
        public final void m8471m() throws SocketTimeoutException {
            if (m6752k()) {
                throw new SocketTimeoutException("timeout");
            }
        }
    }

    public Http2Stream(int i, Http2Connection http2Connection, boolean z, boolean z2, Headers headers) {
        http2Connection.getClass();
        this.f12576a = i;
        this.f12577b = http2Connection;
        this.f12578c = new WindowCounter(i);
        this.f12580e = http2Connection.f12525H.m8480a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f12581f = arrayDeque;
        this.f12583w = new FramingSource(http2Connection.f12524G.m8480a(), z2);
        this.f12584x = new FramingSink(z);
        this.f12585y = new StreamTimeout();
        this.f12586z = new StreamTimeout();
        if (headers == null) {
            if (m8467g()) {
                return;
            }
            C0522cg.m1953m("remotely-initiated streams should have headers");
            throw null;
        }
        if (m8467g()) {
            C0522cg.m1953m("locally-initiated streams shouldn't have headers yet");
            throw null;
        }
        arrayDeque.add(headers);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001c  */
    /* JADX INFO: renamed from: a */
    public final void m8461a() {
        boolean z;
        boolean zM8468h;
        TimeZone timeZone = _UtilJvmKt.f12194a;
        synchronized (this) {
            try {
                FramingSource framingSource = this.f12583w;
                if (framingSource.f12592b || !framingSource.f12595e) {
                    z = false;
                } else {
                    FramingSink framingSink = this.f12584x;
                    if (framingSink.f12587a || framingSink.f12589c) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                zM8468h = m8468h();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            m8463c(ErrorCode.CANCEL, null);
        } else {
            if (zM8468h) {
                return;
            }
            this.f12577b.m8449o(this.f12576a);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8462b() throws IOException {
        FramingSink framingSink = this.f12584x;
        if (framingSink.f12589c) {
            gu0.m4318i("stream closed");
            return;
        }
        if (framingSink.f12587a) {
            gu0.m4318i("stream finished");
            return;
        }
        if (m8466f() != null) {
            IOException iOException = this.f12575B;
            if (iOException != null) {
                throw iOException;
            }
            ErrorCode errorCodeM8466f = m8466f();
            errorCodeM8466f.getClass();
            throw new StreamResetException(errorCodeM8466f);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m8463c(ErrorCode errorCode, IOException iOException) {
        if (m8464d(errorCode, iOException)) {
            Http2Connection http2Connection = this.f12577b;
            http2Connection.getClass();
            http2Connection.f12530M.m8473Q(this.f12576a, errorCode);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m8464d(ErrorCode errorCode, IOException iOException) {
        TimeZone timeZone = _UtilJvmKt.f12194a;
        synchronized (this) {
            if (m8466f() != null) {
                return false;
            }
            this.f12574A = errorCode;
            this.f12575B = iOException;
            notifyAll();
            if (this.f12583w.f12592b && this.f12584x.f12587a) {
                return false;
            }
            Unit unit = Unit.INSTANCE;
            this.f12577b.m8449o(this.f12576a);
            return true;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m8465e(ErrorCode errorCode) {
        if (m8464d(errorCode, null)) {
            this.f12577b.m8445Q(this.f12576a, errorCode);
        }
    }

    /* JADX INFO: renamed from: f */
    public final ErrorCode m8466f() {
        ErrorCode errorCode;
        synchronized (this) {
            errorCode = this.f12574A;
        }
        return errorCode;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m8467g() {
        boolean z = (this.f12576a & 1) == 1;
        this.f12577b.getClass();
        return true == z;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m8468h() {
        synchronized (this) {
            try {
                if (m8466f() != null) {
                    return false;
                }
                FramingSource framingSource = this.f12583w;
                if (framingSource.f12592b || framingSource.f12595e) {
                    FramingSink framingSink = this.f12584x;
                    if ((framingSink.f12587a || framingSink.f12589c) && this.f12582v) {
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m8469i(Headers headers, boolean z) {
        boolean zM8468h;
        headers.getClass();
        TimeZone timeZone = _UtilJvmKt.f12194a;
        synchronized (this) {
            try {
                if (this.f12582v && headers.m8203a(":status") == null && headers.m8203a(":method") == null) {
                    this.f12583w.getClass();
                } else {
                    this.f12582v = true;
                    this.f12581f.add(headers);
                }
                if (z) {
                    this.f12583w.f12592b = true;
                }
                zM8468h = m8468h();
                notifyAll();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zM8468h) {
            return;
        }
        this.f12577b.m8449o(this.f12576a);
    }
}
