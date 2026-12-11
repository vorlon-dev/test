package p000;

import java.util.Iterator;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class k63 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f8972a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ z53 f8973b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k63(z53 z53Var, Continuation<? super k63> continuation) {
        super(2, continuation);
        this.f8973b = z53Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new k63(this.f8973b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((k63) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws Exception {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f8972a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            z53 z53Var = this.f8973b;
            y53 y53Var = z53Var.f20327a;
            y53Var.m7278j();
            Iterator it = h10.m4376R0(y53Var.m7277i()).iterator();
            while (it.hasNext()) {
                z53Var.m11891i(new z53.C3077c((v53) it.next(), null, z53Var.f20326E, 0, 10, null), false, false, 0);
            }
            z53Var.f20325D.m1801z(Unit.INSTANCE);
            this.f8972a = 1;
            if (z53.m11883a(z53Var, this) == coroutine_suspended) {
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
