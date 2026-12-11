package okhttp3.internal.connection;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Dispatcher;
import okhttp3.EventListener;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.cache.CacheInterceptor;
import okhttp3.internal.concurrent.Lockable;
import okhttp3.internal.http.BridgeInterceptor;
import okhttp3.internal.http.CallServerInterceptor;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http.RetryAndFollowUpInterceptor;
import okhttp3.internal.platform.Platform;
import p000.C0522cg;
import p000.C2412kf;
import p000.dc0;
import p000.h10;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RealCall implements Call, Cloneable, Lockable {

    /* JADX INFO: renamed from: A */
    public Exchange f12344A;

    /* JADX INFO: renamed from: B */
    public boolean f12345B;

    /* JADX INFO: renamed from: C */
    public boolean f12346C;

    /* JADX INFO: renamed from: D */
    public boolean f12347D;

    /* JADX INFO: renamed from: E */
    public volatile boolean f12348E;

    /* JADX INFO: renamed from: F */
    public volatile Exchange f12349F;

    /* JADX INFO: renamed from: G */
    public final CopyOnWriteArrayList f12350G;

    /* JADX INFO: renamed from: a */
    public final OkHttpClient f12351a;

    /* JADX INFO: renamed from: b */
    public final Request f12352b;

    /* JADX INFO: renamed from: c */
    public final boolean f12353c;

    /* JADX INFO: renamed from: d */
    public final RealConnectionPool f12354d;

    /* JADX INFO: renamed from: e */
    public final EventListener f12355e;

    /* JADX INFO: renamed from: f */
    public final RealCall$timeout$1 f12356f;

    /* JADX INFO: renamed from: v */
    public final AtomicBoolean f12357v;

    /* JADX INFO: renamed from: w */
    public Object f12358w;

    /* JADX INFO: renamed from: x */
    public ExchangeFinder f12359x;

    /* JADX INFO: renamed from: y */
    public RealConnection f12360y;

    /* JADX INFO: renamed from: z */
    public boolean f12361z;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class AsyncCall implements Runnable {

        /* JADX INFO: renamed from: a */
        public final Callback f12362a;

        /* JADX INFO: renamed from: b */
        public volatile AtomicInteger f12363b = new AtomicInteger(0);

        public AsyncCall(Callback callback) {
            this.f12362a = callback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            OkHttpClient okHttpClient;
            String strConcat = "OkHttp ".concat(RealCall.this.f12352b.f12120a.m8219g());
            RealCall realCall = RealCall.this;
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            threadCurrentThread.setName(strConcat);
            try {
                realCall.f12356f.m6751j();
                boolean z = false;
                try {
                    try {
                        try {
                            this.f12362a.onResponse(realCall, realCall.m8382g());
                            okHttpClient = realCall.f12351a;
                        } catch (IOException e) {
                            e = e;
                            z = true;
                            if (z) {
                                Platform.Companion.getClass();
                                Platform.f12639a.mo8498j("Callback failure for ".concat(RealCall.m8377a(realCall)), e, 4);
                            } else {
                                this.f12362a.onFailure(realCall, e);
                            }
                            okHttpClient = realCall.f12351a;
                        } catch (Throwable th) {
                            th = th;
                            z = true;
                            realCall.cancel();
                            if (!z) {
                                IOException iOException = new IOException("canceled due to " + th);
                                dc0.m2966G(iOException, th);
                                this.f12362a.onFailure(realCall, iOException);
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        realCall.f12351a.f12054a.m8199d(this);
                        throw th2;
                    }
                } catch (IOException e2) {
                    e = e2;
                } catch (Throwable th3) {
                    th = th3;
                }
                okHttpClient.f12054a.m8199d(this);
                threadCurrentThread.setName(name);
            } catch (Throwable th4) {
                threadCurrentThread.setName(name);
                throw th4;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class CallReference extends WeakReference<RealCall> {

        /* JADX INFO: renamed from: a */
        public final Object f12365a;

        public CallReference(RealCall realCall, Object obj) {
            super(realCall);
            this.f12365a = obj;
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [okhttp3.internal.connection.RealCall$timeout$1, ze4] */
    public RealCall(OkHttpClient okHttpClient, Request request, boolean z) {
        okHttpClient.getClass();
        request.getClass();
        this.f12351a = okHttpClient;
        this.f12352b = request;
        this.f12353c = z;
        this.f12354d = okHttpClient.f12053E.f11980a;
        okHttpClient.f12057d.getClass();
        TimeZone timeZone = _UtilJvmKt.f12194a;
        this.f12355e = EventListener.f12015a;
        ?? r2 = new C2412kf() { // from class: okhttp3.internal.connection.RealCall$timeout$1
            @Override // p000.C2412kf
            /* JADX INFO: renamed from: l */
            public final void mo3298l() {
                this.f12366m.cancel();
            }
        };
        r2.mo6320g(0L, TimeUnit.MILLISECONDS);
        this.f12356f = r2;
        this.f12357v = new AtomicBoolean();
        this.f12347D = true;
        this.f12350G = new CopyOnWriteArrayList();
    }

    /* JADX INFO: renamed from: a */
    public static final String m8377a(RealCall realCall) {
        StringBuilder sb = new StringBuilder();
        sb.append(realCall.f12348E ? "canceled " : "");
        sb.append(realCall.f12353c ? "web socket" : "call");
        sb.append(" to ");
        sb.append(realCall.f12352b.f12120a.m8219g());
        return sb.toString();
    }

    @Override // okhttp3.Call
    /* JADX INFO: renamed from: b */
    public final boolean mo8180b() {
        return this.f12348E;
    }

    /* JADX INFO: renamed from: c */
    public final IOException m8378c(IOException iOException) {
        IOException interruptedIOException;
        Socket socketM8385j;
        TimeZone timeZone = _UtilJvmKt.f12194a;
        RealConnection realConnection = this.f12360y;
        if (realConnection != null) {
            synchronized (realConnection) {
                socketM8385j = m8385j();
            }
            if (this.f12360y == null) {
                if (socketM8385j != null) {
                    _UtilJvmKt.m8275c(socketM8385j);
                }
                this.f12355e.getClass();
            } else if (socketM8385j != null) {
                C0522cg.m1953m("Check failed.");
                return null;
            }
        }
        if (!this.f12361z && m6752k()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        EventListener eventListener = this.f12355e;
        if (iOException == null) {
            eventListener.getClass();
            return interruptedIOException;
        }
        interruptedIOException.getClass();
        eventListener.getClass();
        return interruptedIOException;
    }

    @Override // okhttp3.Call
    public final void cancel() {
        if (this.f12348E) {
            return;
        }
        this.f12348E = true;
        Exchange exchange = this.f12349F;
        if (exchange != null) {
            exchange.f12321d.cancel();
        }
        Iterator it = this.f12350G.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((RoutePlanner.Plan) it.next()).cancel();
        }
        this.f12355e.getClass();
    }

    public final Object clone() {
        return new RealCall(this.f12351a, this.f12352b, this.f12353c);
    }

    /* JADX INFO: renamed from: d */
    public final void m8379d(Callback callback) {
        AsyncCall asyncCallM8197b;
        if (!this.f12357v.compareAndSet(false, true)) {
            C0522cg.m1953m("Already Executed");
            return;
        }
        Platform.Companion.getClass();
        this.f12358w = Platform.f12639a.mo8493h();
        this.f12355e.getClass();
        Dispatcher dispatcher = this.f12351a.f12054a;
        AsyncCall asyncCall = new AsyncCall(callback);
        dispatcher.getClass();
        synchronized (dispatcher) {
            try {
                dispatcher.f12010b.add(asyncCall);
                if (!this.f12353c && (asyncCallM8197b = dispatcher.m8197b(this.f12352b.f12120a.f12027d)) != null) {
                    asyncCall.f12363b = asyncCallM8197b.f12363b;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        dispatcher.m8200e();
    }

    /* JADX INFO: renamed from: e */
    public final Response m8380e() {
        if (!this.f12357v.compareAndSet(false, true)) {
            C0522cg.m1953m("Already Executed");
            return null;
        }
        m6751j();
        Platform.Companion.getClass();
        this.f12358w = Platform.f12639a.mo8493h();
        this.f12355e.getClass();
        try {
            Dispatcher dispatcher = this.f12351a.f12054a;
            synchronized (dispatcher) {
                dispatcher.f12012d.add(this);
            }
            Response responseM8382g = m8382g();
            Dispatcher dispatcher2 = this.f12351a.f12054a;
            dispatcher2.getClass();
            dispatcher2.m8198c(dispatcher2.f12012d, this);
            return responseM8382g;
        } catch (Throwable th) {
            Dispatcher dispatcher3 = this.f12351a.f12054a;
            dispatcher3.getClass();
            dispatcher3.m8198c(dispatcher3.f12012d, this);
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m8381f(boolean z) {
        Exchange exchange;
        synchronized (this) {
            if (!this.f12347D) {
                throw new IllegalStateException("released");
            }
            Unit unit = Unit.INSTANCE;
        }
        if (z && (exchange = this.f12349F) != null) {
            exchange.f12321d.cancel();
            exchange.f12318a.m8383h(exchange, true, true, null);
        }
        this.f12344A = null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0083  */
    /* JADX INFO: renamed from: g */
    public final Response m8382g() {
        ArrayList arrayList = new ArrayList();
        h10.m4392v0(this.f12351a.f12055b, arrayList);
        arrayList.add(new RetryAndFollowUpInterceptor(this.f12351a));
        arrayList.add(new BridgeInterceptor(this.f12351a.f12063j));
        arrayList.add(new CacheInterceptor(this.f12351a.f12064k));
        arrayList.add(ConnectInterceptor.f12291a);
        if (!this.f12353c) {
            h10.m4392v0(this.f12351a.f12056c, arrayList);
        }
        arrayList.add(new CallServerInterceptor(this.f12353c));
        Request request = this.f12352b;
        OkHttpClient okHttpClient = this.f12351a;
        RealInterceptorChain realInterceptorChain = new RealInterceptorChain(this, arrayList, 0, null, request, okHttpClient.f12077x, okHttpClient.f12078y, okHttpClient.f12079z);
        boolean z = false;
        try {
            try {
                Response responseM8418b = realInterceptorChain.m8418b(this.f12352b);
                if (this.f12348E) {
                    _UtilCommonKt.m8257b(responseM8418b);
                    throw new IOException("Canceled");
                }
                m8384i(null);
                return responseM8418b;
            } catch (IOException e) {
                z = true;
                IOException iOExceptionM8384i = m8384i(e);
                iOExceptionM8384i.getClass();
                throw iOExceptionM8384i;
            }
        } catch (Throwable th) {
            if (!z) {
                m8384i(null);
            }
            throw th;
        }
        if (!z) {
            m8384i(null);
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0020 A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:8:0x0011, B:17:0x0020, B:19:0x0024, B:20:0x0026, B:22:0x002a, B:27:0x0033, B:29:0x0037, B:34:0x0040, B:14:0x001a), top: B:54:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0024 A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:8:0x0011, B:17:0x0020, B:19:0x0024, B:20:0x0026, B:22:0x002a, B:27:0x0033, B:29:0x0037, B:34:0x0040, B:14:0x001a), top: B:54:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0030  */
    /* JADX INFO: renamed from: h */
    public final IOException m8383h(Exchange exchange, boolean z, boolean z2, IOException iOException) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        exchange.getClass();
        if (exchange.equals(this.f12349F)) {
            synchronized (this) {
                z3 = false;
                if (z) {
                    try {
                        if (this.f12345B) {
                            if (z) {
                                this.f12345B = false;
                            }
                            if (z2) {
                                this.f12346C = false;
                            }
                            z5 = this.f12345B;
                            if (z5) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            if (!z5) {
                                z3 = true;
                            }
                            z4 = z3;
                            z3 = z6;
                        } else if (z2 || !this.f12346C) {
                            z4 = false;
                        } else {
                            if (z) {
                                this.f12345B = false;
                            }
                            if (z2) {
                                this.f12346C = false;
                            }
                            z5 = this.f12345B;
                            if (z5 || this.f12346C) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (!z5 && !this.f12346C && !this.f12347D) {
                                z3 = true;
                            }
                            z4 = z3;
                            z3 = z6;
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    if (z2) {
                    }
                    z4 = false;
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            if (z3) {
                this.f12349F = null;
                RealConnection realConnection = this.f12360y;
                if (realConnection != null) {
                    synchronized (realConnection) {
                        realConnection.f12372F++;
                    }
                }
            }
            if (z4) {
                return m8378c(iOException);
            }
        }
        return iOException;
    }

    /* JADX INFO: renamed from: i */
    public final IOException m8384i(IOException iOException) {
        boolean z;
        synchronized (this) {
            try {
                z = false;
                if (this.f12347D) {
                    this.f12347D = false;
                    if (!this.f12345B && !this.f12346C) {
                        z = true;
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z ? m8378c(iOException) : iOException;
    }

    /* JADX INFO: renamed from: j */
    public final Socket m8385j() {
        RealConnection realConnection = this.f12360y;
        realConnection.getClass();
        TimeZone timeZone = _UtilJvmKt.f12194a;
        ArrayList arrayList = realConnection.f12375I;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (nz1.m7903b(((Reference) it.next()).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            C0522cg.m1953m("Check failed.");
            return null;
        }
        arrayList.remove(i);
        this.f12360y = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        realConnection.f12376J = System.nanoTime();
        RealConnectionPool realConnectionPool = this.f12354d;
        ConcurrentLinkedQueue concurrentLinkedQueue = realConnectionPool.f12394g;
        TimeZone timeZone2 = _UtilJvmKt.f12194a;
        if (!realConnection.f12369C && realConnectionPool.f12388a != 0) {
            realConnectionPool.f12392e.m8313d(realConnectionPool.f12393f, 0L);
            return null;
        }
        realConnection.f12369C = true;
        concurrentLinkedQueue.remove(realConnection);
        if (concurrentLinkedQueue.isEmpty()) {
            realConnectionPool.f12392e.m8311a();
        }
        Address address = realConnection.f12379d.f12177a;
        address.getClass();
        RealConnectionPool.AddressState addressState = (RealConnectionPool.AddressState) realConnectionPool.f12391d.get(address);
        if (addressState == null) {
            return realConnection.f12381f;
        }
        realConnectionPool.m8395b(addressState);
        throw null;
    }

    /* JADX INFO: renamed from: k */
    public final void m8386k() {
        if (this.f12361z) {
            C0522cg.m1953m("Check failed.");
        } else {
            this.f12361z = true;
            m6752k();
        }
    }
}
