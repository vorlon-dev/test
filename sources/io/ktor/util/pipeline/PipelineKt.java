package io.ktor.util.pipeline;

import io.ktor.util.debug.ContextUtilsKt;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.da1;
import p000.kh0;
import p000.n91;
import p000.nz1;
import p000.pa4;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class PipelineKt {

    /* JADX INFO: renamed from: io.ktor.util.pipeline.PipelineKt$execute$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.util.pipeline.PipelineKt$execute$2", m6770f = "Pipeline.kt", m6771l = {510}, m6772m = "invokeSuspend")
    public static final class C20442 extends pa4 implements n91 {
        final /* synthetic */ TContext $context;
        final /* synthetic */ Pipeline<Unit, TContext> $this_execute;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20442(Pipeline<Unit, TContext> pipeline, TContext tcontext, Continuation<? super C20442> continuation) {
            super(1, continuation);
            this.$this_execute = pipeline;
            this.$context = tcontext;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C20442(this.$this_execute, this.$context, continuation);
        }

        @Override // p000.n91
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C20442) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                Pipeline<Unit, TContext> pipeline = this.$this_execute;
                TContext tcontext = this.$context;
                Unit unit = Unit.INSTANCE;
                this.label = 1;
                if (pipeline.execute(tcontext, unit, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.pipeline.PipelineKt$intercept$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.util.pipeline.PipelineKt$intercept$1", m6770f = "Pipeline.kt", m6771l = {528}, m6772m = "invokeSuspend")
    public static final class C20451 extends pa4 implements da1 {
        final /* synthetic */ da1 $block;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20451(da1 da1Var, Continuation<? super C20451> continuation) {
            super(3, continuation);
            this.$block = da1Var;
        }

        @Override // p000.da1
        public final Object invoke(PipelineContext<? extends Object, TContext> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
            C20451 c20451 = new C20451(this.$block, continuation);
            c20451.L$0 = pipelineContext;
            c20451.L$1 = obj;
            return c20451.invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                nz1.m7895K();
                throw null;
            }
            if (i == 1) {
                AbstractC2425a.m6890b(obj);
                return Unit.INSTANCE;
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public static final <TContext> Object execute(Pipeline<Unit, TContext> pipeline, TContext tcontext, Continuation<? super Unit> continuation) {
        Object objInitContextInDebugMode = ContextUtilsKt.initContextInDebugMode(new C20442(pipeline, tcontext, null), continuation);
        return objInitContextInDebugMode == vz1.getCOROUTINE_SUSPENDED() ? objInitContextInDebugMode : Unit.INSTANCE;
    }

    private static final <TContext> Object execute$$forInline(Pipeline<Unit, TContext> pipeline, TContext tcontext, Continuation<? super Unit> continuation) {
        ContextUtilsKt.initContextInDebugMode(new C20442(pipeline, tcontext, null), continuation);
        return Unit.INSTANCE;
    }

    public static final <TSubject, TContext> void intercept(Pipeline<?, TContext> pipeline, PipelinePhase pipelinePhase, da1 da1Var) {
        pipeline.getClass();
        pipelinePhase.getClass();
        da1Var.getClass();
        nz1.m7895K();
        throw null;
    }
}
