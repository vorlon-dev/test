package p000;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.common.util.concurrent.ListenableFuture;
import io.ktor.sse.ServerSentEventKt;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: u0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2856u0 implements ListenableFuture {

    /* JADX INFO: renamed from: d */
    public static final boolean f16643d;

    /* JADX INFO: renamed from: e */
    public static final f62 f16644e;

    /* JADX INFO: renamed from: f */
    public static final lh0 f16645f;

    /* JADX INFO: renamed from: v */
    public static final Object f16646v;

    /* JADX INFO: renamed from: a */
    public volatile Object f16647a;

    /* JADX INFO: renamed from: b */
    public volatile C1293d0 f16648b;

    /* JADX INFO: renamed from: c */
    public volatile C2772s0 f16649c;

    static {
        boolean z;
        Throwable th;
        lh0 c2348j0;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        f16643d = z;
        f16644e = new f62(AbstractC2856u0.class);
        Throwable th2 = null;
        try {
            c2348j0 = new C2725r0();
            th = null;
        } catch (Error | Exception e) {
            th = e;
            try {
                c2348j0 = new C1410f0(AtomicReferenceFieldUpdater.newUpdater(C2772s0.class, Thread.class, CmcdData.OBJECT_TYPE_AUDIO_ONLY), AtomicReferenceFieldUpdater.newUpdater(C2772s0.class, C2772s0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC2856u0.class, C2772s0.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractC2856u0.class, C1293d0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC2856u0.class, Object.class, CmcdData.OBJECT_TYPE_AUDIO_ONLY));
            } catch (Error | Exception e2) {
                th2 = e2;
                c2348j0 = new C2348j0();
            }
        }
        f16645f = c2348j0;
        if (th2 != null) {
            f62 f62Var = f16644e;
            Logger loggerM3558a = f62Var.m3558a();
            Level level = Level.SEVERE;
            loggerM3558a.log(level, "UnsafeAtomicHelper is broken!", th);
            f62Var.m3558a().log(level, "SafeAtomicHelper is broken!", th2);
        }
        f16646v = new Object();
    }

    /* JADX INFO: renamed from: e */
    public static void m10216e(AbstractC2856u0 abstractC2856u0, boolean z) {
        C1293d0 c1293d0 = null;
        while (true) {
            for (C2772s0 c2772s0Mo3501x = f16645f.mo3501x(abstractC2856u0); c2772s0Mo3501x != null; c2772s0Mo3501x = c2772s0Mo3501x.f15101b) {
                Thread thread = c2772s0Mo3501x.f15100a;
                if (thread != null) {
                    c2772s0Mo3501x.f15100a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z) {
                abstractC2856u0.mo9020i();
                z = false;
            }
            abstractC2856u0.mo6375c();
            C1293d0 c1293d1 = c1293d0;
            C1293d0 c1293d0Mo3500w = f16645f.mo3500w(abstractC2856u0);
            C1293d0 c1293d2 = c1293d1;
            while (c1293d0Mo3500w != null) {
                C1293d0 c1293d3 = c1293d0Mo3500w.f3343c;
                c1293d0Mo3500w.f3343c = c1293d2;
                c1293d2 = c1293d0Mo3500w;
                c1293d0Mo3500w = c1293d3;
            }
            while (c1293d2 != null) {
                c1293d0 = c1293d2.f3343c;
                Runnable runnable = c1293d2.f3341a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof RunnableC1503h0) {
                    RunnableC1503h0 runnableC1503h0 = (RunnableC1503h0) runnable;
                    abstractC2856u0 = runnableC1503h0.f6264a;
                    if (abstractC2856u0.f16647a == runnableC1503h0) {
                        if (f16645f.mo3498c(abstractC2856u0, runnableC1503h0, m10219h(runnableC1503h0.f6265b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = c1293d2.f3342b;
                    Objects.requireNonNull(executor);
                    m10217f(runnable, executor);
                }
                c1293d2 = c1293d0;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m10217f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            f16644e.m3558a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    /* JADX INFO: renamed from: g */
    public static Object m10218g(Object obj) throws ExecutionException {
        if (obj instanceof C3022y) {
            Throwable th = ((C3022y) obj).f19301b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof C0454b0) {
            throw new ExecutionException(((C0454b0) obj).f1236a);
        }
        if (obj == f16646v) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: h */
    public static Object m10219h(ListenableFuture listenableFuture) {
        Object obj;
        Throwable thM10226o;
        if (listenableFuture instanceof InterfaceC2443l0) {
            Object c3022y = ((AbstractC2856u0) listenableFuture).f16647a;
            if (c3022y instanceof C3022y) {
                C3022y c3022y2 = (C3022y) c3022y;
                if (c3022y2.f19300a) {
                    c3022y = c3022y2.f19301b != null ? new C3022y(c3022y2.f19301b, false) : C3022y.f19299d;
                }
            }
            Objects.requireNonNull(c3022y);
            return c3022y;
        }
        if ((listenableFuture instanceof AbstractC2856u0) && (thM10226o = ((AbstractC2856u0) listenableFuture).m10226o()) != null) {
            return new C0454b0(thM10226o);
        }
        boolean zIsCancelled = listenableFuture.isCancelled();
        boolean z = true;
        if ((!f16643d) && zIsCancelled) {
            C3022y c3022y3 = C3022y.f19299d;
            Objects.requireNonNull(c3022y3);
            return c3022y3;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    try {
                        obj = listenableFuture.get();
                        break;
                    } catch (Error e) {
                        e = e;
                        return new C0454b0(e);
                    }
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (Error | Exception e2) {
                e = e2;
                return new C0454b0(e);
            } catch (CancellationException e3) {
                if (zIsCancelled) {
                    return new C3022y(e3, false);
                }
                return new C0454b0(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + listenableFuture, e3));
            } catch (ExecutionException e4) {
                if (!zIsCancelled) {
                    return new C0454b0(e4.getCause());
                }
                return new C3022y(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + listenableFuture, e4), false);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        if (!zIsCancelled) {
            return obj == null ? f16646v : obj;
        }
        return new C3022y(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + listenableFuture), false);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    /* JADX INFO: renamed from: a */
    public void mo2193a(Runnable runnable, Executor executor) {
        C1293d0 c1293d0;
        C1293d0 c1293d1 = C1293d0.f3340d;
        jd1.m6448t(executor, "Executor was null.");
        if (!isDone() && (c1293d0 = this.f16648b) != c1293d1) {
            C1293d0 c1293d2 = new C1293d0(runnable, executor);
            do {
                c1293d2.f3343c = c1293d0;
                if (f16645f.mo3497b(this, c1293d0, c1293d2)) {
                    return;
                } else {
                    c1293d0 = this.f16648b;
                }
            } while (c1293d0 != c1293d1);
        }
        m10217f(runnable, executor);
    }

    /* JADX INFO: renamed from: b */
    public final void m10220b(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (ExecutionException e) {
                sb.append("FAILURE, cause=[");
                sb.append(e.getCause());
                sb.append("]");
                return;
            } catch (Exception e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        m10221d(obj, sb);
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        C3022y c3022y;
        Object obj = this.f16647a;
        if (!(obj == null) && !(obj instanceof RunnableC1503h0)) {
            return false;
        }
        if (f16643d) {
            c3022y = new C3022y(new CancellationException("Future.cancel() was called."), z);
        } else {
            c3022y = z ? C3022y.f19298c : C3022y.f19299d;
            Objects.requireNonNull(c3022y);
        }
        boolean z2 = false;
        while (true) {
            if (f16645f.mo3498c(this, obj, c3022y)) {
                m10216e(this, z);
                if (obj instanceof RunnableC1503h0) {
                    ListenableFuture listenableFuture = ((RunnableC1503h0) obj).f6265b;
                    if (listenableFuture instanceof InterfaceC2443l0) {
                        this = (AbstractC2856u0) listenableFuture;
                        obj = this.f16647a;
                        if ((obj == null) | (obj instanceof RunnableC1503h0)) {
                            z2 = true;
                        }
                    } else {
                        listenableFuture.cancel(z);
                    }
                }
                return true;
            }
            obj = this.f16647a;
            if (!(obj instanceof RunnableC1503h0)) {
                return z2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m10221d(Object obj, StringBuilder sb) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z;
        long j2;
        C2772s0 c2772s0 = C2772s0.f15099c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f16647a;
        if ((obj != null) && (!(obj instanceof RunnableC1503h0))) {
            return m10218g(obj);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C2772s0 c2772s1 = this.f16649c;
            if (c2772s1 != c2772s0) {
                C2772s0 c2772s2 = new C2772s0();
                z = true;
                while (true) {
                    lh0 lh0Var = f16645f;
                    lh0Var.mo3495J(c2772s2, c2772s1);
                    if (lh0Var.mo3499d(this, c2772s1, c2772s2)) {
                        j2 = j3;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                m10222k(c2772s2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f16647a;
                            if ((obj2 != null) && (!(obj2 instanceof RunnableC1503h0))) {
                                return m10218g(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m10222k(c2772s2);
                        break;
                    }
                    long j4 = j3;
                    c2772s1 = this.f16649c;
                    if (c2772s1 != c2772s0) {
                        j3 = j4;
                    }
                }
            }
            Object obj3 = this.f16647a;
            Objects.requireNonNull(obj3);
            return m10218g(obj3);
        }
        z = true;
        j2 = 0;
        while (nanos > j2) {
            Object obj4 = this.f16647a;
            if ((obj4 != null ? z : false) && (!(obj4 instanceof RunnableC1503h0))) {
                return m10218g(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbM7640p = n32.m7640p(j, "Waited ", ServerSentEventKt.SPACE);
        sbM7640p.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbM7640p.toString();
        if (nanos + 1000 < j2) {
            String strConcat = string3.concat(" (plus ");
            long j5 = -nanos;
            long jConvert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
            long nanos2 = j5 - timeUnit.toNanos(jConvert);
            boolean z2 = (jConvert == j2 || nanos2 > 1000) ? z : false;
            if (jConvert > j2) {
                String strConcat2 = strConcat + jConvert + ServerSentEventKt.SPACE + lowerCase;
                if (z2) {
                    strConcat2 = strConcat2.concat(",");
                }
                strConcat = strConcat2.concat(ServerSentEventKt.SPACE);
            }
            if (z2) {
                strConcat = strConcat + nanos2 + " nanoseconds ";
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(ba0.m1375n(string3, " for ", string));
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f16647a instanceof C3022y;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.f16647a;
        return (!(obj instanceof RunnableC1503h0)) & (obj != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public String mo6376j() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX INFO: renamed from: k */
    public final void m10222k(C2772s0 c2772s0) {
        c2772s0.f15100a = null;
        while (true) {
            C2772s0 c2772s1 = this.f16649c;
            if (c2772s1 == C2772s0.f15099c) {
                return;
            }
            C2772s0 c2772s2 = null;
            while (c2772s1 != null) {
                C2772s0 c2772s3 = c2772s1.f15101b;
                if (c2772s1.f15100a != null) {
                    c2772s2 = c2772s1;
                } else if (c2772s2 != null) {
                    c2772s2.f15101b = c2772s3;
                    if (c2772s2.f15100a == null) {
                    }
                } else if (!f16645f.mo3499d(this, c2772s1, c2772s3)) {
                }
                c2772s1 = c2772s3;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: l */
    public boolean m10223l(Object obj) {
        if (obj == null) {
            obj = f16646v;
        }
        if (!f16645f.mo3498c(this, null, obj)) {
            return false;
        }
        m10216e(this, false);
        return true;
    }

    /* JADX INFO: renamed from: m */
    public boolean m10224m(Throwable th) {
        th.getClass();
        if (!f16645f.mo3498c(this, null, new C0454b0(th))) {
            return false;
        }
        m10216e(this, false);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX INFO: renamed from: n */
    public boolean m10225n(ListenableFuture listenableFuture) {
        C0454b0 c0454b0;
        listenableFuture.getClass();
        Object obj = this.f16647a;
        if (obj != null) {
            if (obj instanceof C3022y) {
                listenableFuture.cancel(((C3022y) obj).f19300a);
            }
        } else if (listenableFuture.isDone()) {
            if (f16645f.mo3498c(this, null, m10219h(listenableFuture))) {
                m10216e(this, false);
                return true;
            }
        } else {
            RunnableC1503h0 runnableC1503h0 = new RunnableC1503h0(this, listenableFuture);
            if (f16645f.mo3498c(this, null, runnableC1503h0)) {
                try {
                    listenableFuture.mo2193a(runnableC1503h0, vm0.f17763a);
                    return true;
                } catch (Throwable th) {
                    try {
                        c0454b0 = new C0454b0(th);
                    } catch (Error | Exception unused) {
                        c0454b0 = C0454b0.f1235b;
                    }
                    f16645f.mo3498c(this, runnableC1503h0, c0454b0);
                    return true;
                }
            }
            obj = this.f16647a;
            if (obj instanceof C3022y) {
                listenableFuture.cancel(((C3022y) obj).f19300a);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final Throwable m10226o() {
        if (!(this instanceof InterfaceC2443l0)) {
            return null;
        }
        Object obj = this.f16647a;
        if (obj instanceof C0454b0) {
            return ((C0454b0) obj).f1236a;
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m10227p() {
        Object obj = this.f16647a;
        return (obj instanceof C3022y) && ((C3022y) obj).f19300a;
    }

    public String toString() {
        String strMo6376j;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m10220b(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.f16647a;
            if (obj instanceof RunnableC1503h0) {
                sb.append(", setFuture=[");
                ListenableFuture listenableFuture = ((RunnableC1503h0) obj).f6265b;
                try {
                    if (listenableFuture == this) {
                        sb.append("this future");
                    } else {
                        sb.append(listenableFuture);
                    }
                } catch (Exception e) {
                    e = e;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                } catch (StackOverflowError e2) {
                    e = e2;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                }
                sb.append("]");
            } else {
                try {
                    strMo6376j = mo6376j();
                    if (vx5.m10777r(strMo6376j)) {
                        strMo6376j = null;
                    }
                } catch (Exception | StackOverflowError e3) {
                    strMo6376j = "Exception thrown from implementation: " + e3.getClass();
                }
                if (strMo6376j != null) {
                    sb.append(", info=[");
                    sb.append(strMo6376j);
                    sb.append("]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                m10220b(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public void mo6375c() {
    }

    /* JADX INFO: renamed from: i */
    public void mo9020i() {
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        C2772s0 c2772s0 = C2772s0.f15099c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f16647a;
            if ((obj2 != null) & (!(obj2 instanceof RunnableC1503h0))) {
                return m10218g(obj2);
            }
            C2772s0 c2772s1 = this.f16649c;
            if (c2772s1 != c2772s0) {
                C2772s0 c2772s2 = new C2772s0();
                do {
                    lh0 lh0Var = f16645f;
                    lh0Var.mo3495J(c2772s2, c2772s1);
                    if (lh0Var.mo3499d(this, c2772s1, c2772s2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f16647a;
                            } else {
                                m10222k(c2772s2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof RunnableC1503h0))));
                        return m10218g(obj);
                    }
                    c2772s1 = this.f16649c;
                } while (c2772s1 != c2772s0);
            }
            Object obj3 = this.f16647a;
            Objects.requireNonNull(obj3);
            return m10218g(obj3);
        }
        throw new InterruptedException();
    }
}
