package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: fv */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1455fv extends C2718qw {

    /* JADX INFO: renamed from: e */
    public final ba1 f5416e;

    public C1455fv(ba1 ba1Var, fa0 fa0Var, int i, EnumC2805ss enumC2805ss) {
        super(ba1Var, fa0Var, i, enumC2805ss);
        this.f5416e = ba1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.C2718qw, p000.AbstractC2675pw
    /* JADX INFO: renamed from: d */
    public final Object mo3948d(pg3 pg3Var, Continuation continuation) {
        C1403ev c1403ev;
        Object obj;
        if (continuation instanceof C1403ev) {
            c1403ev = (C1403ev) continuation;
            int i = c1403ev.f4602d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1403ev.f4602d = i - Integer.MIN_VALUE;
            } else {
                c1403ev = new C1403ev(this, (z80) continuation);
            }
        } else {
            c1403ev = new C1403ev(this, (z80) continuation);
        }
        Object obj2 = c1403ev.f4600b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c1403ev.f4602d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj2);
            c1403ev.f4599a = pg3Var;
            c1403ev.f4602d = 1;
            if (super.mo3948d(pg3Var, c1403ev) == coroutine_suspended) {
                obj = pg3Var;
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            pg3 pg3Var2 = c1403ev.f4599a;
            AbstractC2425a.m6890b(obj2);
            obj = pg3Var2;
        }
        obj = pg3Var;
        if (((AbstractC2580nw) obj).f11421d.isClosedForSend()) {
            return Unit.INSTANCE;
        }
        C0522cg.m1953m("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
        return null;
    }

    @Override // p000.C2718qw, p000.AbstractC2675pw
    /* JADX INFO: renamed from: e */
    public final AbstractC2675pw mo3949e(fa0 fa0Var, int i, EnumC2805ss enumC2805ss) {
        return new C1455fv(this.f5416e, fa0Var, i, enumC2805ss);
    }
}
