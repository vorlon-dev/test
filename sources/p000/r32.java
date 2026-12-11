package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.serialization.json.AbstractC2427b;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class r32 extends mp3 implements da1 {

    /* JADX INFO: renamed from: a */
    public int f14548a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ sh0 f14549b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1338e f14550c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r32(C1338e c1338e, Continuation continuation) {
        super(3, continuation);
        this.f14550c = c1338e;
    }

    @Override // p000.da1
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        r32 r32Var = new r32(this.f14550c, (Continuation) obj3);
        r32Var.f14549b = (sh0) obj;
        return r32Var.invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        C1338e c1338e = this.f14550c;
        AbstractC3023y0 abstractC3023y0 = (AbstractC3023y0) c1338e.f3990d;
        sh0 sh0Var = this.f14549b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f14548a;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            byte bM11445v = abstractC3023y0.m11445v();
            if (bM11445v == 1) {
                return c1338e.m3263g(true);
            }
            if (bM11445v == 0) {
                return c1338e.m3263g(false);
            }
            if (bM11445v != 6) {
                if (bM11445v == 8) {
                    return c1338e.m3262f();
                }
                AbstractC3023y0.m11430q(abstractC3023y0, "Can't begin reading element, unexpected token", 0, null, 6);
                throw null;
            }
            this.f14549b = null;
            this.f14548a = 1;
            obj = C1338e.m3257d(c1338e, sh0Var, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
        }
        return (AbstractC2427b) obj;
    }
}
