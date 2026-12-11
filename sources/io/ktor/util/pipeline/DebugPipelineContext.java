package io.ktor.util.pipeline;

import io.ktor.utils.p007io.KtorDsl;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.da1;
import p000.fa0;
import p000.kh0;
import p000.vz1;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@KtorDsl
public final class DebugPipelineContext<TSubject, TContext> extends PipelineContext<TSubject, TContext> {
    private final fa0 coroutineContext;
    private int index;
    private final List<da1> interceptors;
    private TSubject subject;

    /* JADX INFO: renamed from: io.ktor.util.pipeline.DebugPipelineContext$proceedLoop$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.util.pipeline.DebugPipelineContext", m6770f = "DebugPipelineContext.kt", m6771l = {79}, m6772m = "proceedLoop")
    public static final class C20431 extends z80 {
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ DebugPipelineContext<TSubject, TContext> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20431(DebugPipelineContext<TSubject, TContext> debugPipelineContext, Continuation<? super C20431> continuation) {
            super(continuation);
            this.this$0 = debugPipelineContext;
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.proceedLoop(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DebugPipelineContext(TContext tcontext, List<? extends da1> list, TSubject tsubject, fa0 fa0Var) {
        super(tcontext);
        tcontext.getClass();
        list.getClass();
        tsubject.getClass();
        fa0Var.getClass();
        this.interceptors = list;
        this.coroutineContext = fa0Var;
        this.subject = tsubject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object proceedLoop(Continuation<? super TSubject> continuation) {
        C20431 c20431;
        da1 da1Var;
        TSubject subject;
        if (continuation instanceof C20431) {
            c20431 = (C20431) continuation;
            int i = c20431.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c20431.label = i - Integer.MIN_VALUE;
            } else {
                c20431 = new C20431(this, continuation);
            }
        } else {
            c20431 = new C20431(this, continuation);
        }
        Object obj = c20431.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c20431.label;
        if (i2 != 0 && i2 != 1) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC2425a.m6890b(obj);
        do {
            int i3 = this.index;
            if (i3 != -1) {
                List<da1> list = this.interceptors;
                if (i3 >= list.size()) {
                    finish();
                } else {
                    da1Var = list.get(i3);
                    this.index = i3 + 1;
                    subject = getSubject();
                    c20431.label = 1;
                }
            }
            return getSubject();
        } while (da1Var.invoke(this, subject, c20431) != coroutine_suspended);
        return coroutine_suspended;
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public Object execute$ktor_utils(TSubject tsubject, Continuation<? super TSubject> continuation) {
        this.index = 0;
        setSubject(tsubject);
        return proceed(continuation);
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public void finish() {
        this.index = -1;
    }

    @Override // io.ktor.util.pipeline.PipelineContext, p000.qa0
    public fa0 getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public TSubject getSubject() {
        return this.subject;
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public Object proceed(Continuation<? super TSubject> continuation) {
        int i = this.index;
        if (i < 0) {
            return getSubject();
        }
        if (i < this.interceptors.size()) {
            return proceedLoop(continuation);
        }
        finish();
        return getSubject();
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public Object proceedWith(TSubject tsubject, Continuation<? super TSubject> continuation) {
        setSubject(tsubject);
        return proceed(continuation);
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public void setSubject(TSubject tsubject) {
        tsubject.getClass();
        this.subject = tsubject;
    }
}
