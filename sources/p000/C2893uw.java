package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: uw */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2893uw extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17303a = 0;

    /* JADX INFO: renamed from: b */
    public int f17304b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f17305c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3018xw f17306d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ y21 f17307e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2893uw(C3018xw c3018xw, y21 y21Var, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f17306d = c3018xw;
        this.f17307e = y21Var;
        this.f17305c = obj;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        int i = this.f17303a;
        y21 y21Var = this.f17307e;
        C3018xw c3018xw = this.f17306d;
        switch (i) {
            case 0:
                return new C2893uw(c3018xw, y21Var, this.f17305c, continuation);
            default:
                C2893uw c2893uw = new C2893uw(c3018xw, y21Var, continuation);
                c2893uw.f17305c = obj;
                return c2893uw;
        }
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        qa0 qa0Var = (qa0) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f17303a) {
            case 0:
                break;
        }
        return ((C2893uw) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        int i = this.f17303a;
        y21 y21Var = this.f17307e;
        C3018xw c3018xw = this.f17306d;
        switch (i) {
            case 0:
                Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
                int i2 = this.f17304b;
                if (i2 == 0) {
                    AbstractC2425a.m6890b(obj);
                    o31 o31Var = c3018xw.f19235e;
                    Object obj2 = this.f17305c;
                    this.f17304b = 1;
                    if (o31Var.invoke(y21Var, obj2, this) == coroutine_suspended) {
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
                qa0 qa0Var = (qa0) this.f17305c;
                Object coroutine_suspended2 = vz1.getCOROUTINE_SUSPENDED();
                int i3 = this.f17304b;
                if (i3 == 0) {
                    AbstractC2425a.m6890b(obj);
                    bm3 bm3Var = new bm3();
                    x21 x21Var = c3018xw.f15715d;
                    C2977ww c2977ww = new C2977ww(bm3Var, qa0Var, c3018xw, y21Var);
                    this.f17305c = null;
                    this.f17304b = 1;
                    if (x21Var.collect(c2977ww, this) == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i3 != 1) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC2425a.m6890b(obj);
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2893uw(C3018xw c3018xw, y21 y21Var, Continuation continuation) {
        super(2, continuation);
        this.f17306d = c3018xw;
        this.f17307e = y21Var;
    }
}
