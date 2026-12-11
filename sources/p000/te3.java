package p000;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class te3 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16058a;

    /* JADX INFO: renamed from: b */
    public int f16059b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f16060c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ba1 f16061d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ te3(ba1 ba1Var, Continuation continuation, int i) {
        super(2, continuation);
        this.f16058a = i;
        this.f16061d = ba1Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        int i = this.f16058a;
        ba1 ba1Var = this.f16061d;
        switch (i) {
            case 0:
                te3 te3Var = new te3(ba1Var, continuation, 0);
                te3Var.f16060c = obj;
                return te3Var;
            default:
                te3 te3Var2 = new te3(ba1Var, continuation, 1);
                te3Var2.f16060c = obj;
                return te3Var2;
        }
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        xq2 xq2Var = (xq2) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f16058a) {
            case 0:
                break;
        }
        return ((te3) create(xq2Var, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        int i = this.f16058a;
        ba1 ba1Var = this.f16061d;
        switch (i) {
            case 0:
                Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
                int i2 = this.f16059b;
                if (i2 == 0) {
                    AbstractC2425a.m6890b(obj);
                    xq2 xq2Var = (xq2) this.f16060c;
                    this.f16059b = 1;
                    obj = ba1Var.invoke(xq2Var, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC2425a.m6890b(obj);
                }
                xq2 xq2Var2 = (xq2) obj;
                xq2Var2.getClass();
                ((AtomicBoolean) xq2Var2.f19121b.f6099b).set(true);
                return xq2Var2;
            default:
                Object coroutine_suspended2 = vz1.getCOROUTINE_SUSPENDED();
                int i3 = this.f16059b;
                if (i3 == 0) {
                    AbstractC2425a.m6890b(obj);
                    xq2 xq2Var3 = new xq2(new LinkedHashMap(((xq2) this.f16060c).m11367a()), false);
                    this.f16060c = xq2Var3;
                    this.f16059b = 1;
                    return ba1Var.invoke(xq2Var3, this) == coroutine_suspended2 ? coroutine_suspended2 : xq2Var3;
                }
                if (i3 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xq2 xq2Var4 = (xq2) this.f16060c;
                AbstractC2425a.m6890b(obj);
                return xq2Var4;
        }
    }
}
