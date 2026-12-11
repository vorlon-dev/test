package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: hv */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1546hv implements y21 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6812a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f6813b;

    public /* synthetic */ C1546hv(Object obj, int i) {
        this.f6812a = i;
        this.f6813b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    @Override // p000.y21
    public final Object emit(Object obj, Continuation continuation) throws Throwable {
        gg0 gg0Var;
        int i = this.f6812a;
        Object obj2 = this.f6813b;
        switch (i) {
            case 0:
                ((n70) obj2).accept(obj);
                return Unit.INSTANCE;
            case 1:
                if (continuation instanceof gg0) {
                    gg0Var = (gg0) continuation;
                    int i2 = gg0Var.f5854b;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        gg0Var.f5854b = i2 - Integer.MIN_VALUE;
                    } else {
                        gg0Var = new gg0(this, continuation);
                    }
                } else {
                    gg0Var = new gg0(this, continuation);
                }
                Object obj3 = gg0Var.f5853a;
                Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
                int i3 = gg0Var.f5854b;
                if (i3 != 0) {
                    if (i3 == 1) {
                        AbstractC2425a.m6890b(obj3);
                        return Unit.INSTANCE;
                    }
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj3);
                y21 y21Var = (y21) obj2;
                b64 b64Var = (b64) obj;
                if (b64Var instanceof cl3) {
                    throw ((cl3) b64Var).f2354b;
                }
                if (b64Var instanceof if0) {
                    Object obj4 = ((if0) b64Var).f7168b;
                    gg0Var.f5854b = 1;
                    if (y21Var.emit(obj4, gg0Var) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                if ((b64Var instanceof uz0) || (b64Var instanceof zn4) || (b64Var instanceof xt2)) {
                    C0522cg.m1953m("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                } else {
                    C0522cg.m1945e();
                }
                return null;
            case 2:
                tg0 tg0Var = (tg0) obj2;
                if (tg0Var.f16085h.m9459i() instanceof uz0) {
                    return Unit.INSTANCE;
                }
                Object objM10018f = tg0.m10018f(tg0Var, true, continuation);
                return objM10018f == vz1.getCOROUTINE_SUSPENDED() ? objM10018f : Unit.INSTANCE;
            default:
                fy3 fy3Var = (fy3) obj;
                a24 a24Var = (a24) obj2;
                fy3Var.getClass();
                a24Var.f44h = fy3Var;
                if (a24Var.f46j) {
                    a24Var.f46j = false;
                    a24Var.m124c();
                }
                Object objM122a = a24.m122a(a24Var, fy3Var.f5459a.f7633a, x14.f18671a, continuation);
                return objM122a == vz1.getCOROUTINE_SUSPENDED() ? objM122a : Unit.INSTANCE;
        }
    }
}
