package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class l31 implements y21 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9628a = 1;

    /* JADX INFO: renamed from: b */
    public final Object f9629b;

    /* JADX INFO: renamed from: c */
    public final Object f9630c;

    /* JADX INFO: renamed from: d */
    public final pa4 f9631d;

    public l31(y21 y21Var, fa0 fa0Var) {
        this.f9629b = fa0Var;
        this.f9630c = AbstractC2606oe.m8070Y(fa0Var);
        this.f9631d = new C2131iv(y21Var, null, 13);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    /* JADX WARN: Code duplicated, block: B:35:0x0089  */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    @Override // p000.y21
    public final Object emit(Object obj, Continuation continuation) throws Throwable {
        k31 k31Var;
        int i = this.f9628a;
        pa4 pa4Var = this.f9631d;
        Object obj2 = this.f9630c;
        Object obj3 = this.f9629b;
        switch (i) {
            case 0:
                y21 y21Var = (y21) obj2;
                yl3 yl3Var = (yl3) obj3;
                if (continuation instanceof k31) {
                    k31Var = (k31) continuation;
                    int i2 = k31Var.f8926d;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        k31Var.f8926d = i2 - Integer.MIN_VALUE;
                    } else {
                        k31Var = new k31(this, continuation);
                    }
                } else {
                    k31Var = new k31(this, continuation);
                }
                Object objInvoke = k31Var.f8924b;
                Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
                int i3 = k31Var.f8926d;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            obj = k31Var.f8923a;
                            AbstractC2425a.m6890b(objInvoke);
                            if (!((Boolean) objInvoke).booleanValue()) {
                                yl3Var.f19827a = true;
                                k31Var.f8923a = null;
                                k31Var.f8926d = 3;
                                if (y21Var.emit(obj, k31Var) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        } else if (i3 != 3) {
                            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    AbstractC2425a.m6890b(objInvoke);
                } else {
                    AbstractC2425a.m6890b(objInvoke);
                    if (yl3Var.f19827a) {
                        k31Var.f8923a = null;
                        k31Var.f8926d = 1;
                        if (y21Var.emit(obj, k31Var) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        k31Var.f8923a = obj;
                        k31Var.f8926d = 2;
                        objInvoke = ((eg0) pa4Var).invoke(obj, k31Var);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (!((Boolean) objInvoke).booleanValue()) {
                            yl3Var.f19827a = true;
                            k31Var.f8923a = null;
                            k31Var.f8926d = 3;
                            if (y21Var.emit(obj, k31Var) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            default:
                Object objM4035u = g36.m4035u((fa0) obj3, obj, obj2, (C2131iv) pa4Var, continuation);
                return objM4035u == vz1.getCOROUTINE_SUSPENDED() ? objM4035u : Unit.INSTANCE;
        }
    }

    public l31(yl3 yl3Var, y21 y21Var, eg0 eg0Var) {
        this.f9629b = yl3Var;
        this.f9630c = y21Var;
        this.f9631d = eg0Var;
    }
}
