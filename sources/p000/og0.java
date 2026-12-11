package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class og0 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11799a;

    /* JADX INFO: renamed from: b */
    public int f11800b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ boolean f11801c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ tg0 f11802d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f11803e;

    /* JADX INFO: renamed from: f */
    public Object f11804f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ og0(tg0 tg0Var, int i, Continuation continuation, int i2) {
        super(2, continuation);
        this.f11799a = i2;
        this.f11802d = tg0Var;
        this.f11803e = i;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        int i = this.f11799a;
        int i2 = this.f11803e;
        tg0 tg0Var = this.f11802d;
        switch (i) {
            case 0:
                og0 og0Var = new og0(tg0Var, i2, continuation, 0);
                og0Var.f11801c = ((Boolean) obj).booleanValue();
                return og0Var;
            default:
                og0 og0Var2 = new og0(tg0Var, i2, continuation, 1);
                og0Var2.f11801c = ((Boolean) obj).booleanValue();
                return og0Var2;
        }
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f11799a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        Continuation continuation = (Continuation) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((og0) create(bool, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:23:0x005f  */
    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        boolean z;
        b64 cl3Var;
        boolean z2;
        Object obj2;
        int iHashCode;
        int i = this.f11799a;
        int iIntValue = this.f11803e;
        boolean z3 = false;
        tg0 tg0Var = this.f11802d;
        switch (i) {
            case 0:
                Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
                int i2 = this.f11800b;
                try {
                    if (i2 == 0) {
                        AbstractC2425a.m6890b(obj);
                        z3 = this.f11801c;
                        this.f11801c = z3;
                        this.f11800b = 1;
                        obj = tg0.m10019g(tg0Var, z3, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            z = this.f11801c;
                            th = (Throwable) this.f11804f;
                            AbstractC2425a.m6890b(obj);
                            iIntValue = ((Number) obj).intValue();
                            th = th;
                            z3 = z;
                            cl3Var = new cl3(th, iIntValue);
                            return new c93(cl3Var, Boolean.valueOf(z3));
                        }
                        z3 = this.f11801c;
                        AbstractC2425a.m6890b(obj);
                    }
                    cl3Var = (b64) obj;
                    break;
                } catch (Throwable th2) {
                    th = th2;
                    if (z3) {
                        jy1 jy1VarM10021h = tg0Var.m10021h();
                        this.f11804f = th;
                        this.f11801c = z3;
                        this.f11800b = 2;
                        Object objMo6643d = jy1VarM10021h.mo6643d(this);
                        if (objMo6643d != coroutine_suspended) {
                            obj = objMo6643d;
                            th = th;
                            z = z3;
                        }
                        return coroutine_suspended;
                    }
                }
                return new c93(cl3Var, Boolean.valueOf(z3));
            default:
                Object coroutine_suspended2 = vz1.getCOROUTINE_SUSPENDED();
                int i3 = this.f11800b;
                if (i3 == 0) {
                    AbstractC2425a.m6890b(obj);
                    z2 = this.f11801c;
                    this.f11801c = z2;
                    this.f11800b = 1;
                    obj = tg0Var.m10022i(this);
                    if (obj != coroutine_suspended2) {
                    }
                    return coroutine_suspended2;
                }
                if (i3 == 1) {
                    z2 = this.f11801c;
                    AbstractC2425a.m6890b(obj);
                } else {
                    if (i3 != 2) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = this.f11804f;
                    AbstractC2425a.m6890b(obj);
                }
                iIntValue = ((Number) obj).intValue();
                obj = obj2;
                if (obj != null) {
                    iHashCode = obj.hashCode();
                } else {
                    iHashCode = 0;
                }
                return new if0(obj, iHashCode, iIntValue);
                if (z2) {
                    jy1 jy1VarM10021h2 = tg0Var.m10021h();
                    this.f11804f = obj;
                    this.f11800b = 2;
                    Object objMo6643d2 = jy1VarM10021h2.mo6643d(this);
                    if (objMo6643d2 != coroutine_suspended2) {
                        Object obj3 = obj;
                        obj = objMo6643d2;
                        obj2 = obj3;
                        iIntValue = ((Number) obj).intValue();
                        obj = obj2;
                    }
                    return coroutine_suspended2;
                }
                if (obj != null) {
                    iHashCode = obj.hashCode();
                } else {
                    iHashCode = 0;
                }
                return new if0(obj, iHashCode, iIntValue);
        }
    }
}
