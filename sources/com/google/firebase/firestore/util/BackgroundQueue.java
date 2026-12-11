package com.google.firebase.firestore.util;

import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import p000.C0522cg;
import p000.bu0;
import p000.cj0;
import p000.en0;
import p000.ha0;
import p000.in0;
import p000.kj0;
import p000.lo4;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class BackgroundQueue {
    public static final Companion Companion = new Companion(0 == true ? 1 : 0);
    private static final Executor executor;
    private static final int maxParallelism;
    private State state = new State.Submitting();

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface State {

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Draining implements State {
            public static final Draining INSTANCE = new Draining();

            private Draining() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Submitting implements State {
            private final Semaphore completedTasks = new Semaphore(0);
            private int taskCount;

            public final Semaphore getCompletedTasks() {
                return this.completedTasks;
            }

            public final int getTaskCount() {
                return this.taskCount;
            }

            public final void setTaskCount(int i) {
                this.taskCount = i;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Executor en0Var;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iAvailableProcessors < 2) {
            iAvailableProcessors = 2;
        }
        maxParallelism = iAvailableProcessors;
        kj0 kj0Var = in0.f7320a;
        cj0.f2297b.getClass();
        ha0 ha0VarMo1983L = lo4.f10114b.mo1983L(iAvailableProcessors, "firestore.BackgroundQueue");
        bu0 bu0Var = ha0VarMo1983L instanceof bu0 ? (bu0) ha0VarMo1983L : null;
        if (bu0Var == null || (en0Var = bu0Var.mo1650Q()) == null) {
            en0Var = new en0(ha0VarMo1983L);
        }
        executor = en0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void submit$lambda$1(Runnable runnable, State state) {
        try {
            runnable.run();
        } finally {
            ((State.Submitting) state).getCompletedTasks().release();
        }
    }

    public final void drain() throws InterruptedException {
        State state = this.state;
        if (!(state instanceof State.Submitting)) {
            C0522cg.m1953m("drain() may not be called more than once");
            return;
        }
        this.state = State.Draining.INSTANCE;
        State.Submitting submitting = (State.Submitting) state;
        submitting.getCompletedTasks().acquire(submitting.getTaskCount());
    }

    public final void submit(Runnable runnable) {
        runnable.getClass();
        State state = this.state;
        if (!(state instanceof State.Submitting)) {
            C0522cg.m1953m("submit() may not be called after drain()");
            return;
        }
        State.Submitting submitting = (State.Submitting) state;
        submitting.setTaskCount(submitting.getTaskCount() + 1);
        executor.execute(new RunnableC0829c(1, runnable, state));
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final int getMaxParallelism() {
            return BackgroundQueue.maxParallelism;
        }

        private Companion() {
        }
    }
}
