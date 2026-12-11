package io.ktor.network.selector;

import com.google.protobuf.DescriptorProtos;
import java.io.Closeable;
import java.io.IOException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.ClosedSelectorException;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.spi.AbstractSelector;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.AbstractC3062yw;
import p000.C0522cg;
import p000.ba1;
import p000.fa0;
import p000.kh0;
import p000.l91;
import p000.la0;
import p000.lh0;
import p000.pa4;
import p000.qa0;
import p000.t00;
import p000.vz1;
import p000.ym4;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ActorSelectorManager extends SelectorManagerSupport implements Closeable, qa0 {
    private volatile boolean closed;
    private final ContinuationHolder<Unit, Continuation<Unit>> continuation;
    private final fa0 coroutineContext;
    private volatile boolean inSelect;
    private final LockFreeMPSCQueue<Selectable> selectionQueue;
    private volatile Selector selectorRef;
    private final AtomicLong wakeup;

    /* JADX INFO: renamed from: io.ktor.network.selector.ActorSelectorManager$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.network.selector.ActorSelectorManager$1", m6770f = "ActorSelectorManager.kt", m6771l = {DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER}, m6772m = "invokeSuspend")
    public static final class C19871 extends pa4 implements ba1 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public C19871(Continuation<? super C19871> continuation) {
            super(2, continuation);
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ActorSelectorManager.this.new C19871(continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C19871) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0, types: [io.ktor.network.selector.ActorSelectorManager$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r5v10 */
        /* JADX WARN: Type inference failed for: r5v13, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r5v14 */
        /* JADX WARN: Type inference failed for: r5v15 */
        /* JADX WARN: Type inference failed for: r5v16 */
        /* JADX WARN: Type inference failed for: r5v17 */
        /* JADX WARN: Type inference failed for: r5v4 */
        /* JADX WARN: Type inference failed for: r5v7 */
        /* JADX WARN: Type inference failed for: r5v8, types: [java.io.Closeable] */
        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) throws IOException {
            ActorSelectorManager actorSelectorManager;
            AbstractSelector abstractSelector;
            Throwable th;
            AbstractSelector abstractSelector2;
            ?? r5;
            ActorSelectorManager actorSelectorManager2;
            AbstractSelector abstractSelector3;
            ?? r6;
            ActorSelectorManager actorSelectorManager3;
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    AbstractC2425a.m6890b(obj);
                    AbstractSelector abstractSelectorOpenSelector = ActorSelectorManager.this.getProvider().openSelector();
                    if (abstractSelectorOpenSelector == null) {
                        C0522cg.m1953m("openSelector() = null");
                        return null;
                    }
                    ActorSelectorManager.this.selectorRef = abstractSelectorOpenSelector;
                    actorSelectorManager = ActorSelectorManager.this;
                    try {
                        LockFreeMPSCQueue lockFreeMPSCQueue = actorSelectorManager.selectionQueue;
                        this.L$0 = abstractSelectorOpenSelector;
                        this.L$1 = actorSelectorManager;
                        this.L$2 = abstractSelectorOpenSelector;
                        this.label = 1;
                        if (actorSelectorManager.process(lockFreeMPSCQueue, abstractSelectorOpenSelector, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        AbstractSelector abstractSelector4 = abstractSelectorOpenSelector;
                        abstractSelector2 = abstractSelector4;
                        actorSelectorManager3 = actorSelectorManager;
                        r6 = abstractSelector4;
                        actorSelectorManager3.closed = true;
                        actorSelectorManager3.selectionQueue.close();
                        abstractSelector3 = abstractSelector2;
                        actorSelectorManager2 = actorSelectorManager3;
                        r5 = r6;
                    } catch (Throwable th2) {
                        abstractSelector = abstractSelectorOpenSelector;
                        th = th2;
                        this = abstractSelector;
                        actorSelectorManager.closed = true;
                        actorSelectorManager.selectionQueue.close();
                        actorSelectorManager.cancelAllSuspensions(abstractSelector, th);
                        actorSelectorManager.closed = true;
                        actorSelectorManager.selectionQueue.close();
                        abstractSelector3 = abstractSelector;
                        actorSelectorManager2 = actorSelectorManager;
                        r5 = this;
                    }
                } else {
                    if (i != 1) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    abstractSelector = (AbstractSelector) this.L$2;
                    actorSelectorManager = (ActorSelectorManager) this.L$1;
                    this = (Closeable) this.L$0;
                    try {
                        AbstractC2425a.m6890b(obj);
                        abstractSelector2 = abstractSelector;
                        actorSelectorManager3 = actorSelectorManager;
                        r6 = this;
                        actorSelectorManager3.closed = true;
                        actorSelectorManager3.selectionQueue.close();
                        abstractSelector3 = abstractSelector2;
                        actorSelectorManager2 = actorSelectorManager3;
                        r5 = r6;
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            actorSelectorManager.closed = true;
                            actorSelectorManager.selectionQueue.close();
                            actorSelectorManager.cancelAllSuspensions(abstractSelector, th);
                            actorSelectorManager.closed = true;
                            actorSelectorManager.selectionQueue.close();
                            abstractSelector3 = abstractSelector;
                            actorSelectorManager2 = actorSelectorManager;
                            r5 = this;
                        } catch (Throwable th4) {
                            actorSelectorManager.closed = true;
                            actorSelectorManager.selectionQueue.close();
                            actorSelectorManager.selectorRef = null;
                            actorSelectorManager.cancelAllSuspensions(abstractSelector, (Throwable) null);
                            throw th4;
                        }
                    }
                }
                actorSelectorManager2.selectorRef = null;
                actorSelectorManager2.cancelAllSuspensions(abstractSelector3, (Throwable) null);
                while (true) {
                    Selectable selectable = (Selectable) actorSelectorManager2.selectionQueue.removeFirstOrNull();
                    if (selectable == null) {
                        Unit unit = Unit.INSTANCE;
                        AbstractC3062yw.m11776e(r5, null);
                        return Unit.INSTANCE;
                    }
                    actorSelectorManager2.cancelAllSuspensions(selectable, new t00("Failed to apply interest: selector closed"));
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    AbstractC3062yw.m11776e(this, th5);
                    throw th6;
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class ContinuationHolder<R, C extends Continuation<? super R>> {
        private final AtomicReference<C> ref = new AtomicReference<>(null);

        public final boolean resume(R r) {
            C andSet = this.ref.getAndSet(null);
            if (andSet == null) {
                return false;
            }
            andSet.resumeWith(Result.m12273constructorimpl(r));
            return true;
        }

        public final Object suspendIf(C c, l91 l91Var) {
            c.getClass();
            l91Var.getClass();
            if (!((Boolean) l91Var.invoke()).booleanValue()) {
                return null;
            }
            AtomicReference atomicReference = this.ref;
            while (!atomicReference.compareAndSet(null, c)) {
                if (atomicReference.get() != null) {
                    C0522cg.m1953m("Continuation is already set");
                    return null;
                }
            }
            if (!((Boolean) l91Var.invoke()).booleanValue()) {
                AtomicReference atomicReference2 = this.ref;
                while (!atomicReference2.compareAndSet(c, null)) {
                    if (atomicReference2.get() != c) {
                    }
                }
                return null;
            }
            return vz1.getCOROUTINE_SUSPENDED();
        }
    }

    /* JADX INFO: renamed from: io.ktor.network.selector.ActorSelectorManager$process$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.network.selector.ActorSelectorManager", m6770f = "ActorSelectorManager.kt", m6771l = {70, 74, 90}, m6772m = "process")
    public static final class C19881 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C19881(Continuation<? super C19881> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActorSelectorManager.this.process(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.network.selector.ActorSelectorManager$receiveOrNullSuspend$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.network.selector.ActorSelectorManager", m6770f = "ActorSelectorManager.kt", m6771l = {168}, m6772m = "receiveOrNullSuspend")
    public static final class C19891 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C19891(Continuation<? super C19891> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActorSelectorManager.this.receiveOrNullSuspend(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.network.selector.ActorSelectorManager$select$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.network.selector.ActorSelectorManager", m6770f = "ActorSelectorManager.kt", m6771l = {210}, m6772m = "select")
    public static final class C19901 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C19901(Continuation<? super C19901> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActorSelectorManager.this.select(null, this);
        }
    }

    public ActorSelectorManager(fa0 fa0Var) {
        fa0Var.getClass();
        this.wakeup = new AtomicLong();
        this.continuation = new ContinuationHolder<>();
        this.selectionQueue = new LockFreeMPSCQueue<>();
        this.coroutineContext = fa0Var.plus(new la0("selector"));
        ym4.m11704s(this, null, new C19871(null), 3);
    }

    private final Object dispatchIfNeeded(Continuation<? super Unit> continuation) {
        lh0.m7215P(continuation);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0067  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0085 -> B:19:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x009f -> B:19:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00ad -> B:19:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00e0 -> B:44:0x00e3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object process(io.ktor.network.selector.LockFreeMPSCQueue<io.ktor.network.selector.Selectable> r8, java.nio.channels.Selector r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.selector.ActorSelectorManager.process(io.ktor.network.selector.LockFreeMPSCQueue, java.nio.channels.Selector, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void processInterests(LockFreeMPSCQueue<Selectable> lockFreeMPSCQueue, Selector selector) {
        while (true) {
            Selectable selectableRemoveFirstOrNull = lockFreeMPSCQueue.removeFirstOrNull();
            if (selectableRemoveFirstOrNull == null) {
                return;
            } else {
                applyInterest(selector, selectableRemoveFirstOrNull);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object receiveOrNull(LockFreeMPSCQueue<Selectable> lockFreeMPSCQueue, Continuation<? super Selectable> continuation) {
        Selectable selectableRemoveFirstOrNull = lockFreeMPSCQueue.removeFirstOrNull();
        return selectableRemoveFirstOrNull == null ? receiveOrNullSuspend(lockFreeMPSCQueue, continuation) : selectableRemoveFirstOrNull;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object receiveOrNullSuspend(LockFreeMPSCQueue<Selectable> lockFreeMPSCQueue, Continuation<? super Selectable> continuation) {
        C19891 c19891;
        Object coroutine_suspended;
        if (continuation instanceof C19891) {
            c19891 = (C19891) continuation;
            int i = c19891.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c19891.label = i - Integer.MIN_VALUE;
            } else {
                c19891 = new C19891(continuation);
            }
        } else {
            c19891 = new C19891(continuation);
        }
        Object obj = c19891.result;
        Object coroutine_suspended2 = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c19891.label;
        if (i2 != 0) {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lockFreeMPSCQueue = (LockFreeMPSCQueue) c19891.L$0;
        }
        AbstractC2425a.m6890b(obj);
        do {
            Selectable selectableRemoveFirstOrNull = lockFreeMPSCQueue.removeFirstOrNull();
            if (selectableRemoveFirstOrNull != null) {
                return selectableRemoveFirstOrNull;
            }
            if (this.closed) {
                return null;
            }
            c19891.L$0 = lockFreeMPSCQueue;
            c19891.label = 1;
            ContinuationHolder<Unit, Continuation<Unit>> continuationHolder = this.continuation;
            if (!lockFreeMPSCQueue.isEmpty() || this.closed) {
                coroutine_suspended = null;
            } else {
                AtomicReference atomicReference = ((ContinuationHolder) continuationHolder).ref;
                while (!atomicReference.compareAndSet(null, c19891)) {
                    if (atomicReference.get() != null) {
                        C0522cg.m1953m("Continuation is already set");
                        return null;
                    }
                }
                if (!lockFreeMPSCQueue.isEmpty() || this.closed) {
                    AtomicReference atomicReference2 = ((ContinuationHolder) continuationHolder).ref;
                    while (true) {
                        if (atomicReference2.compareAndSet(c19891, null)) {
                            coroutine_suspended = null;
                        } else if (atomicReference2.get() != c19891) {
                        }
                    }
                }
                coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            }
            if (coroutine_suspended == null) {
                coroutine_suspended = Unit.INSTANCE;
            }
            vz1.getCOROUTINE_SUSPENDED();
        } while (coroutine_suspended != coroutine_suspended2);
        return coroutine_suspended2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object select(Selector selector, Continuation<? super Integer> continuation) throws IOException {
        C19901 c19901;
        int iSelectNow;
        if (continuation instanceof C19901) {
            c19901 = (C19901) continuation;
            int i = c19901.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c19901.label = i - Integer.MIN_VALUE;
            } else {
                c19901 = new C19901(continuation);
            }
        } else {
            c19901 = new C19901(continuation);
        }
        Object obj = c19901.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c19901.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            this.inSelect = true;
            c19901.L$0 = selector;
            c19901.label = 1;
            if (lh0.m7215P(c19901) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            selector = (Selector) c19901.L$0;
            AbstractC2425a.m6890b(obj);
        }
        if (this.wakeup.get() == 0) {
            iSelectNow = selector.select(500L);
            this.inSelect = false;
        } else {
            this.inSelect = false;
            this.wakeup.set(0L);
            iSelectNow = selector.selectNow();
        }
        return new Integer(iSelectNow);
    }

    private final void selectWakeup() {
        Selector selector;
        if (this.wakeup.incrementAndGet() == 1 && this.inSelect && (selector = this.selectorRef) != null) {
            selector.wakeup();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.closed = true;
        this.selectionQueue.close();
        if (this.continuation.resume(Unit.INSTANCE)) {
            return;
        }
        selectWakeup();
    }

    @Override // io.ktor.network.selector.SelectorManagerSupport, io.ktor.network.selector.SelectorManager, p000.qa0
    public fa0 getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // io.ktor.network.selector.SelectorManager
    public void notifyClosed(Selectable selectable) {
        SelectionKey selectionKeyKeyFor;
        selectable.getClass();
        cancelAllSuspensions(selectable, new ClosedChannelException());
        Selector selector = this.selectorRef;
        if (selector == null || (selectionKeyKeyFor = selectable.getChannel().keyFor(selector)) == null) {
            return;
        }
        selectionKeyKeyFor.cancel();
        selectWakeup();
    }

    @Override // io.ktor.network.selector.SelectorManagerSupport
    public void publishInterest(Selectable selectable) {
        selectable.getClass();
        try {
            if (this.selectionQueue.addLast(selectable)) {
                this.continuation.resume(Unit.INSTANCE);
                selectWakeup();
            } else {
                if (!selectable.getChannel().isOpen()) {
                    throw new ClosedChannelException();
                }
                throw new ClosedSelectorException();
            }
        } catch (Throwable th) {
            cancelAllSuspensions(selectable, th);
        }
    }
}
