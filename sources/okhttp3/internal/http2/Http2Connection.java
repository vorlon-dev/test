package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import okhttp3.Headers;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.Lockable;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskQueue$schedule$2;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.flowcontrol.WindowCounter;
import p000.C2714qs;
import p000.InterfaceC0444at;
import p000.InterfaceC3105zs;
import p000.es0;
import p000.is0;
import p000.l91;
import p000.nz1;
import p000.pi1;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Http2Connection implements Closeable, Lockable {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: P */
    public static final Settings f12517P;

    /* JADX INFO: renamed from: A */
    public long f12518A;

    /* JADX INFO: renamed from: B */
    public long f12519B;

    /* JADX INFO: renamed from: C */
    public long f12520C;

    /* JADX INFO: renamed from: D */
    public long f12521D;

    /* JADX INFO: renamed from: E */
    public long f12522E;

    /* JADX INFO: renamed from: F */
    public final FlowControlListener f12523F;

    /* JADX INFO: renamed from: G */
    public final Settings f12524G;

    /* JADX INFO: renamed from: H */
    public Settings f12525H;

    /* JADX INFO: renamed from: I */
    public final WindowCounter f12526I;

    /* JADX INFO: renamed from: J */
    public long f12527J;

    /* JADX INFO: renamed from: K */
    public long f12528K;

    /* JADX INFO: renamed from: L */
    public final Socket f12529L;

    /* JADX INFO: renamed from: M */
    public final Http2Writer f12530M;

    /* JADX INFO: renamed from: N */
    public final ReaderRunnable f12531N;

    /* JADX INFO: renamed from: O */
    public final LinkedHashSet f12532O;

    /* JADX INFO: renamed from: a */
    public final Listener f12533a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f12534b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final String f12535c;

    /* JADX INFO: renamed from: d */
    public int f12536d;

    /* JADX INFO: renamed from: e */
    public int f12537e;

    /* JADX INFO: renamed from: f */
    public boolean f12538f;

    /* JADX INFO: renamed from: v */
    public final TaskRunner f12539v;

    /* JADX INFO: renamed from: w */
    public final TaskQueue f12540w;

    /* JADX INFO: renamed from: x */
    public final TaskQueue f12541x;

    /* JADX INFO: renamed from: y */
    public final TaskQueue f12542y;

    /* JADX INFO: renamed from: z */
    public final PushObserver f12543z;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        public final TaskRunner f12544a;

        /* JADX INFO: renamed from: b */
        public Socket f12545b;

        /* JADX INFO: renamed from: c */
        public String f12546c;

        /* JADX INFO: renamed from: d */
        public InterfaceC0444at f12547d;

        /* JADX INFO: renamed from: e */
        public InterfaceC3105zs f12548e;

        /* JADX INFO: renamed from: f */
        public Listener f12549f;

        /* JADX INFO: renamed from: g */
        public final PushObserver f12550g;

        /* JADX INFO: renamed from: h */
        public int f12551h;

        /* JADX INFO: renamed from: i */
        public FlowControlListener f12552i;

        public Builder(TaskRunner taskRunner) {
            taskRunner.getClass();
            this.f12544a = taskRunner;
            this.f12549f = Listener.f12553a;
            this.f12550g = PushObserver.f12610a;
            this.f12552i = FlowControlListener.None.f12486a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static abstract class Listener {
        public static final Companion Companion = new Companion();

        /* JADX INFO: renamed from: a */
        public static final Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1 f12553a = new Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1();

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Companion {
        }

        /* JADX INFO: renamed from: a */
        public void mo8388a(Http2Connection http2Connection, Settings settings) {
            settings.getClass();
        }

        /* JADX INFO: renamed from: c */
        public abstract void mo8389c(Http2Stream http2Stream);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class ReaderRunnable implements Http2Reader.Handler, l91 {

        /* JADX INFO: renamed from: a */
        public final Http2Reader f12554a;

        public ReaderRunnable(Http2Reader http2Reader) {
            this.f12554a = http2Reader;
        }

        /* JADX INFO: renamed from: a */
        public final void m8452a(final boolean z, final int i, InterfaceC0444at interfaceC0444at, final int i2) throws EOFException {
            boolean z2;
            boolean z3;
            interfaceC0444at.getClass();
            final Http2Connection http2Connection = Http2Connection.this;
            Companion companion = Http2Connection.Companion;
            if (i != 0 && (i & 1) == 0) {
                final C2714qs c2714qs = new C2714qs();
                long j = i2;
                interfaceC0444at.mo1223d(j);
                interfaceC0444at.mo4419u(j, c2714qs);
                TaskQueue.m8309c(http2Connection.f12541x, http2Connection.f12535c + '[' + i + "] onData", 0L, new l91(i, c2714qs, i2, z) { // from class: okhttp3.internal.http2.a

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ int f12616b;

                    /* JADX INFO: renamed from: c */
                    public final /* synthetic */ C2714qs f12617c;

                    /* JADX INFO: renamed from: d */
                    public final /* synthetic */ int f12618d;

                    @Override // p000.l91
                    public final Object invoke() {
                        Http2Connection http2Connection2 = this.f12615a;
                        int i3 = this.f12616b;
                        C2714qs c2714qs2 = this.f12617c;
                        int i4 = this.f12618d;
                        Http2Connection.Companion companion2 = Http2Connection.Companion;
                        try {
                            ((PushObserver.Companion.PushObserverCancel) http2Connection2.f12543z).getClass();
                            c2714qs2.skip(i4);
                            http2Connection2.f12530M.m8473Q(i3, ErrorCode.CANCEL);
                            synchronized (http2Connection2) {
                                http2Connection2.f12532O.remove(Integer.valueOf(i3));
                                Unit unit = Unit.INSTANCE;
                            }
                        } catch (IOException unused) {
                        }
                        return Unit.INSTANCE;
                    }
                }, 6);
                return;
            }
            Http2Stream http2StreamM8448i = http2Connection.m8448i(i);
            if (http2StreamM8448i == null) {
                Http2Connection.this.m8445Q(i, ErrorCode.PROTOCOL_ERROR);
                long j2 = i2;
                Http2Connection.this.m8451z(j2);
                interfaceC0444at.skip(j2);
                return;
            }
            TimeZone timeZone = _UtilJvmKt.f12194a;
            Http2Stream.FramingSource framingSource = http2StreamM8448i.f12583w;
            long j3 = i2;
            framingSource.getClass();
            long j4 = j3;
            while (true) {
                Http2Stream http2Stream = Http2Stream.this;
                if (j4 <= 0) {
                    TimeZone timeZone2 = _UtilJvmKt.f12194a;
                    http2Stream.f12577b.m8451z(j3);
                    Http2Stream http2Stream2 = Http2Stream.this;
                    http2Stream2.f12577b.f12523F.mo8428a(http2Stream2.f12578c);
                    break;
                }
                synchronized (http2Stream) {
                    z2 = framingSource.f12592b;
                    z3 = framingSource.f12594d.f14365b + j4 > framingSource.f12591a;
                    Unit unit = Unit.INSTANCE;
                }
                if (z3) {
                    interfaceC0444at.skip(j4);
                    Http2Stream.this.m8465e(ErrorCode.FLOW_CONTROL_ERROR);
                    break;
                }
                if (z2) {
                    interfaceC0444at.skip(j4);
                    break;
                }
                long jMo4419u = interfaceC0444at.mo4419u(j4, framingSource.f12593c);
                if (jMo4419u == -1) {
                    throw new EOFException();
                }
                j4 -= jMo4419u;
                Http2Stream http2Stream3 = Http2Stream.this;
                synchronized (http2Stream3) {
                    try {
                        if (framingSource.f12595e) {
                            framingSource.f12593c.m9343i();
                        } else {
                            C2714qs c2714qs2 = framingSource.f12594d;
                            boolean z4 = c2714qs2.f14365b == 0;
                            c2714qs2.mo6861h(framingSource.f12593c);
                            if (z4) {
                                http2Stream3.notifyAll();
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z) {
                http2StreamM8448i.m8469i(Headers.f12021b, true);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m8453b(int i, List list, boolean z) {
            Http2Connection http2Connection = Http2Connection.this;
            Companion companion = Http2Connection.Companion;
            int i2 = 1;
            if (i != 0 && (i & 1) == 0) {
                TaskQueue.m8309c(http2Connection.f12541x, http2Connection.f12535c + '[' + i + "] onHeaders", 0L, new C2616b(http2Connection, i, list, z), 6);
                return;
            }
            synchronized (http2Connection) {
                Http2Stream http2StreamM8448i = http2Connection.m8448i(i);
                if (http2StreamM8448i != null) {
                    Unit unit = Unit.INSTANCE;
                    http2StreamM8448i.m8469i(_UtilJvmKt.m8280h(list), z);
                    return;
                }
                if (http2Connection.f12538f) {
                    return;
                }
                if (i <= http2Connection.f12536d) {
                    return;
                }
                if (i % 2 == http2Connection.f12537e % 2) {
                    return;
                }
                Http2Stream http2Stream = new Http2Stream(i, http2Connection, false, z, _UtilJvmKt.m8280h(list));
                http2Connection.f12536d = i;
                http2Connection.f12534b.put(Integer.valueOf(i), http2Stream);
                TaskQueue.m8309c(http2Connection.f12539v.m8319d(), http2Connection.f12535c + '[' + i + "] onStream", 0L, new is0(i2, http2Connection, http2Stream), 6);
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m8454c(final int i, final int i2, boolean z) {
            Http2Connection http2Connection = Http2Connection.this;
            if (!z) {
                TaskQueue taskQueue = http2Connection.f12540w;
                String strM10665r = vc4.m10665r(new StringBuilder(), Http2Connection.this.f12535c, " ping");
                final Http2Connection http2Connection2 = Http2Connection.this;
                TaskQueue.m8309c(taskQueue, strM10665r, 0L, new l91() { // from class: ri1
                    @Override // p000.l91
                    public final Object invoke() {
                        Http2Connection http2Connection3 = http2Connection2;
                        try {
                            http2Connection3.f12530M.m8472L(i, i2, true);
                        } catch (IOException e) {
                            ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
                            http2Connection3.m8447b(errorCode, errorCode, e);
                        }
                        return Unit.INSTANCE;
                    }
                }, 6);
                return;
            }
            synchronized (http2Connection) {
                try {
                    if (i == 1) {
                        http2Connection.f12519B++;
                    } else if (i != 2) {
                        if (i == 3) {
                            http2Connection.notifyAll();
                        }
                        Unit unit = Unit.INSTANCE;
                    } else {
                        http2Connection.f12521D++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m8455d(int i, List list) {
            Http2Connection http2Connection = Http2Connection.this;
            synchronized (http2Connection) {
                if (http2Connection.f12532O.contains(Integer.valueOf(i))) {
                    http2Connection.m8445Q(i, ErrorCode.PROTOCOL_ERROR);
                    return;
                }
                http2Connection.f12532O.add(Integer.valueOf(i));
                TaskQueue.m8309c(http2Connection.f12541x, http2Connection.f12535c + '[' + i + "] onRequest", 0L, new C2616b(http2Connection, i, list), 6);
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m8456e(final int i, final ErrorCode errorCode) {
            final Http2Connection http2Connection = Http2Connection.this;
            Companion companion = Http2Connection.Companion;
            if (i != 0 && (i & 1) == 0) {
                TaskQueue.m8309c(http2Connection.f12541x, http2Connection.f12535c + '[' + i + "] onReset", 0L, new l91(i, errorCode) { // from class: okhttp3.internal.http2.c

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ int f12624b;

                    @Override // p000.l91
                    public final Object invoke() {
                        Http2Connection http2Connection2 = this.f12623a;
                        int i2 = this.f12624b;
                        ((PushObserver.Companion.PushObserverCancel) http2Connection2.f12543z).getClass();
                        synchronized (http2Connection2) {
                            http2Connection2.f12532O.remove(Integer.valueOf(i2));
                        }
                        return Unit.INSTANCE;
                    }
                }, 6);
                return;
            }
            Http2Stream http2StreamM8449o = http2Connection.m8449o(i);
            if (http2StreamM8449o != null) {
                synchronized (http2StreamM8449o) {
                    try {
                        if (http2StreamM8449o.m8466f() == null) {
                            http2StreamM8449o.f12574A = errorCode;
                            http2StreamM8449o.notifyAll();
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v12 */
        /* JADX WARN: Type inference failed for: r5v13 */
        /* JADX WARN: Type inference failed for: r5v8 */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // p000.l91
        public final Object invoke() throws Throwable {
            Throwable th;
            Http2Connection http2Connection = Http2Connection.this;
            Http2Reader http2Reader = this.f12554a;
            ErrorCode errorCode = ErrorCode.INTERNAL_ERROR;
            IOException iOException = null;
            try {
                try {
                    try {
                        if (!http2Reader.m8457b(true, this)) {
                            throw new IOException("Required SETTINGS preface not received");
                        }
                        do {
                            try {
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } while (http2Reader.m8457b(false, this));
                        ErrorCode errorCode2 = ErrorCode.NO_ERROR;
                        try {
                            errorCode = ErrorCode.CANCEL;
                            http2Connection.m8447b(errorCode2, errorCode, null);
                            this = errorCode2;
                        } catch (IOException e) {
                            iOException = e;
                            ErrorCode errorCode3 = ErrorCode.PROTOCOL_ERROR;
                            http2Connection.m8447b(errorCode3, errorCode3, iOException);
                            this = errorCode3;
                        }
                        _UtilCommonKt.m8257b(http2Reader);
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (IOException e2) {
                    iOException = e2;
                }
            } catch (Throwable th4) {
                th = th4;
            }
            this = errorCode;
            http2Connection.m8447b(this, errorCode, iOException);
            _UtilCommonKt.m8257b(http2Reader);
            throw th;
        }
    }

    static {
        Settings settings = new Settings();
        settings.m8481b(4, 65535);
        settings.m8481b(5, 16384);
        f12517P = settings;
    }

    public Http2Connection(Builder builder) {
        this.f12533a = builder.f12549f;
        String str = builder.f12546c;
        if (str == null) {
            nz1.m7896L("connectionName");
            throw null;
        }
        this.f12535c = str;
        this.f12537e = 3;
        TaskRunner taskRunner = builder.f12544a;
        this.f12539v = taskRunner;
        TaskQueue taskQueueM8319d = taskRunner.m8319d();
        this.f12540w = taskQueueM8319d;
        this.f12541x = taskRunner.m8319d();
        this.f12542y = taskRunner.m8319d();
        this.f12543z = builder.f12550g;
        this.f12523F = builder.f12552i;
        Settings settings = new Settings();
        settings.m8481b(4, 16777216);
        this.f12524G = settings;
        Settings settings2 = f12517P;
        this.f12525H = settings2;
        int i = 0;
        this.f12526I = new WindowCounter(0);
        this.f12528K = settings2.m8480a();
        Socket socket = builder.f12545b;
        if (socket == null) {
            nz1.m7896L("socket");
            throw null;
        }
        this.f12529L = socket;
        InterfaceC3105zs interfaceC3105zs = builder.f12548e;
        if (interfaceC3105zs == null) {
            nz1.m7896L("sink");
            throw null;
        }
        this.f12530M = new Http2Writer(interfaceC3105zs);
        InterfaceC0444at interfaceC0444at = builder.f12547d;
        if (interfaceC0444at == null) {
            nz1.m7896L("source");
            throw null;
        }
        this.f12531N = new ReaderRunnable(new Http2Reader(interfaceC0444at));
        this.f12532O = new LinkedHashSet();
        int i2 = builder.f12551h;
        if (i2 != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(i2);
            taskQueueM8319d.m8313d(new TaskQueue$schedule$2(str.concat(" ping"), new pi1(this, nanos, i)), nanos);
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m8444L(int i, boolean z, C2714qs c2714qs, long j) {
        long j2;
        long j3;
        int iMin;
        long j4;
        if (j == 0) {
            this.f12530M.m8476i(z, i, c2714qs, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j2 = this.f12527J;
                            j3 = this.f12528K;
                            if (j2 >= j3) {
                                if (!this.f12534b.containsKey(Integer.valueOf(i))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iMin = Math.min((int) Math.min(j, j3 - j2), this.f12530M.f12601c);
                j4 = iMin;
                this.f12527J += j4;
                Unit unit = Unit.INSTANCE;
            }
            j -= j4;
            this.f12530M.m8476i(z && j == 0, i, c2714qs, iMin);
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m8445Q(int i, ErrorCode errorCode) {
        TaskQueue.m8309c(this.f12540w, this.f12535c + '[' + i + "] writeSynReset", 0L, new es0(this, i, errorCode), 6);
    }

    /* JADX INFO: renamed from: S */
    public final void m8446S(final int i, final long j) {
        TaskQueue.m8309c(this.f12540w, this.f12535c + '[' + i + "] windowUpdate", 0L, new l91() { // from class: qi1
            @Override // p000.l91
            public final Object invoke() {
                Http2Connection http2Connection = this.f14165a;
                int i2 = i;
                long j2 = j;
                Http2Connection.Companion companion = Http2Connection.Companion;
                try {
                    http2Connection.f12530M.m8474S(i2, j2);
                } catch (IOException e) {
                    ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
                    http2Connection.m8447b(errorCode, errorCode, e);
                }
                return Unit.INSTANCE;
            }
        }, 6);
    }

    /* JADX INFO: renamed from: b */
    public final void m8447b(ErrorCode errorCode, ErrorCode errorCode2, IOException iOException) {
        int i;
        Object[] array;
        TimeZone timeZone = _UtilJvmKt.f12194a;
        try {
            m8450p(errorCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (this.f12534b.isEmpty()) {
                    array = null;
                } else {
                    array = this.f12534b.values().toArray(new Http2Stream[0]);
                    this.f12534b.clear();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        Http2Stream[] http2StreamArr = (Http2Stream[]) array;
        if (http2StreamArr != null) {
            for (Http2Stream http2Stream : http2StreamArr) {
                try {
                    http2Stream.m8463c(errorCode2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f12530M.close();
        } catch (IOException unused3) {
        }
        try {
            this.f12529L.close();
        } catch (IOException unused4) {
        }
        this.f12540w.m8315g();
        this.f12541x.m8315g();
        this.f12542y.m8315g();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m8447b(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
    }

    /* JADX INFO: renamed from: i */
    public final Http2Stream m8448i(int i) {
        Http2Stream http2Stream;
        synchronized (this) {
            http2Stream = (Http2Stream) this.f12534b.get(Integer.valueOf(i));
        }
        return http2Stream;
    }

    /* JADX INFO: renamed from: o */
    public final Http2Stream m8449o(int i) {
        Http2Stream http2Stream;
        synchronized (this) {
            http2Stream = (Http2Stream) this.f12534b.remove(Integer.valueOf(i));
            notifyAll();
        }
        return http2Stream;
    }

    /* JADX INFO: renamed from: p */
    public final void m8450p(ErrorCode errorCode) {
        synchronized (this.f12530M) {
            synchronized (this) {
                if (this.f12538f) {
                    return;
                }
                this.f12538f = true;
                int i = this.f12536d;
                Unit unit = Unit.INSTANCE;
                this.f12530M.m8478p(i, errorCode, _UtilCommonKt.f12192a);
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m8451z(long j) {
        synchronized (this) {
            try {
                WindowCounter.m8482b(this.f12526I, j, 0L, 2);
                long jM8483a = this.f12526I.m8483a();
                if (jM8483a >= this.f12524G.m8480a() / 2) {
                    m8446S(0, jM8483a);
                    WindowCounter.m8482b(this.f12526I, 0L, jM8483a, 1);
                }
                this.f12523F.mo8429b(this.f12526I);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
