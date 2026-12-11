package p000;

import android.content.Context;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class i43 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ f43 f6957a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f6958b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f6959c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i43(f43 f43Var, Context context, String str, Continuation<? super i43> continuation) {
        super(1, continuation);
        this.f6957a = f43Var;
        this.f6958b = context;
        this.f6959c = str;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new i43(this.f6957a, this.f6958b, this.f6959c, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((i43) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        a64.f110a.getClass();
        a64.f120k.compareAndSet(-1L, a64.m180d());
        f43.m3526b(this.f6957a, this.f6958b, this.f6959c);
        return Unit.INSTANCE;
    }
}
