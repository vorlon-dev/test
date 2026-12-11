package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class s43 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f15187a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ f43 f15188b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f15189c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s43(f43 f43Var, String str, Continuation<? super s43> continuation) {
        super(2, continuation);
        this.f15188b = f43Var;
        this.f15189c = str;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new s43(this.f15188b, this.f15189c, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((s43) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        tw1 tw1Var;
        e40 e40Var;
        Object objM3528c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f15187a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            f43 f43Var = this.f15188b;
            String str = this.f15189c;
            this.f15187a = 1;
            synchronized (f43Var.f4783r) {
                tw1Var = f43Var.f4767b;
                e40Var = f43Var.f4766a;
                Unit unit = Unit.INSTANCE;
            }
            int i2 = d43.f3434a[tw1Var.ordinal()];
            if (i2 == 1) {
                throw new IllegalStateException(str != null ? ba0.m1371j('\'', "Must call 'initWithContext' before '", str) : "Must call 'initWithContext' before use");
            }
            if (i2 == 2) {
                objM3528c = f43Var.m3528c(e40Var, str, this);
                if (objM3528c != vz1.getCOROUTINE_SUSPENDED()) {
                    objM3528c = Unit.INSTANCE;
                }
            } else {
                if (i2 == 3) {
                    IllegalStateException illegalStateException = f43Var.f4768c;
                    if (illegalStateException != null) {
                        throw illegalStateException;
                    }
                    throw new IllegalStateException("Initialization failed. Cannot proceed.");
                }
                objM3528c = Unit.INSTANCE;
            }
            if (objM3528c == coroutine_suspended) {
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
