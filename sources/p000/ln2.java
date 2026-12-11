package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ln2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10093a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ on2 f10094b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ln2(on2 on2Var, Continuation continuation, int i) {
        super(2, continuation);
        this.f10093a = i;
        this.f10094b = on2Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        int i = this.f10093a;
        on2 on2Var = this.f10094b;
        switch (i) {
            case 0:
                return new ln2(on2Var, continuation, 0);
            default:
                return new ln2(on2Var, continuation, 1);
        }
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        qa0 qa0Var = (qa0) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f10093a) {
            case 0:
                break;
        }
        return ((ln2) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        int i = this.f10093a;
        on2 on2Var = this.f10094b;
        vz1.getCOROUTINE_SUSPENDED();
        switch (i) {
            case 0:
                AbstractC2425a.m6890b(obj);
                g14 g14Var = (g14) ((h14) on2Var.f12803i.getValue());
                return new Integer(g14Var.f5502b.nativeGetCounterValue(g14Var.f5503c));
            default:
                AbstractC2425a.m6890b(obj);
                g14 g14Var2 = (g14) ((h14) on2Var.f12803i.getValue());
                return new Integer(g14Var2.f5502b.nativeIncrementAndGetCounterValue(g14Var2.f5503c));
        }
    }
}
