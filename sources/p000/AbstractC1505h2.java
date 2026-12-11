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

/* JADX INFO: renamed from: h2 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1505h2 implements ListenableFuture {

    /* JADX INFO: renamed from: d */
    public static final boolean f6290d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e */
    public static final Logger f6291e = Logger.getLogger(AbstractC1505h2.class.getName());

    /* JADX INFO: renamed from: f */
    public static final tx3 f6292f;

    /* JADX INFO: renamed from: v */
    public static final Object f6293v;

    /* JADX INFO: renamed from: a */
    public volatile Object f6294a;

    /* JADX INFO: renamed from: b */
    public volatile C1297d2 f6295b;

    /* JADX INFO: renamed from: c */
    public volatile C1463g2 f6296c;

    static {
        tx3 c1412f2;
        try {
            c1412f2 = new C1341e2(AtomicReferenceFieldUpdater.newUpdater(C1463g2.class, Thread.class, CmcdData.OBJECT_TYPE_AUDIO_ONLY), AtomicReferenceFieldUpdater.newUpdater(C1463g2.class, C1463g2.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC1505h2.class, C1463g2.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractC1505h2.class, C1297d2.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC1505h2.class, Object.class, CmcdData.OBJECT_TYPE_AUDIO_ONLY));
            th = null;
        } catch (Throwable th) {
            th = th;
            c1412f2 = new C1412f2();
        }
        f6292f = c1412f2;
        if (th != null) {
            f6291e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f6293v = new Object();
    }

    /* JADX INFO: renamed from: d */
    public static void m4398d(AbstractC1505h2 abstractC1505h2) {
        C1463g2 c1463g2;
        C1297d2 c1297d2;
        C1297d2 c1297d3;
        C1297d2 c1297d4;
        do {
            c1463g2 = abstractC1505h2.f6296c;
        } while (!f6292f.mo3280g(abstractC1505h2, c1463g2, C1463g2.f5515c));
        while (true) {
            c1297d2 = null;
            if (c1463g2 == null) {
                break;
            }
            Thread thread = c1463g2.f5516a;
            if (thread != null) {
                c1463g2.f5516a = null;
                LockSupport.unpark(thread);
            }
            c1463g2 = c1463g2.f5517b;
        }
        abstractC1505h2.mo4403c();
        do {
            c1297d3 = abstractC1505h2.f6295b;
        } while (!f6292f.mo3278e(abstractC1505h2, c1297d3, C1297d2.f3387d));
        while (true) {
            c1297d4 = c1297d2;
            c1297d2 = c1297d3;
            if (c1297d2 == null) {
                break;
            }
            c1297d3 = c1297d2.f3390c;
            c1297d2.f3390c = c1297d4;
        }
        while (c1297d4 != null) {
            C1297d2 c1297d5 = c1297d4.f3390c;
            m4399e(c1297d4.f3388a, c1297d4.f3389b);
            c1297d4 = c1297d5;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m4399e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            f6291e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    /* JADX INFO: renamed from: f */
    public static Object m4400f(Object obj) throws ExecutionException {
        if (obj instanceof C0456b2) {
            Throwable th = ((C0456b2) obj).f1258b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof C0503c2) {
            throw new ExecutionException(((C0503c2) obj).f1974a);
        }
        if (obj == f6293v) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: g */
    public static Object m4401g(AbstractC1505h2 abstractC1505h2) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = abstractC1505h2.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    /* JADX INFO: renamed from: a */
    public final void mo2193a(Runnable runnable, Executor executor) {
        executor.getClass();
        C1297d2 c1297d2 = this.f6295b;
        C1297d2 c1297d3 = C1297d2.f3387d;
        if (c1297d2 != c1297d3) {
            C1297d2 c1297d4 = new C1297d2(runnable, executor);
            do {
                c1297d4.f3390c = c1297d2;
                if (f6292f.mo3278e(this, c1297d2, c1297d4)) {
                    return;
                } else {
                    c1297d2 = this.f6295b;
                }
            } while (c1297d2 != c1297d3);
        }
        m4399e(runnable, executor);
    }

    /* JADX INFO: renamed from: b */
    public final void m4402b(StringBuilder sb) {
        try {
            Object objM4401g = m4401g(this);
            sb.append("SUCCESS, result=[");
            sb.append(objM4401g == this ? "this future" : String.valueOf(objM4401g));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        C0456b2 c0456b2;
        Object obj = this.f6294a;
        if (obj == null) {
            if (f6290d) {
                c0456b2 = new C0456b2(new CancellationException("Future.cancel() was called."), z);
            } else {
                c0456b2 = z ? C0456b2.f1255c : C0456b2.f1256d;
            }
            if (f6292f.mo3279f(this, obj, c0456b2)) {
                m4398d(this);
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        C1463g2 c1463g2 = C1463g2.f5515c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f6294a;
        if (obj != null) {
            return m4400f(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C1463g2 c1463g3 = this.f6296c;
            if (c1463g3 != c1463g2) {
                C1463g2 c1463g4 = new C1463g2();
                while (true) {
                    tx3 tx3Var = f6292f;
                    tx3Var.mo3281v(c1463g4, c1463g3);
                    if (tx3Var.mo3280g(this, c1463g3, c1463g4)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m4405i(c1463g4);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f6294a;
                            if (obj2 != null) {
                                return m4400f(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m4405i(c1463g4);
                        break;
                    }
                    c1463g3 = this.f6296c;
                    if (c1463g3 == c1463g2) {
                    }
                }
            }
            return m4400f(this.f6294a);
        }
        while (nanos > 0) {
            Object obj3 = this.f6294a;
            if (obj3 != null) {
                return m4400f(obj3);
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
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strConcat2 = strConcat + jConvert + ServerSentEventKt.SPACE + lowerCase;
                if (z) {
                    strConcat2 = strConcat2.concat(",");
                }
                strConcat = strConcat2.concat(ServerSentEventKt.SPACE);
            }
            if (z) {
                strConcat = strConcat + nanos2 + " nanoseconds ";
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(ba0.m1375n(string3, " for ", string));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public String mo4404h() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX INFO: renamed from: i */
    public final void m4405i(C1463g2 c1463g2) {
        c1463g2.f5516a = null;
        while (true) {
            C1463g2 c1463g3 = this.f6296c;
            if (c1463g3 == C1463g2.f5515c) {
                return;
            }
            C1463g2 c1463g4 = null;
            while (c1463g3 != null) {
                C1463g2 c1463g5 = c1463g3.f5517b;
                if (c1463g3.f5516a != null) {
                    c1463g4 = c1463g3;
                } else if (c1463g4 != null) {
                    c1463g4.f5517b = c1463g5;
                    if (c1463g4.f5516a == null) {
                    }
                } else if (!f6292f.mo3280g(this, c1463g3, c1463g5)) {
                }
                c1463g3 = c1463g5;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f6294a instanceof C0456b2;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f6294a != null;
    }

    /* JADX INFO: renamed from: j */
    public boolean m4406j(Object obj) {
        if (obj == null) {
            obj = f6293v;
        }
        if (!f6292f.mo3279f(this, null, obj)) {
            return false;
        }
        m4398d(this);
        return true;
    }

    /* JADX INFO: renamed from: k */
    public boolean mo4407k(Throwable th) {
        th.getClass();
        if (!f6292f.mo3279f(this, null, new C0503c2(th))) {
            return false;
        }
        m4398d(this);
        return true;
    }

    public final String toString() {
        String strMo4404h;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f6294a instanceof C0456b2) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m4402b(sb);
        } else {
            try {
                strMo4404h = mo4404h();
            } catch (RuntimeException e) {
                strMo4404h = "Exception thrown from implementation: " + e.getClass();
            }
            if (strMo4404h != null && !strMo4404h.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strMo4404h);
                sb.append("]");
            } else if (isDone()) {
                m4402b(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public void mo4403c() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        C1463g2 c1463g2 = C1463g2.f5515c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f6294a;
            if (obj2 != null) {
                return m4400f(obj2);
            }
            C1463g2 c1463g3 = this.f6296c;
            if (c1463g3 != c1463g2) {
                C1463g2 c1463g4 = new C1463g2();
                do {
                    tx3 tx3Var = f6292f;
                    tx3Var.mo3281v(c1463g4, c1463g3);
                    if (tx3Var.mo3280g(this, c1463g3, c1463g4)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f6294a;
                            } else {
                                m4405i(c1463g4);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return m4400f(obj);
                    }
                    c1463g3 = this.f6296c;
                } while (c1463g3 != c1463g2);
            }
            return m4400f(this.f6294a);
        }
        throw new InterruptedException();
    }
}
