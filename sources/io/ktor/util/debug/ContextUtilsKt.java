package io.ktor.util.debug;

import io.ktor.util.debug.plugins.PluginName;
import io.ktor.util.debug.plugins.PluginsTrace;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.ba1;
import p000.da0;
import p000.ea0;
import p000.kh0;
import p000.n91;
import p000.pa4;
import p000.qa0;
import p000.vz1;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ContextUtilsKt {

    /* JADX INFO: renamed from: io.ktor.util.debug.ContextUtilsKt$addToContextInDebugMode$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.util.debug.ContextUtilsKt$addToContextInDebugMode$2", m6770f = "ContextUtils.kt", m6771l = {37}, m6772m = "invokeSuspend")
    public static final class C20392 extends pa4 implements ba1 {
        final /* synthetic */ n91 $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20392(n91 n91Var, Continuation<? super C20392> continuation) {
            super(2, continuation);
            this.$block = n91Var;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C20392(this.$block, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super T> continuation) {
            return ((C20392) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    AbstractC2425a.m6890b(obj);
                    return obj;
                }
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            n91 n91Var = this.$block;
            this.label = 1;
            Object objInvoke = n91Var.invoke(this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.debug.ContextUtilsKt$initContextInDebugMode$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.util.debug.ContextUtilsKt$initContextInDebugMode$2", m6770f = "ContextUtils.kt", m6771l = {22}, m6772m = "invokeSuspend")
    public static final class C20402 extends pa4 implements ba1 {
        final /* synthetic */ n91 $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20402(n91 n91Var, Continuation<? super C20402> continuation) {
            super(2, continuation);
            this.$block = n91Var;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C20402(this.$block, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super T> continuation) {
            return ((C20402) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    AbstractC2425a.m6890b(obj);
                    return obj;
                }
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            n91 n91Var = this.$block;
            this.label = 1;
            Object objInvoke = n91Var.invoke(this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
    }

    public static final <T> Object addToContextInDebugMode(String str, n91 n91Var, Continuation<? super T> continuation) {
        return !IntellijIdeaDebugDetector.INSTANCE.isDebuggerConnected() ? n91Var.invoke(continuation) : ym4.m11678K(continuation.getContext().plus(new PluginName(str)), new C20392(n91Var, null), continuation);
    }

    public static final <T> Object initContextInDebugMode(n91 n91Var, Continuation<? super T> continuation) {
        return !IntellijIdeaDebugDetector.INSTANCE.isDebuggerConnected() ? n91Var.invoke(continuation) : ym4.m11678K(continuation.getContext().plus(new PluginsTrace(null, 1, null)), new C20402(n91Var, null), continuation);
    }

    public static final <Element extends da0> Object useContextElementInDebugMode(ea0 ea0Var, n91 n91Var, Continuation<? super Unit> continuation) {
        if (!IntellijIdeaDebugDetector.INSTANCE.isDebuggerConnected()) {
            return Unit.INSTANCE;
        }
        da0 da0Var = continuation.getContext().get(ea0Var);
        if (da0Var != null) {
            n91Var.invoke(da0Var);
        }
        return Unit.INSTANCE;
    }
}
