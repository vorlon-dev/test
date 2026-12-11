package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class fw2 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ lw2 f5427a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ xy2 f5428b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ yl3 f5429c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ou2 f5430d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw2(lw2 lw2Var, xy2 xy2Var, yl3 yl3Var, ou2 ou2Var, Continuation<? super fw2> continuation) {
        super(1, continuation);
        this.f5427a = lw2Var;
        this.f5428b = xy2Var;
        this.f5429c = yl3Var;
        this.f5430d = ou2Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new fw2(this.f5427a, this.f5428b, this.f5429c, this.f5430d, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((fw2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        bx2 bx2Var = (bx2) this.f5427a.f10227f;
        xy2 xy2Var = this.f5428b;
        xy2Var.getClass();
        C1497gv c1497gv = bx2Var.f1832k;
        new jx2(xy2Var);
        c1497gv.getClass();
        if (c1497gv.f6176a == null) {
            return Unit.INSTANCE;
        }
        xh2.m11303i();
        return null;
    }
}
