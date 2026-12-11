package io.ktor.util.pipeline;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.da1;
import p000.im4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class PipelineJvmKt {
    public static final <TSubject, TContext> Object pipelineStartCoroutineUninterceptedOrReturn(da1 da1Var, PipelineContext<TSubject, TContext> pipelineContext, TSubject tsubject, Continuation<? super Unit> continuation) {
        da1Var.getClass();
        pipelineContext.getClass();
        tsubject.getClass();
        continuation.getClass();
        im4.m4988g(3, da1Var);
        return da1Var.invoke(pipelineContext, tsubject, continuation);
    }
}
