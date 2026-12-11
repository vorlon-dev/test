package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class op4 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f12827a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ pp4 f12828b;

    /* JADX INFO: renamed from: c */
    public int f12829c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public op4(pp4 pp4Var, Continuation<? super op4> continuation) {
        super(continuation);
        this.f12828b = pp4Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f12827a = obj;
        this.f12829c |= Integer.MIN_VALUE;
        return this.f12828b.m8924c(null, null, null, null, false, null, null, this);
    }
}
