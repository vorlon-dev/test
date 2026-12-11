package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: ww */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2977ww implements y21 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ bm3 f18572a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ qa0 f18573b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3018xw f18574c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ y21 f18575d;

    public C2977ww(bm3 bm3Var, qa0 qa0Var, C3018xw c3018xw, y21 y21Var) {
        this.f18572a = bm3Var;
        this.f18573b = qa0Var;
        this.f18574c = c3018xw;
        this.f18575d = y21Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.y21
    public final Object emit(Object obj, Continuation continuation) {
        C2934vw c2934vw;
        if (continuation instanceof C2934vw) {
            c2934vw = (C2934vw) continuation;
            int i = c2934vw.f17902d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2934vw.f17902d = i - Integer.MIN_VALUE;
            } else {
                c2934vw = new C2934vw(this, continuation);
            }
        } else {
            c2934vw = new C2934vw(this, continuation);
        }
        Object obj2 = c2934vw.f17900b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c2934vw.f17902d;
        bm3 bm3Var = this.f18572a;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj2);
            f12 f12Var = (f12) bm3Var.f1638a;
            if (f12Var != null) {
                f12Var.cancel(new C2633oy("Child of the scoped flow was cancelled"));
                c2934vw.f17899a = obj;
                c2934vw.f17902d = 1;
                if (f12Var.join(c2934vw) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = c2934vw.f17899a;
            AbstractC2425a.m6890b(obj2);
        }
        bm3Var.f1638a = ym4.m11704s(this.f18573b, null, new C2893uw(this.f18574c, this.f18575d, obj, null), 1);
        return Unit.INSTANCE;
    }
}
