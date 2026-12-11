package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class f04 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4718a;

    /* JADX INFO: renamed from: b */
    public int f4719b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ h04 f4720c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f04(h04 h04Var, Continuation continuation, int i) {
        super(2, continuation);
        this.f4718a = i;
        this.f4720c = h04Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        int i = this.f4718a;
        h04 h04Var = this.f4720c;
        switch (i) {
            case 0:
                return new f04(h04Var, continuation, 0);
            default:
                return new f04(h04Var, continuation, 1);
        }
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        qa0 qa0Var = (qa0) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f4718a) {
            case 0:
                break;
        }
        return ((f04) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        int i = this.f4718a;
        h04 h04Var = this.f4720c;
        switch (i) {
            case 0:
                Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
                int i2 = this.f4719b;
                if (i2 == 0) {
                    AbstractC2425a.m6890b(obj);
                    x21 data = h04Var.f6275b.getData();
                    e04 e04Var = new e04(h04Var.f6276c);
                    this.f4719b = 1;
                    if (data.collect(e04Var, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC2425a.m6890b(obj);
                }
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended2 = vz1.getCOROUTINE_SUSPENDED();
                int i3 = this.f4719b;
                if (i3 != 0) {
                    if (i3 == 1) {
                        AbstractC2425a.m6890b(obj);
                        return obj;
                    }
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
                x21 data2 = h04Var.f6275b.getData();
                this.f4719b = 1;
                Object objM8600j = oq4.m8600j(data2, this);
                return objM8600j == coroutine_suspended2 ? coroutine_suspended2 : objM8600j;
        }
    }
}
