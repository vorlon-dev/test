package io.ktor.util.pipeline;

import io.ktor.utils.p007io.KtorDsl;
import kotlin.coroutines.Continuation;
import p000.fa0;
import p000.qa0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@KtorDsl
public abstract class PipelineContext<TSubject, TContext> implements qa0 {
    private final TContext context;

    public PipelineContext(TContext tcontext) {
        tcontext.getClass();
        this.context = tcontext;
    }

    public abstract Object execute$ktor_utils(TSubject tsubject, Continuation<? super TSubject> continuation);

    public abstract void finish();

    public final TContext getContext() {
        return this.context;
    }

    @Override // p000.qa0
    public abstract /* synthetic */ fa0 getCoroutineContext();

    public abstract TSubject getSubject();

    public abstract Object proceed(Continuation<? super TSubject> continuation);

    public abstract Object proceedWith(TSubject tsubject, Continuation<? super TSubject> continuation);

    public abstract void setSubject(TSubject tsubject);
}
