package p000;

import android.util.Log;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class w14 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18022a;

    /* JADX INFO: renamed from: b */
    public int f18023b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ a24 f18024c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w14(a24 a24Var, Continuation continuation, int i) {
        super(2, continuation);
        this.f18022a = i;
        this.f18024c = a24Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        int i = this.f18022a;
        a24 a24Var = this.f18024c;
        switch (i) {
            case 0:
                return new w14(a24Var, continuation, 0);
            default:
                return new w14(a24Var, continuation, 1);
        }
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        qa0 qa0Var = (qa0) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f18022a) {
            case 0:
                break;
        }
        return ((w14) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        int i = this.f18022a;
        a24 a24Var = this.f18024c;
        Continuation continuation = null;
        switch (i) {
            case 0:
                Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
                int i2 = this.f18023b;
                if (i2 == 0) {
                    AbstractC2425a.m6890b(obj);
                    d31 d31Var = new d31(a24Var.f41e.getData(), new v14(a24Var, null), 1);
                    C1546hv c1546hv = new C1546hv(a24Var, 3);
                    this.f18023b = 1;
                    if (d31Var.collect(c1546hv, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC2425a.m6890b(obj);
                }
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended2 = vz1.getCOROUTINE_SUSPENDED();
                int i3 = this.f18023b;
                try {
                    if (i3 == 0) {
                        AbstractC2425a.m6890b(obj);
                        vf0 vf0Var = a24Var.f41e;
                        y14 y14Var = new y14(a24Var, continuation, 0);
                        this.f18023b = 1;
                        if (vf0Var.mo10020a(y14Var, this) == coroutine_suspended2) {
                            return coroutine_suspended2;
                        }
                    } else {
                        if (i3 != 1) {
                            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        AbstractC2425a.m6890b(obj);
                    }
                    break;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    fy3 fy3Var = a24Var.f44h;
                    if (fy3Var == null) {
                        nz1.m7896L("localSessionData");
                        throw null;
                    }
                    a24Var.f40d.getClass();
                    a24Var.f44h = fy3.m3981a(fy3Var, null, ue4.m10375a(), null, 5);
                }
                return Unit.INSTANCE;
        }
    }
}
