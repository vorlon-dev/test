package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class dg0 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3651a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f3652b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dg0(dy3 dy3Var, Continuation continuation) {
        super(2, continuation);
        this.f3651a = 2;
        this.f3652b = dy3Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f3651a) {
            case 0:
                dg0 dg0Var = new dg0(2, continuation, 0);
                dg0Var.f3652b = obj;
                return dg0Var;
            case 1:
                dg0 dg0Var2 = new dg0(2, continuation, 1);
                dg0Var2.f3652b = obj;
                return dg0Var2;
            default:
                return new dg0((dy3) this.f3652b, continuation);
        }
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3651a) {
            case 0:
                return ((dg0) create((b64) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((dg0) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((dg0) create((dy3) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        int i = this.f3651a;
        vz1.getCOROUTINE_SUSPENDED();
        switch (i) {
            case 0:
                AbstractC2425a.m6890b(obj);
                return Boolean.valueOf(!(((b64) this.f3652b) instanceof uz0));
            case 1:
                AbstractC2425a.m6890b(obj);
                vc4.m10669v("Error failed to fetch the remote configs: ", (String) this.f3652b, "FirebaseSessions");
                return Unit.INSTANCE;
            default:
                AbstractC2425a.m6890b(obj);
                return (dy3) this.f3652b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dg0(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.f3651a = i2;
    }
}
