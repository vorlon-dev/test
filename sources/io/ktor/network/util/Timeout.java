package io.ktor.network.util;

import com.google.firebase.firestore.index.FirestoreIndexValueWriter;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.ba1;
import p000.f12;
import p000.kh0;
import p000.l91;
import p000.la0;
import p000.lh0;
import p000.n91;
import p000.pa4;
import p000.qa0;
import p000.t93;
import p000.vz1;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Timeout {
    private final l91 clock;
    volatile /* synthetic */ int isStarted;
    volatile /* synthetic */ long lastActivityTime;
    private final String name;
    private final n91 onTimeout;
    private final qa0 scope;
    private final long timeoutMs;
    private f12 workerJob;

    /* JADX INFO: renamed from: io.ktor.network.util.Timeout$initTimeoutJob$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.network.util.Timeout$initTimeoutJob$1", m6770f = "Utils.kt", m6771l = {FirestoreIndexValueWriter.INDEX_TYPE_MAP, 57, 58}, m6772m = "invokeSuspend")
    public static final class C20031 extends pa4 implements ba1 {
        int label;

        public C20031(Continuation<? super C20031> continuation) {
            super(2, continuation);
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Timeout.this.new C20031(continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C20031) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x007f A[EDGE_INSN: B:27:0x007f->B:30:0x0088 BREAK  A[LOOP:0: B:15:0x0028->B:38:?]] */
        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            long jLongValue;
            n91 n91Var;
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0 || i == 1) {
                    AbstractC2425a.m6890b(obj);
                    do {
                        if (Timeout.this.isStarted == 0) {
                            Timeout timeout = Timeout.this;
                            timeout.lastActivityTime = ((Number) timeout.clock.invoke()).longValue();
                        }
                        jLongValue = (Timeout.this.lastActivityTime + Timeout.this.timeoutMs) - ((Number) Timeout.this.clock.invoke()).longValue();
                        if (jLongValue <= 0 && Timeout.this.isStarted != 0) {
                            this.label = 2;
                            if (lh0.m7215P(this) != coroutine_suspended) {
                                n91Var = Timeout.this.onTimeout;
                                this.label = 3;
                                if (n91Var.invoke(this) == coroutine_suspended) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            this.label = 1;
                        }
                    } while (t93.m9976k(jLongValue, this) != coroutine_suspended);
                    return coroutine_suspended;
                }
                if (i == 2) {
                    AbstractC2425a.m6890b(obj);
                    n91Var = Timeout.this.onTimeout;
                    this.label = 3;
                    if (n91Var.invoke(this) == coroutine_suspended) {
                        break;
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 3) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC2425a.m6890b(obj);
                }
            } catch (Throwable unused) {
            }
            return Unit.INSTANCE;
        }
    }

    public Timeout(String str, long j, l91 l91Var, qa0 qa0Var, n91 n91Var) {
        str.getClass();
        l91Var.getClass();
        qa0Var.getClass();
        n91Var.getClass();
        this.name = str;
        this.timeoutMs = j;
        this.clock = l91Var;
        this.scope = qa0Var;
        this.onTimeout = n91Var;
        this.lastActivityTime = 0L;
        this.isStarted = 0;
        this.workerJob = initTimeoutJob();
    }

    private final f12 initTimeoutJob() {
        if (this.timeoutMs == Long.MAX_VALUE) {
            return null;
        }
        qa0 qa0Var = this.scope;
        return ym4.m11704s(qa0Var, qa0Var.getCoroutineContext().plus(new la0("Timeout " + this.name)), new C20031(null), 2);
    }

    public final void finish() {
        f12 f12Var = this.workerJob;
        if (f12Var != null) {
            f12Var.cancel(null);
        }
    }

    public final void start() {
        this.lastActivityTime = ((Number) this.clock.invoke()).longValue();
        this.isStarted = 1;
    }

    public final void stop() {
        this.isStarted = 0;
    }
}
