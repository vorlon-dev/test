package io.ktor.http.content;

import java.lang.reflect.Method;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2686q2;
import p000.ba1;
import p000.bb4;
import p000.cj0;
import p000.in0;
import p000.kh0;
import p000.kj0;
import p000.n91;
import p000.nz1;
import p000.pa4;
import p000.qa0;
import p000.vz1;
import p000.w52;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class BlockingBridgeKt {
    private static final w52 isParkingAllowedFunction$delegate = new bb4(new C2686q2(6));

    /* JADX INFO: renamed from: io.ktor.http.content.BlockingBridgeKt$withBlockingAndRedispatch$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.content.BlockingBridgeKt$withBlockingAndRedispatch$2", m6770f = "BlockingBridge.kt", m6771l = {45}, m6772m = "invokeSuspend")
    public static final class C19792 extends pa4 implements ba1 {
        final /* synthetic */ n91 $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19792(n91 n91Var, Continuation<? super C19792> continuation) {
            super(2, continuation);
            this.$block = n91Var;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C19792(this.$block, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C19792) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                n91 n91Var = this.$block;
                this.label = 1;
                if (n91Var.invoke(this) == coroutine_suspended) {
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

    private static final Method isParkingAllowedFunction() {
        return (Method) isParkingAllowedFunction$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method isParkingAllowedFunction_delegate$lambda$0() {
        try {
            return Class.forName("io.ktor.utils.io.jvm.javaio.PollersKt").getMethod("isParkingAllowed", null);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static final boolean safeToRunInPlace() {
        try {
            Method methodIsParkingAllowedFunction = isParkingAllowedFunction();
            if (methodIsParkingAllowedFunction != null) {
                return nz1.m7903b(methodIsParkingAllowedFunction.invoke(null, null), Boolean.TRUE);
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static final Object withBlocking(n91 n91Var, Continuation<? super Unit> continuation) throws Throwable {
        if (safeToRunInPlace()) {
            Object objInvoke = n91Var.invoke(continuation);
            return objInvoke == vz1.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
        }
        Object objWithBlockingAndRedispatch = withBlockingAndRedispatch(n91Var, continuation);
        return objWithBlockingAndRedispatch == vz1.getCOROUTINE_SUSPENDED() ? objWithBlockingAndRedispatch : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object withBlockingAndRedispatch(n91 n91Var, Continuation<? super Unit> continuation) throws Throwable {
        kj0 kj0Var = in0.f7320a;
        Object objM11678K = ym4.m11678K(cj0.f2297b, new C19792(n91Var, null), continuation);
        return objM11678K == vz1.getCOROUTINE_SUSPENDED() ? objM11678K : Unit.INSTANCE;
    }
}
