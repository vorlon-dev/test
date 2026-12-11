package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class c63 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ z53 f2065a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ v53 f2066b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f2067c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c63(z53 z53Var, v53 v53Var, boolean z, Continuation<? super c63> continuation) {
        super(2, continuation);
        this.f2065a = z53Var;
        this.f2066b = v53Var;
        this.f2067c = z;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new c63(this.f2065a, this.f2066b, this.f2067c, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((c63) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws Exception {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        z53 z53Var = this.f2065a;
        z53Var.m11891i(new z53.C3077c(this.f2066b, null, z53Var.f20326E, 0, 10, null), this.f2067c, true, null);
        return Unit.INSTANCE;
    }
}
