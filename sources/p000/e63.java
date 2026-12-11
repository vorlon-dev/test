package p000;

import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class e63 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ z53 f4117a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ v53 f4118b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ pt4 f4119c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f4120d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e63(z53 z53Var, v53 v53Var, pt4 pt4Var, boolean z, Continuation<? super e63> continuation) {
        super(2, continuation);
        this.f4117a = z53Var;
        this.f4118b = v53Var;
        this.f4119c = pt4Var;
        this.f4120d = z;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new e63(this.f4117a, this.f4118b, this.f4119c, this.f4120d, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((e63) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws Exception {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        z53 z53Var = this.f4117a;
        z53Var.m11891i(new z53.C3077c(this.f4118b, this.f4119c, z53Var.f20326E, 0, 8, null), this.f4120d, true, null);
        return Unit.INSTANCE;
    }
}
