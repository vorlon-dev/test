package p000;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class tl3 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f16258a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ul3 f16259b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tl3(ul3 ul3Var, Continuation<? super tl3> continuation) {
        super(1, continuation);
        this.f16259b = ul3Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new tl3(this.f16259b, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((tl3) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f16258a;
        boolean z = true;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            co1 co1Var = this.f16259b.f17070a;
            this.f16258a = 1;
            Object objAwait = ((z53) co1Var).f20325D.await(this);
            if (objAwait != vz1.getCOROUTINE_SUSPENDED()) {
                objAwait = Unit.INSTANCE;
            }
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
        }
        ul3 ul3Var = this.f16259b;
        String externalId = ((lq1) ul3Var.f17071b.m10556a()).getExternalId();
        String onesignalId = ((lq1) ul3Var.f17071b.m10556a()).getOnesignalId();
        if (externalId != null) {
            tk1.f16166a.getClass();
            if (tk1.m10067b(onesignalId)) {
                co1 co1Var2 = ul3Var.f17070a;
                C1337dz c1337dzM3701a = fm3.m3701a(be2.class);
                z53 z53Var = (z53) co1Var2;
                synchronized (z53Var.f20335x) {
                    try {
                        ArrayList arrayList = z53Var.f20335x;
                        if (arrayList != null && arrayList.isEmpty()) {
                            z = false;
                            break;
                        }
                        Iterator it = arrayList.iterator();
                        do {
                            if (!it.hasNext()) {
                                z = false;
                                break;
                            }
                        } while (!c1337dzM3701a.m3240g(((z53.C3077c) it.next()).f20340a));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (!z) {
                    qd2.m9189d("User with externalId:" + ((lq1) this.f16259b.f17071b.m10556a()).getExternalId() + " was in a bad state, causing it to not update on OneSignal's backend! We are recovering and replaying all unsent operations now.");
                    ul3 ul3Var2 = this.f16259b;
                    co1 co1Var3 = ul3Var2.f17070a;
                    String appId = ((e60) ul3Var2.f17072c.m10556a()).getAppId();
                    mq1 mq1Var = ul3Var2.f17071b;
                    ((z53) co1Var3).m11886d(new be2(appId, ((lq1) mq1Var.m10556a()).getOnesignalId(), ((lq1) mq1Var.m10556a()).getExternalId(), null, null, 16, null), false);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
