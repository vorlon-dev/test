package p000;

import androidx.work.CoroutineWorker;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ta0 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15987a;

    /* JADX INFO: renamed from: b */
    public int f15988b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f15989c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ta0(Object obj, Continuation continuation, int i) {
        super(2, continuation);
        this.f15987a = i;
        this.f15989c = obj;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        int i = this.f15987a;
        Object obj2 = this.f15989c;
        switch (i) {
            case 0:
                return new ta0((CoroutineWorker) obj2, continuation, 0);
            case 1:
                return new ta0((c12) obj2, continuation, 1);
            default:
                return new ta0((ii2) obj2, continuation, 2);
        }
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        qa0 qa0Var = (qa0) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f15987a) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((ta0) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        int i = this.f15987a;
        Object obj2 = this.f15989c;
        switch (i) {
            case 0:
                CoroutineWorker coroutineWorker = (CoroutineWorker) obj2;
                b04 b04Var = coroutineWorker.f987f;
                Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
                int i2 = this.f15988b;
                try {
                    if (i2 == 0) {
                        AbstractC2425a.m6890b(obj);
                        this.f15988b = 1;
                        obj = coroutineWorker.mo1170g(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC2425a.m6890b(obj);
                    }
                    b04Var.m1304i((u82) obj);
                    break;
                } catch (Throwable th) {
                    b04Var.m1305j(th);
                }
                return Unit.INSTANCE;
            case 1:
                Object coroutine_suspended2 = vz1.getCOROUTINE_SUSPENDED();
                int i3 = this.f15988b;
                if (i3 == 0) {
                    AbstractC2425a.m6890b(obj);
                    x21 data = ((c12) obj2).f1949c.getData();
                    this.f15988b = 1;
                    obj = oq4.m8602l(data, this);
                    if (obj == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i3 != 1) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC2425a.m6890b(obj);
                }
                xq2 xq2Var = (xq2) obj;
                return xq2Var != null ? xq2Var.m11367a() : nr0.f11321a;
            default:
                Object coroutine_suspended3 = vz1.getCOROUTINE_SUSPENDED();
                int i4 = this.f15988b;
                if (i4 != 0) {
                    if (i4 == 1) {
                        AbstractC2425a.m6890b(obj);
                        return obj;
                    }
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
                gi2 gi2Var = ((ii2) obj2).f7236a;
                this.f15988b = 1;
                Object objMo4185a = gi2Var.mo4185a(this);
                return objMo4185a == coroutine_suspended3 ? coroutine_suspended3 : objMo4185a;
        }
    }
}
