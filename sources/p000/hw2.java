package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class hw2 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public yl3 f6829a;

    /* JADX INFO: renamed from: b */
    public int f6830b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ lw2 f6831c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ n03 f6832d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ yl3 f6833e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ou2 f6834f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw2(lw2 lw2Var, n03 n03Var, yl3 yl3Var, ou2 ou2Var, Continuation<? super hw2> continuation) {
        super(1, continuation);
        this.f6831c = lw2Var;
        this.f6832d = n03Var;
        this.f6833e = yl3Var;
        this.f6834f = ou2Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new hw2(this.f6831c, this.f6832d, this.f6833e, this.f6834f, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((hw2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        yl3 yl3Var;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f6830b;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            bx2 bx2Var = (bx2) this.f6831c.f10227f;
            n03 n03Var = this.f6832d;
            n03Var.getClass();
            bx2Var.f1833l.m9398a(new ix2(n03Var));
            if (n03Var.f10911b) {
                yl3 yl3Var2 = this.f6833e;
                yl3Var2.f19827a = false;
                pt4 pt4Var = this.f6834f.f12918a;
                this.f6829a = yl3Var2;
                this.f6830b = 1;
                Object objReceive = pt4Var.f13669a.receive(this);
                if (objReceive == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objReceive;
                yl3Var = yl3Var2;
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yl3Var = this.f6829a;
        AbstractC2425a.m6890b(obj);
        yl3Var.f19827a = ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }
}
