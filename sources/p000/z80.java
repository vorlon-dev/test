package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class z80 extends AbstractC2620on {
    private final fa0 _context;
    private transient Continuation<Object> intercepted;

    public z80(Continuation continuation) {
        this(continuation != null ? continuation.getContext() : null, continuation);
    }

    @Override // kotlin.coroutines.Continuation
    public fa0 getContext() {
        fa0 fa0Var = this._context;
        fa0Var.getClass();
        return fa0Var;
    }

    public final Continuation<Object> intercepted() {
        Continuation<Object> continuation = this.intercepted;
        if (continuation != null) {
            return continuation;
        }
        ha0 ha0Var = (ha0) getContext().get(jg1.f8423b);
        Continuation<Object> an0Var = ha0Var != null ? new an0(ha0Var, this) : this;
        this.intercepted = an0Var;
        return an0Var;
    }

    @Override // p000.AbstractC2620on
    public void releaseIntercepted() {
        Continuation<Object> continuation = this.intercepted;
        if (continuation != null && continuation != this) {
            da0 da0Var = getContext().get(jg1.f8423b);
            da0Var.getClass();
            an0 an0Var = (an0) continuation;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = an0.f437w;
            while (atomicReferenceFieldUpdater.get(an0Var) == oq4.f12852b) {
            }
            Object obj = atomicReferenceFieldUpdater.get(an0Var);
            C2891uv c2891uv = obj instanceof C2891uv ? (C2891uv) obj : null;
            if (c2891uv != null) {
                c2891uv.m10475n();
            }
        }
        this.intercepted = h40.f6338b;
    }

    public z80(fa0 fa0Var, Continuation continuation) {
        super(continuation);
        this._context = fa0Var;
    }
}
