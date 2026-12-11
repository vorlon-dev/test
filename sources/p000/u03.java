package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class u03 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f16653a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ o03 f16654b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f16655c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u03(o03 o03Var, boolean z, Continuation<? super u03> continuation) {
        super(2, continuation);
        this.f16654b = o03Var;
        this.f16655c = z;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new u03(this.f16654b, this.f16655c, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((u03) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f16653a;
        if (i != 0) {
            if (i == 1) {
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC2425a.m6890b(obj);
        ln1 ln1Var = this.f16654b.f11506b;
        this.f16653a = 1;
        Object objM5808j = ((iy2) ln1Var).m5808j(this.f16655c, this);
        return objM5808j == coroutine_suspended ? coroutine_suspended : objM5808j;
    }
}
