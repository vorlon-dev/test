package p000;

import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class nv1 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f11411a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ uu1 f11412b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ at1 f11413c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ List f11414d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv1(uu1 uu1Var, at1 at1Var, List<? extends nt1> list, Continuation<? super nv1> continuation) {
        super(1, continuation);
        this.f11412b = uu1Var;
        this.f11413c = at1Var;
        this.f11414d = list;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new nv1(this.f11412b, this.f11413c, this.f11414d, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((nv1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f11411a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            this.f11411a = 1;
            if (this.f11412b.m10456K(this.f11413c, this.f11414d, this) == coroutine_suspended) {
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
