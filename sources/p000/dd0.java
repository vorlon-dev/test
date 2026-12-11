package p000;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class dd0 implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3594a;

    /* JADX INFO: renamed from: b */
    public final Object f3595b;

    /* JADX INFO: renamed from: c */
    public final Object f3596c;

    /* JADX INFO: renamed from: d */
    public Object f3597d;

    public dd0(ExecutorService executorService) {
        this.f3594a = 0;
        this.f3596c = new Object();
        this.f3597d = Tasks.forResult(null);
        this.f3595b = executorService;
    }

    /* JADX INFO: renamed from: a */
    public void m3044a() {
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) this.f3596c;
        AtomicReference atomicReference = (AtomicReference) this.f3597d;
        do {
            Thread threadCurrentThread = Thread.currentThread();
            while (!atomicReference.compareAndSet(null, threadCurrentThread)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            while (true) {
                try {
                    Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                    if (runnable == null) {
                        break;
                    }
                    try {
                        runnable.run();
                    } catch (Throwable th) {
                        ((Thread.UncaughtExceptionHandler) this.f3595b).uncaughtException(Thread.currentThread(), th);
                    }
                } catch (Throwable th2) {
                    atomicReference.set(null);
                    throw th2;
                }
            }
            atomicReference.set(null);
        } while (!concurrentLinkedQueue.isEmpty());
    }

    /* JADX INFO: renamed from: b */
    public void m3045b(Runnable runnable) {
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) this.f3596c;
        jd1.m6448t(runnable, "runnable is null");
        concurrentLinkedQueue.add(runnable);
    }

    /* JADX INFO: renamed from: c */
    public wx4 m3046c(Runnable runnable, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        ya4 ya4Var = new ya4(runnable);
        return new wx4(ya4Var, scheduledExecutorService.schedule(new uk0(this, ya4Var, runnable, 10), j, timeUnit));
    }

    /* JADX INFO: renamed from: d */
    public Task m3047d(Runnable runnable) {
        Task taskContinueWithTask;
        synchronized (this.f3596c) {
            taskContinueWithTask = ((Task) this.f3597d).continueWithTask((ExecutorService) this.f3595b, new C2608og(runnable, 8));
            this.f3597d = taskContinueWithTask;
        }
        return taskContinueWithTask;
    }

    /* JADX INFO: renamed from: e */
    public Task m3048e(Callable callable) {
        Task taskContinueWithTask;
        synchronized (this.f3596c) {
            taskContinueWithTask = ((Task) this.f3597d).continueWithTask((ExecutorService) this.f3595b, new C2608og(callable, 7));
            this.f3597d = taskContinueWithTask;
        }
        return taskContinueWithTask;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f3594a) {
            case 0:
                ((ExecutorService) this.f3595b).execute(runnable);
                break;
            default:
                m3045b(runnable);
                m3044a();
                break;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m3049f() {
        jd1.m6401A(Thread.currentThread() == ((AtomicReference) this.f3597d).get(), "Not called from the SynchronizationContext");
    }

    public dd0(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f3594a = 1;
        this.f3596c = new ConcurrentLinkedQueue();
        this.f3597d = new AtomicReference();
        this.f3595b = uncaughtExceptionHandler;
    }
}
