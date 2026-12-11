package okhttp3.internal.concurrent;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Unit;
import okhttp3.internal._UtilJvmKt;
import p000.C0522cg;
import p000.l91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class TaskQueue {

    /* JADX INFO: renamed from: a */
    public final TaskRunner f12267a;

    /* JADX INFO: renamed from: b */
    public final String f12268b;

    /* JADX INFO: renamed from: c */
    public boolean f12269c;

    /* JADX INFO: renamed from: d */
    public Task f12270d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f12271e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public boolean f12272f;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class AwaitIdleTask extends Task {
        @Override // okhttp3.internal.concurrent.Task
        /* JADX INFO: renamed from: a */
        public final long mo8306a() {
            throw null;
        }
    }

    public TaskQueue(TaskRunner taskRunner, String str) {
        this.f12267a = taskRunner;
        this.f12268b = str;
    }

    /* JADX INFO: renamed from: c */
    public static void m8309c(TaskQueue taskQueue, final String str, long j, final l91 l91Var, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        final boolean z = (i & 4) != 0;
        taskQueue.getClass();
        str.getClass();
        l91Var.getClass();
        taskQueue.m8313d(new Task(str, z) { // from class: okhttp3.internal.concurrent.TaskQueue$execute$1
            @Override // okhttp3.internal.concurrent.Task
            /* JADX INFO: renamed from: a */
            public final long mo8306a() {
                l91Var.invoke();
                return -1L;
            }
        }, j);
    }

    /* JADX INFO: renamed from: a */
    public final void m8311a() {
        TaskRunner taskRunner = this.f12267a;
        TimeZone timeZone = _UtilJvmKt.f12194a;
        synchronized (taskRunner) {
            try {
                if (m8312b()) {
                    this.f12267a.m8318c(this);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8312b() {
        Task task = this.f12270d;
        if (task != null && task.f12264b) {
            this.f12272f = true;
        }
        ArrayList arrayList = this.f12271e;
        boolean z = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((Task) arrayList.get(size)).f12264b) {
                Logger logger = this.f12267a.f12278b;
                Task task2 = (Task) arrayList.get(size);
                if (logger.isLoggable(Level.FINE)) {
                    TaskLoggerKt.m8307a(logger, task2, this, "canceled");
                }
                arrayList.remove(size);
                z = true;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: d */
    public final void m8313d(Task task, long j) {
        task.getClass();
        synchronized (this.f12267a) {
            if (!this.f12269c) {
                if (m8314f(task, j, false)) {
                    this.f12267a.m8318c(this);
                }
                Unit unit = Unit.INSTANCE;
                return;
            }
            boolean z = task.f12264b;
            Logger logger = this.f12267a.f12278b;
            if (z) {
                if (logger.isLoggable(Level.FINE)) {
                    TaskLoggerKt.m8307a(logger, task, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (logger.isLoggable(Level.FINE)) {
                    TaskLoggerKt.m8307a(logger, task, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0041 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076 A[LOOP:0: B:23:0x0062->B:28:0x0076, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x007c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0085 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x007a A[EDGE_INSN: B:40:0x007a->B:30:0x007a BREAK  A[LOOP:0: B:23:0x0062->B:28:0x0076], SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public final boolean m8314f(Task task, long j, boolean z) {
        Iterator it;
        int size;
        String strConcat;
        Logger logger = this.f12267a.f12278b;
        task.getClass();
        TaskQueue taskQueue = task.f12265c;
        if (taskQueue != this) {
            if (taskQueue != null) {
                C0522cg.m1953m("task is in multiple queues");
                return false;
            }
            task.f12265c = this;
        }
        long jNanoTime = System.nanoTime();
        long j2 = jNanoTime + j;
        ArrayList arrayList = this.f12271e;
        int iIndexOf = arrayList.indexOf(task);
        if (iIndexOf == -1) {
            task.f12266d = j2;
            if (logger.isLoggable(Level.FINE)) {
                if (z) {
                    strConcat = "run again after ".concat(TaskLoggerKt.m8308b(j2 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(TaskLoggerKt.m8308b(j2 - jNanoTime));
                }
                TaskLoggerKt.m8307a(logger, task, this, strConcat);
            }
            it = arrayList.iterator();
            size = 0;
            while (true) {
                if (it.hasNext()) {
                    size = -1;
                    break;
                }
                if (((Task) it.next()).f12266d - jNanoTime > j) {
                    break;
                }
                size++;
            }
            if (size == -1) {
                size = arrayList.size();
            }
            arrayList.add(size, task);
            if (size == 0) {
                return true;
            }
        } else if (task.f12266d > j2) {
            arrayList.remove(iIndexOf);
            task.f12266d = j2;
            if (logger.isLoggable(Level.FINE)) {
                if (z) {
                    strConcat = "run again after ".concat(TaskLoggerKt.m8308b(j2 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(TaskLoggerKt.m8308b(j2 - jNanoTime));
                }
                TaskLoggerKt.m8307a(logger, task, this, strConcat);
            }
            it = arrayList.iterator();
            size = 0;
            while (true) {
                if (it.hasNext()) {
                    size = -1;
                    break;
                }
                if (((Task) it.next()).f12266d - jNanoTime > j) {
                    break;
                    break;
                }
                size++;
            }
            if (size == -1) {
                size = arrayList.size();
            }
            arrayList.add(size, task);
            if (size == 0) {
                return true;
            }
        } else if (logger.isLoggable(Level.FINE)) {
            TaskLoggerKt.m8307a(logger, task, this, "already scheduled");
            return false;
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final void m8315g() {
        TaskRunner taskRunner = this.f12267a;
        TimeZone timeZone = _UtilJvmKt.f12194a;
        synchronized (taskRunner) {
            try {
                this.f12269c = true;
                if (m8312b()) {
                    this.f12267a.m8318c(this);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        return this.f12268b;
    }
}
