package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class b12 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f1247a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ xe3 f1248b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Long f1249c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b12(xe3 xe3Var, Long l, Continuation continuation) {
        super(2, continuation);
        this.f1248b = xe3Var;
        this.f1249c = l;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        b12 b12Var = new b12(this.f1248b, this.f1249c, continuation);
        b12Var.f1247a = obj;
        return b12Var;
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((b12) create((xq2) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        ((xq2) this.f1247a).m11371e(this.f1248b, this.f1249c);
        return Unit.INSTANCE;
    }
}
