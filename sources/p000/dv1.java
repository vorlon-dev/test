package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class dv1 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f3923a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ uu1 f3924b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f3925c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ at1 f3926d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv1(uu1 uu1Var, String str, at1 at1Var, Continuation<? super dv1> continuation) {
        super(1, continuation);
        this.f3924b = uu1Var;
        this.f3925c = str;
        this.f3926d = at1Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new dv1(this.f3924b, this.f3925c, this.f3926d, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((dv1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f3923a;
        at1 at1Var = this.f3926d;
        uu1 uu1Var = this.f3924b;
        try {
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                ll1 ll1Var = uu1Var.f17210A;
                String appId = ((e60) uu1Var.f17240d.m10556a()).getAppId();
                String strM6356a = ((j84) ((a94) uu1Var.f17243v).f169e.m10336a()).m6356a();
                String str = this.f3925c;
                String str2 = at1Var.f1080a;
                this.f3923a = 1;
                if (((qs1) ll1Var).m9358k(appId, strM6356a, str, str2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            ul1 ul1Var = uu1Var.f17246y;
            ((jf3) ((qv1) ul1Var).f14414a).m6472c("OneSignal", "PREFS_OS_IMPRESSIONED_IAMS", uu1Var.f17224O);
        } catch (C2924vm unused) {
            uu1Var.f17224O.remove(at1Var.f1080a);
        }
        return Unit.INSTANCE;
    }
}
