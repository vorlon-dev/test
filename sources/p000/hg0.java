package p000;

import java.util.Iterator;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class hg0 implements x21 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6596a;

    /* JADX INFO: renamed from: b */
    public final Object f6597b;

    public /* synthetic */ hg0(Object obj, int i) {
        this.f6596a = i;
        this.f6597b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0080  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // p000.x21
    public final Object collect(y21 y21Var, Continuation continuation) throws Throwable {
        z21 z21Var;
        int i;
        Iterator it;
        int i2;
        C2982x c2982x;
        ks3 ks3Var;
        Throwable th;
        int i3 = this.f6596a;
        Object obj = this.f6597b;
        int i4 = 1;
        switch (i3) {
            case 0:
                Object objCollect = ((f31) obj).collect(new C1546hv(y21Var, i4), continuation);
                return objCollect == vz1.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            case 1:
                if (continuation instanceof z21) {
                    z21Var = (z21) continuation;
                    int i5 = z21Var.f20227b;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        z21Var.f20227b = i5 - Integer.MIN_VALUE;
                    } else {
                        z21Var = new z21(this, continuation);
                    }
                } else {
                    z21Var = new z21(this, continuation);
                }
                Object obj2 = z21Var.f20226a;
                Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
                int i6 = z21Var.f20227b;
                if (i6 == 0) {
                    AbstractC2425a.m6890b(obj2);
                    i = 0;
                    it = ((Iterable) obj).iterator();
                    i2 = 0;
                } else {
                    if (i6 != 1) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    int i7 = z21Var.f20232v;
                    int i8 = z21Var.f20231f;
                    it = z21Var.f20230e;
                    y21 y21Var2 = z21Var.f20229d;
                    AbstractC2425a.m6890b(obj2);
                    i2 = i8;
                    i = i7;
                    y21Var = y21Var2;
                }
                while (it.hasNext()) {
                    Object next = it.next();
                    z21Var.f20229d = y21Var;
                    z21Var.f20230e = it;
                    z21Var.f20231f = i2;
                    z21Var.f20232v = i;
                    z21Var.f20227b = 1;
                    if (y21Var.emit(next, z21Var) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            default:
                if (continuation instanceof C2982x) {
                    c2982x = (C2982x) continuation;
                    int i9 = c2982x.f18634d;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        c2982x.f18634d = i9 - Integer.MIN_VALUE;
                    } else {
                        c2982x = new C2982x(this, continuation);
                    }
                } else {
                    c2982x = new C2982x(this, continuation);
                }
                Object obj3 = c2982x.f18632b;
                Object coroutine_suspended2 = vz1.getCOROUTINE_SUSPENDED();
                int i10 = c2982x.f18634d;
                if (i10 != 0) {
                    if (i10 != 1) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ks3Var = c2982x.f18631a;
                    try {
                        AbstractC2425a.m6890b(obj3);
                        ks3Var.releaseIntercepted();
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        ks3Var.releaseIntercepted();
                        throw th;
                    }
                }
                AbstractC2425a.m6890b(obj3);
                ks3 ks3Var2 = new ks3(y21Var, c2982x.getContext());
                try {
                    c2982x.f18631a = ks3Var2;
                    c2982x.f18634d = 1;
                    Object objInvoke = ((ba1) obj).invoke(ks3Var2, c2982x);
                    if (objInvoke != vz1.getCOROUTINE_SUSPENDED()) {
                        objInvoke = Unit.INSTANCE;
                        break;
                    }
                    if (objInvoke == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                    ks3Var = ks3Var2;
                    ks3Var.releaseIntercepted();
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    ks3Var = ks3Var2;
                    th = th3;
                    ks3Var.releaseIntercepted();
                    throw th;
                }
        }
    }
}
