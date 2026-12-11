package p000;

import android.content.BroadcastReceiver;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: lq */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2483lq extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f10127a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ da1 f10128b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f10129c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ BroadcastReceiver.PendingResult f10130d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2483lq(da1 da1Var, boolean z, BroadcastReceiver.PendingResult pendingResult, Continuation<? super C2483lq> continuation) {
        super(1, continuation);
        this.f10128b = da1Var;
        this.f10129c = z;
        this.f10130d = pendingResult;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new C2483lq(this.f10128b, this.f10129c, this.f10130d, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((C2483lq) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f10127a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            Boolean boolValueOf = Boolean.valueOf(this.f10129c);
            this.f10127a = 1;
            if (this.f10128b.invoke(boolValueOf, this.f10130d, this) == coroutine_suspended) {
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
