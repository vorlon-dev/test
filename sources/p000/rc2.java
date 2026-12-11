package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rc2 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f14693a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ oc2 f14694b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ byte[] f14695c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc2(oc2 oc2Var, byte[] bArr, Continuation<? super rc2> continuation) {
        super(1, continuation);
        this.f14694b = oc2Var;
        this.f14695c = bArr;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new rc2(this.f14694b, this.f14695c, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((rc2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f14693a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            this.f14693a = 1;
            Object objM8028b = oc2.m8028b(this.f14694b, this.f14695c, this);
            return objM8028b == coroutine_suspended ? coroutine_suspended : objM8028b;
        }
        if (i == 1) {
            AbstractC2425a.m6890b(obj);
            return obj;
        }
        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
