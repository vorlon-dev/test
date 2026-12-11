package okhttp3.internal.connection;

import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskRunner;
import p000.dc0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class FastFallbackExchangeFinder implements ExchangeFinder {

    /* JADX INFO: renamed from: a */
    public final RoutePlanner f12336a;

    /* JADX INFO: renamed from: b */
    public final TaskRunner f12337b;

    /* JADX INFO: renamed from: c */
    public long f12338c;

    /* JADX INFO: renamed from: d */
    public final CopyOnWriteArrayList f12339d;

    /* JADX INFO: renamed from: e */
    public final BlockingQueue f12340e;

    public FastFallbackExchangeFinder(RoutePlanner routePlanner, TaskRunner taskRunner) {
        taskRunner.getClass();
        this.f12336a = routePlanner;
        this.f12337b = taskRunner;
        this.f12338c = Long.MIN_VALUE;
        this.f12339d = new CopyOnWriteArrayList();
        this.f12340e = new LinkedBlockingDeque();
    }

    @Override // okhttp3.internal.connection.ExchangeFinder
    /* JADX INFO: renamed from: a */
    public final RealConnection mo8367a() throws IOException {
        RoutePlanner.ConnectResult connectResultM8370d;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f12339d;
        IOException iOException = null;
        while (true) {
            try {
                boolean zIsEmpty = copyOnWriteArrayList.isEmpty();
                RoutePlanner routePlanner = this.f12336a;
                if (zIsEmpty && !routePlanner.mo8371a(null)) {
                    m8369c();
                    iOException.getClass();
                    throw iOException;
                }
                if (routePlanner.mo8372b()) {
                    throw new IOException("Canceled");
                }
                TaskRunner.RealBackend realBackend = this.f12337b.f12277a;
                long jNanoTime = System.nanoTime();
                long j = this.f12338c - jNanoTime;
                if (copyOnWriteArrayList.isEmpty() || j <= 0) {
                    connectResultM8370d = m8370d();
                    j = 250000000;
                    this.f12338c = jNanoTime + 250000000;
                } else {
                    connectResultM8370d = null;
                }
                if (connectResultM8370d == null) {
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    if (copyOnWriteArrayList.isEmpty() || (connectResultM8370d = (RoutePlanner.ConnectResult) this.f12340e.poll(j, timeUnit)) == null) {
                        connectResultM8370d = null;
                    } else {
                        copyOnWriteArrayList.remove(connectResultM8370d.f12415a);
                    }
                    if (connectResultM8370d == null) {
                    }
                }
                RoutePlanner.Plan plan = connectResultM8370d.f12415a;
                boolean z = false;
                if (connectResultM8370d.f12416b == null && connectResultM8370d.f12417c == null) {
                    m8369c();
                    if (!plan.isReady()) {
                        connectResultM8370d = plan.mo8348c();
                    }
                    if (connectResultM8370d.f12416b == null && connectResultM8370d.f12417c == null) {
                        z = true;
                    }
                    if (z) {
                        RealConnection realConnectionMo8346a = connectResultM8370d.f12415a.mo8346a();
                        m8369c();
                        return realConnectionMo8346a;
                    }
                }
                Throwable th = connectResultM8370d.f12417c;
                if (th != null) {
                    if (!(th instanceof IOException)) {
                        throw th;
                    }
                    if (iOException == null) {
                        iOException = (IOException) th;
                    } else {
                        dc0.m2966G(iOException, th);
                    }
                }
                RoutePlanner.Plan plan2 = connectResultM8370d.f12416b;
                if (plan2 != null) {
                    routePlanner.mo8374d().addFirst(plan2);
                }
            } catch (Throwable th2) {
                m8369c();
                throw th2;
            }
        }
    }

    @Override // okhttp3.internal.connection.ExchangeFinder
    /* JADX INFO: renamed from: b */
    public final RoutePlanner mo8368b() {
        return this.f12336a;
    }

    /* JADX INFO: renamed from: c */
    public final void m8369c() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f12339d;
        Iterator it = copyOnWriteArrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            RoutePlanner.Plan plan = (RoutePlanner.Plan) it.next();
            plan.cancel();
            RoutePlanner.Plan planMo8350e = plan.mo8350e();
            if (planMo8350e != null) {
                this.f12336a.mo8374d().addLast(planMo8350e);
            }
        }
        copyOnWriteArrayList.clear();
    }

    /* JADX INFO: renamed from: d */
    public final RoutePlanner.ConnectResult m8370d() {
        final RoutePlanner.Plan failedPlan;
        RoutePlanner routePlanner = this.f12336a;
        if (routePlanner.mo8371a(null)) {
            try {
                failedPlan = routePlanner.mo8375e();
            } catch (Throwable th) {
                failedPlan = new FailedPlan(th);
            }
            if (failedPlan.isReady()) {
                return new RoutePlanner.ConnectResult(failedPlan, null, null, 6);
            }
            if (failedPlan instanceof FailedPlan) {
                return ((FailedPlan) failedPlan).f12335a;
            }
            this.f12339d.add(failedPlan);
            final String str = _UtilJvmKt.f12195b + " connect " + routePlanner.mo8373c().f11911i.m8219g();
            this.f12337b.m8319d().m8313d(new Task(str) { // from class: okhttp3.internal.connection.FastFallbackExchangeFinder$launchTcpConnect$1
                @Override // okhttp3.internal.concurrent.Task
                /* JADX INFO: renamed from: a */
                public final long mo8306a() throws InterruptedException {
                    RoutePlanner.ConnectResult connectResult;
                    RoutePlanner.Plan plan = failedPlan;
                    try {
                        connectResult = plan.mo8352g();
                    } catch (Throwable th2) {
                        connectResult = new RoutePlanner.ConnectResult(plan, null, th2, 2);
                    }
                    FastFallbackExchangeFinder fastFallbackExchangeFinder = this;
                    if (!fastFallbackExchangeFinder.f12339d.contains(plan)) {
                        return -1L;
                    }
                    fastFallbackExchangeFinder.f12340e.put(connectResult);
                    return -1L;
                }
            }, 0L);
        }
        return null;
    }
}
