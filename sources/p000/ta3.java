package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ta3 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f15993a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int[] f15994b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ra3 f15995c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String[] f15996d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f15997e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta3(int[] iArr, ra3 ra3Var, String[] strArr, boolean z, Continuation<? super ta3> continuation) {
        super(2, continuation);
        this.f15994b = iArr;
        this.f15995c = ra3Var;
        this.f15996d = strArr;
        this.f15997e = z;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new ta3(this.f15994b, this.f15995c, this.f15996d, this.f15997e, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((ta3) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f15993a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            this.f15993a = 1;
            if (t93.m9976k(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
        }
        int[] iArr = this.f15994b;
        boolean z = false;
        if (iArr.length != 0 && iArr[0] == 0) {
            z = true;
        }
        ra3 ra3Var = this.f15995c;
        bb4 bb4Var = ra3Var.f14667c;
        bb4 bb4Var2 = ra3Var.f14666b;
        ((qa3) bb4Var.getValue()).m9178a(new ka3(ra3Var.f14671g, (String) AbstractC2606oe.m8110z(this.f15996d), ((ko3) bb4Var2.getValue()).f9363c, ((ko3) bb4Var2.getValue()).f9364d), z, Boolean.valueOf(this.f15997e), true);
        e64 e64Var = ra3Var.f14668d;
        Boolean bool = Boolean.TRUE;
        e64Var.getClass();
        e64Var.m3323d(null, bool);
        return Unit.INSTANCE;
    }
}
