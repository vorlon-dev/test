package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yz2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yl3 f20158a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ yy2 f20159b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f20160c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f20161d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz2(yl3 yl3Var, yy2 yy2Var, int i, boolean z, Continuation<? super yz2> continuation) {
        super(2, continuation);
        this.f20158a = yl3Var;
        this.f20159b = yy2Var;
        this.f20160c = i;
        this.f20161d = z;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new yz2(this.f20158a, this.f20159b, this.f20160c, this.f20161d, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((yz2) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        this.f20158a.f19827a = yy2.m11807a(this.f20159b, this.f20160c, this.f20161d);
        return Unit.INSTANCE;
    }
}
