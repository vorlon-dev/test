package okhttp3.internal.concurrent;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Unit;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import p000.C0522cg;
import p000.k15;
import p000.n32;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class TaskRunner implements Lockable {

    /* JADX INFO: renamed from: A */
    public static final TaskRunner f12275A;
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: z */
    public static final Logger f12276z;

    /* JADX INFO: renamed from: a */
    public final RealBackend f12277a;

    /* JADX INFO: renamed from: b */
    public final Logger f12278b;

    /* JADX INFO: renamed from: c */
    public int f12279c;

    /* JADX INFO: renamed from: d */
    public boolean f12280d;

    /* JADX INFO: renamed from: e */
    public long f12281e;

    /* JADX INFO: renamed from: f */
    public int f12282f;

    /* JADX INFO: renamed from: v */
    public int f12283v;

    /* JADX INFO: renamed from: w */
    public final ArrayList f12284w;

    /* JADX INFO: renamed from: x */
    public final ArrayList f12285x;

    /* JADX INFO: renamed from: y */
    public final TaskRunner$runnable$1 f12286y;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface Backend {
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class RealBackend implements Backend {

        /* JADX INFO: renamed from: a */
        public final ThreadPoolExecutor f12287a;

        public RealBackend(k15 k15Var) {
            this.f12287a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), k15Var);
        }
    }

    static {
        Logger logger = Logger.getLogger(TaskRunner.class.getName());
        logger.getClass();
        f12276z = logger;
        f12275A = new TaskRunner(new RealBackend(new k15(vc4.m10665r(new StringBuilder(), _UtilJvmKt.f12195b, " TaskRunner"), true)));
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [okhttp3.internal.concurrent.TaskRunner$runnable$1] */
    public TaskRunner(RealBackend realBackend) {
        Logger logger = f12276z;
        logger.getClass();
        this.f12277a = realBackend;
        this.f12278b = logger;
        this.f12279c = 10000;
        this.f12284w = new ArrayList();
        this.f12285x = new ArrayList();
        this.f12286y = new Runnable() { // from class: okhttp3.internal.concurrent.TaskRunner$runnable$1
            @Override // java.lang.Runnable
            public final void run() {
                Task taskM8317b;
                long jNanoTime;
                Task taskM8317b2;
                TaskRunner taskRunner = this.f12288a;
                synchronized (taskRunner) {
                    taskRunner.f12283v++;
                    taskM8317b = taskRunner.m8317b();
                }
                if (taskM8317b == null) {
                    return;
                }
                Thread threadCurrentThread = Thread.currentThread();
                String name = threadCurrentThread.getName();
                while (true) {
                    try {
                        threadCurrentThread.setName(taskM8317b.f12263a);
                        Logger logger2 = this.f12288a.f12278b;
                        TaskQueue taskQueue = taskM8317b.f12265c;
                        taskQueue.getClass();
                        boolean zIsLoggable = logger2.isLoggable(Level.FINE);
                        if (zIsLoggable) {
                            jNanoTime = System.nanoTime();
                            TaskLoggerKt.m8307a(logger2, taskM8317b, taskQueue, "starting");
                        } else {
                            jNanoTime = -1;
                        }
                        try {
                            long jMo8306a = taskM8317b.mo8306a();
                            if (zIsLoggable) {
                                TaskLoggerKt.m8307a(logger2, taskM8317b, taskQueue, "finished run in " + TaskLoggerKt.m8308b(System.nanoTime() - jNanoTime));
                            }
                            TaskRunner taskRunner2 = this.f12288a;
                            synchronized (taskRunner2) {
                                TaskRunner.m8316a(taskRunner2, taskM8317b, jMo8306a, true);
                                taskM8317b2 = taskRunner2.m8317b();
                            }
                            if (taskM8317b2 == null) {
                                threadCurrentThread.setName(name);
                                return;
                            }
                            taskM8317b = taskM8317b2;
                        } catch (Throwable th) {
                            if (zIsLoggable) {
                                TaskLoggerKt.m8307a(logger2, taskM8317b, taskQueue, "failed a run in " + TaskLoggerKt.m8308b(System.nanoTime() - jNanoTime));
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        try {
                            TaskRunner taskRunner3 = this.f12288a;
                            synchronized (taskRunner3) {
                                TaskRunner.m8316a(taskRunner3, taskM8317b, -1L, false);
                                Unit unit = Unit.INSTANCE;
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            threadCurrentThread.setName(name);
                            throw th3;
                        }
                    }
                }
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static final void m8316a(TaskRunner taskRunner, Task task, long j, boolean z) {
        TimeZone timeZone = _UtilJvmKt.f12194a;
        TaskQueue taskQueue = task.f12265c;
        taskQueue.getClass();
        if (taskQueue.f12270d != task) {
            C0522cg.m1953m("Check failed.");
            return;
        }
        boolean z2 = taskQueue.f12272f;
        taskQueue.f12272f = false;
        taskQueue.f12270d = null;
        taskRunner.f12284w.remove(taskQueue);
        if (j != -1 && !z2 && !taskQueue.f12269c) {
            taskQueue.m8314f(task, j, true);
        }
        if (taskQueue.f12271e.isEmpty()) {
            return;
        }
        taskRunner.f12285x.add(taskQueue);
        if (z) {
            return;
        }
        taskRunner.m8320e();
    }

    /* JADX INFO: renamed from: b */
    public final Task m8317b() {
        boolean z;
        TimeZone timeZone = _UtilJvmKt.f12194a;
        while (true) {
            ArrayList arrayList = this.f12285x;
            if (arrayList.isEmpty()) {
                break;
            }
            long jNanoTime = System.nanoTime();
            Iterator it = arrayList.iterator();
            long jMin = Long.MAX_VALUE;
            Task task = null;
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                Task task2 = (Task) ((TaskQueue) it.next()).f12271e.get(0);
                long jMax = Math.max(0L, task2.f12266d - jNanoTime);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (task != null) {
                        z = true;
                        break;
                    }
                    task = task2;
                }
            }
            ArrayList arrayList2 = this.f12284w;
            if (task != null) {
                TimeZone timeZone2 = _UtilJvmKt.f12194a;
                task.f12266d = -1L;
                TaskQueue taskQueue = task.f12265c;
                taskQueue.getClass();
                taskQueue.f12271e.remove(task);
                arrayList.remove(taskQueue);
                taskQueue.f12270d = task;
                arrayList2.add(taskQueue);
                if (z || (!this.f12280d && !arrayList.isEmpty())) {
                    m8320e();
                }
                return task;
            }
            if (this.f12280d) {
                if (jMin >= this.f12281e - jNanoTime) {
                    break;
                }
                notify();
                break;
            }
            this.f12280d = true;
            this.f12281e = jNanoTime + jMin;
            try {
                try {
                    TimeZone timeZone3 = _UtilJvmKt.f12194a;
                    if (jMin > 0) {
                        long j = jMin / 1000000;
                        long j2 = jMin - (1000000 * j);
                        if (j > 0 || jMin > 0) {
                            wait(j, (int) j2);
                        }
                    }
                } catch (InterruptedException unused) {
                    TimeZone timeZone4 = _UtilJvmKt.f12194a;
                    for (int size = arrayList2.size() - 1; -1 < size; size--) {
                        ((TaskQueue) arrayList2.get(size)).m8312b();
                    }
                    for (int size2 = arrayList.size() - 1; -1 < size2; size2--) {
                        TaskQueue taskQueue2 = (TaskQueue) arrayList.get(size2);
                        taskQueue2.m8312b();
                        if (taskQueue2.f12271e.isEmpty()) {
                            arrayList.remove(size2);
                        }
                    }
                }
                this.f12280d = false;
            } catch (Throwable th) {
                this.f12280d = false;
                throw th;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m8318c(TaskQueue taskQueue) {
        taskQueue.getClass();
        TimeZone timeZone = _UtilJvmKt.f12194a;
        if (taskQueue.f12270d == null) {
            boolean zIsEmpty = taskQueue.f12271e.isEmpty();
            ArrayList arrayList = this.f12285x;
            if (zIsEmpty) {
                arrayList.remove(taskQueue);
            } else {
                byte[] bArr = _UtilCommonKt.f12192a;
                arrayList.getClass();
                if (!arrayList.contains(taskQueue)) {
                    arrayList.add(taskQueue);
                }
            }
        }
        if (this.f12280d) {
            notify();
        } else {
            m8320e();
        }
    }

    /* JADX INFO: renamed from: d */
    public final TaskQueue m8319d() {
        int i;
        synchronized (this) {
            i = this.f12279c;
            this.f12279c = i + 1;
        }
        return new TaskQueue(this, n32.m7629e(i, "Q"));
    }

    /* JADX INFO: renamed from: e */
    public final void m8320e() {
        TimeZone timeZone = _UtilJvmKt.f12194a;
        int i = this.f12282f;
        if (i > this.f12283v) {
            return;
        }
        this.f12282f = i + 1;
        TaskRunner$runnable$1 taskRunner$runnable$1 = this.f12286y;
        taskRunner$runnable$1.getClass();
        this.f12277a.f12287a.execute(taskRunner$runnable$1);
    }
}
