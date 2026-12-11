package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class lx2 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f10242a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ bx2 f10243b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f10244c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f10245d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f10246e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ vk1 f10247f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lx2(bx2 bx2Var, String str, String str2, String str3, vk1 vk1Var, Continuation<? super lx2> continuation) {
        super(1, continuation);
        this.f10243b = bx2Var;
        this.f10244c = str;
        this.f10245d = str2;
        this.f10246e = str3;
        this.f10247f = vk1Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new lx2(this.f10243b, this.f10244c, this.f10245d, this.f10246e, this.f10247f, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((lx2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f10242a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            this.f10242a = 1;
            if (bx2.m1671a(this.f10243b, this.f10244c, this.f10245d, this.f10246e, this.f10247f, this) == coroutine_suspended) {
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
