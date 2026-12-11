package p000;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.common.util.concurrent.ListenableFuture;
import io.ktor.sse.ServerSentEventKt;
import java.util.Locale;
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

/* JADX INFO: renamed from: v0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2898v0 implements ListenableFuture {

    /* JADX INFO: renamed from: d */
    public static final boolean f17380d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e */
    public static final Logger f17381e = Logger.getLogger(AbstractC2898v0.class.getName());

    /* JADX INFO: renamed from: f */
    public static final jd1 f17382f;

    /* JADX INFO: renamed from: v */
    public static final Object f17383v;

    /* JADX INFO: renamed from: a */
    public volatile Object f17384a;

    /* JADX INFO: renamed from: b */
    public volatile C1339e0 f17385b;

    /* JADX INFO: renamed from: c */
    public volatile C2816t0 f17386c;

    static {
        jd1 c2396k0;
        try {
            c2396k0 = new C1461g0(AtomicReferenceFieldUpdater.newUpdater(C2816t0.class, Thread.class, CmcdData.OBJECT_TYPE_AUDIO_ONLY), AtomicReferenceFieldUpdater.newUpdater(C2816t0.class, C2816t0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC2898v0.class, C2816t0.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractC2898v0.class, C1339e0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC2898v0.class, Object.class, CmcdData.OBJECT_TYPE_AUDIO_ONLY));
            th = null;
        } catch (Throwable th) {
            th = th;
            c2396k0 = new C2396k0(5);
        }
        f17382f = c2396k0;
        if (th != null) {
            f17381e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f17383v = new Object();
    }

    /* JADX INFO: renamed from: c */
    public static void m10545c(AbstractC2898v0 abstractC2898v0) {
        C1339e0 c1339e0;
        C1339e0 c1339e1;
        C1339e0 c1339e2 = null;
        while (true) {
            C2816t0 c2816t0 = abstractC2898v0.f17386c;
            if (f17382f.mo3992h(abstractC2898v0, c2816t0, C2816t0.f15778c)) {
                while (c2816t0 != null) {
                    Thread thread = c2816t0.f15779a;
                    if (thread != null) {
                        c2816t0.f15779a = null;
                        LockSupport.unpark(thread);
                    }
                    c2816t0 = c2816t0.f15780b;
                }
                do {
                    c1339e0 = abstractC2898v0.f17385b;
                } while (!f17382f.mo3990f(abstractC2898v0, c1339e0, C1339e0.f3991d));
                while (true) {
                    c1339e1 = c1339e2;
                    c1339e2 = c1339e0;
                    if (c1339e2 == null) {
                        break;
                    }
                    c1339e0 = c1339e2.f3994c;
                    c1339e2.f3994c = c1339e1;
                }
                while (c1339e1 != null) {
                    c1339e2 = c1339e1.f3994c;
                    Runnable runnable = c1339e1.f3992a;
                    if (runnable instanceof RunnableC1552i0) {
                        RunnableC1552i0 runnableC1552i0 = (RunnableC1552i0) runnable;
                        abstractC2898v0 = runnableC1552i0.f6879a;
                        if (abstractC2898v0.f17384a == runnableC1552i0) {
                            if (f17382f.mo3991g(abstractC2898v0, runnableC1552i0, m10548f(runnableC1552i0.f6880b))) {
                            }
                        } else {
                            continue;
                        }
                    } else {
                        m10546d(runnable, c1339e1.f3993b);
                    }
                    c1339e1 = c1339e2;
                }
                return;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m10546d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            f17381e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    /* JADX INFO: renamed from: e */
    public static Object m10547e(Object obj) throws ExecutionException {
        if (obj instanceof C3068z) {
            Throwable th = ((C3068z) obj).f20181b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof C0501c0) {
            throw new ExecutionException(((C0501c0) obj).f1920a);
        }
        if (obj == f17383v) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: f */
    public static Object m10548f(ListenableFuture listenableFuture) {
        Object obj;
        if (listenableFuture instanceof AbstractC2898v0) {
            Object obj2 = ((AbstractC2898v0) listenableFuture).f17384a;
            if (!(obj2 instanceof C3068z)) {
                return obj2;
            }
            C3068z c3068z = (C3068z) obj2;
            if (c3068z.f20180a) {
                return c3068z.f20181b != null ? new C3068z(c3068z.f20181b, false) : C3068z.f20179d;
            }
            return obj2;
        }
        boolean zIsCancelled = listenableFuture.isCancelled();
        boolean z = true;
        if ((!f17380d) && zIsCancelled) {
            return C3068z.f20179d;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = listenableFuture.get();
                    break;
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException e) {
                if (zIsCancelled) {
                    return new C3068z(e, false);
                }
                return new C0501c0(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + listenableFuture, e));
            } catch (ExecutionException e2) {
                return new C0501c0(e2.getCause());
            } catch (Throwable th2) {
                return new C0501c0(th2);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj == null ? f17383v : obj;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    /* JADX INFO: renamed from: a */
    public final void mo2193a(Runnable runnable, Executor executor) {
        executor.getClass();
        C1339e0 c1339e0 = this.f17385b;
        C1339e0 c1339e1 = C1339e0.f3991d;
        if (c1339e0 != c1339e1) {
            C1339e0 c1339e2 = new C1339e0(runnable, executor);
            do {
                c1339e2.f3994c = c1339e0;
                if (f17382f.mo3990f(this, c1339e0, c1339e2)) {
                    return;
                } else {
                    c1339e0 = this.f17385b;
                }
            } while (c1339e0 != c1339e1);
        }
        m10546d(runnable, executor);
    }

    /* JADX INFO: renamed from: b */
    public final void m10549b(StringBuilder sb) {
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
            } catch (RuntimeException e) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e2) {
                sb.append("FAILURE, cause=[");
                sb.append(e2.getCause());
                sb.append("]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        C3068z c3068z;
        Object obj = this.f17384a;
        if (!(obj == null) && !(obj instanceof RunnableC1552i0)) {
            return false;
        }
        if (f17380d) {
            c3068z = new C3068z(new CancellationException("Future.cancel() was called."), z);
        } else {
            c3068z = z ? C3068z.f20178c : C3068z.f20179d;
        }
        boolean z2 = false;
        while (true) {
            if (f17382f.mo3991g(this, obj, c3068z)) {
                m10545c(this);
                if (!(obj instanceof RunnableC1552i0)) {
                    break;
                }
                ListenableFuture listenableFuture = ((RunnableC1552i0) obj).f6880b;
                if (!(listenableFuture instanceof AbstractC2898v0)) {
                    listenableFuture.cancel(z);
                    break;
                }
                this = (AbstractC2898v0) listenableFuture;
                obj = this.f17384a;
                if (!(obj == null) && !(obj instanceof RunnableC1552i0)) {
                    break;
                }
                z2 = true;
            } else {
                obj = this.f17384a;
                if (!(obj instanceof RunnableC1552i0)) {
                    return z2;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public final String m10550g() {
        Object obj = this.f17384a;
        if (obj instanceof RunnableC1552i0) {
            StringBuilder sb = new StringBuilder("setFuture=[");
            ListenableFuture listenableFuture = ((RunnableC1552i0) obj).f6880b;
            return vc4.m10665r(sb, listenableFuture == this ? "this future" : String.valueOf(listenableFuture), "]");
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z;
        C2816t0 c2816t0 = C2816t0.f15778c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f17384a;
        if ((obj != null) && (!(obj instanceof RunnableC1552i0))) {
            return m10547e(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C2816t0 c2816t1 = this.f17386c;
            if (c2816t1 != c2816t0) {
                C2816t0 c2816t2 = new C2816t0();
                z = true;
                while (true) {
                    jd1 jd1Var = f17382f;
                    jd1Var.mo3988U(c2816t2, c2816t1);
                    if (jd1Var.mo3992h(this, c2816t1, c2816t2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m10551h(c2816t2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f17384a;
                            if ((obj2 != null) && (!(obj2 instanceof RunnableC1552i0))) {
                                return m10547e(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m10551h(c2816t2);
                        break;
                    }
                    c2816t1 = this.f17386c;
                    if (c2816t1 == c2816t0) {
                    }
                }
            }
            return m10547e(this.f17384a);
        }
        z = true;
        while (nanos > 0) {
            Object obj3 = this.f17384a;
            if ((obj3 != null ? z : false) && (!(obj3 instanceof RunnableC1552i0))) {
                return m10547e(obj3);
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
        if (nanos + 1000 < 0) {
            String strConcat = string3.concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z2 = (jConvert == 0 || nanos2 > 1000) ? z : false;
            if (jConvert > 0) {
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

    /* JADX INFO: renamed from: h */
    public final void m10551h(C2816t0 c2816t0) {
        c2816t0.f15779a = null;
        while (true) {
            C2816t0 c2816t1 = this.f17386c;
            if (c2816t1 == C2816t0.f15778c) {
                return;
            }
            C2816t0 c2816t2 = null;
            while (c2816t1 != null) {
                C2816t0 c2816t3 = c2816t1.f15780b;
                if (c2816t1.f15779a != null) {
                    c2816t2 = c2816t1;
                } else if (c2816t2 != null) {
                    c2816t2.f15780b = c2816t3;
                    if (c2816t2.f15779a == null) {
                    }
                } else if (!f17382f.mo3992h(this, c2816t1, c2816t3)) {
                }
                c2816t1 = c2816t3;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f17384a instanceof C3068z;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f17384a;
        return (!(obj instanceof RunnableC1552i0)) & (obj != null);
    }

    public final String toString() {
        String strM10550g;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f17384a instanceof C3068z) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m10549b(sb);
        } else {
            try {
                strM10550g = m10550g();
            } catch (RuntimeException e) {
                strM10550g = "Exception thrown from implementation: " + e.getClass();
            }
            if (strM10550g != null && !strM10550g.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strM10550g);
                sb.append("]");
            } else if (isDone()) {
                m10549b(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        C2816t0 c2816t0 = C2816t0.f15778c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f17384a;
            if ((obj2 != null) & (!(obj2 instanceof RunnableC1552i0))) {
                return m10547e(obj2);
            }
            C2816t0 c2816t1 = this.f17386c;
            if (c2816t1 != c2816t0) {
                C2816t0 c2816t2 = new C2816t0();
                do {
                    jd1 jd1Var = f17382f;
                    jd1Var.mo3988U(c2816t2, c2816t1);
                    if (jd1Var.mo3992h(this, c2816t1, c2816t2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f17384a;
                            } else {
                                m10551h(c2816t2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof RunnableC1552i0))));
                        return m10547e(obj);
                    }
                    c2816t1 = this.f17386c;
                } while (c2816t1 != c2816t0);
            }
            return m10547e(this.f17384a);
        }
        throw new InterruptedException();
    }
}
