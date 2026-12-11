package p000;

import android.content.Context;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class k43 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ f43 f8940a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f8941b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f8942c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k43(f43 f43Var, Context context, String str, Continuation<? super k43> continuation) {
        super(2, continuation);
        this.f8940a = f43Var;
        this.f8941b = context;
        this.f8942c = str;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new k43(this.f8940a, this.f8941b, this.f8942c, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((k43) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        a64.f110a.getClass();
        a64.f120k.compareAndSet(-1L, a64.m180d());
        return Boolean.valueOf(f43.m3526b(this.f8940a, this.f8941b, this.f8942c));
    }
}
