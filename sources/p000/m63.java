package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class m63 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public bm3 f10373a;

    /* JADX INFO: renamed from: b */
    public int f10374b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ bm3 f10375c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ z53 f10376d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m63(bm3 bm3Var, z53 z53Var, Continuation<? super m63> continuation) {
        super(2, continuation);
        this.f10375c = bm3Var;
        this.f10376d = z53Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new m63(this.f10375c, this.f10376d, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((m63) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        bm3 bm3Var;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f10374b;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            pt4 pt4Var = this.f10376d.f20337z;
            bm3 bm3Var2 = this.f10375c;
            this.f10373a = bm3Var2;
            this.f10374b = 1;
            obj = pt4Var.f13669a.receive(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            bm3Var = bm3Var2;
        } else {
            if (i != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bm3Var = this.f10373a;
            AbstractC2425a.m6890b(obj);
        }
        bm3Var.f1638a = obj;
        return Unit.INSTANCE;
    }
}
