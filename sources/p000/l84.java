package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class l84 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f9734a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ p84 f9735b;

    /* JADX INFO: renamed from: c */
    public int f9736c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l84(p84 p84Var, Continuation<? super l84> continuation) {
        super(continuation);
        this.f9735b = p84Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f9734a = obj;
        this.f9736c |= Integer.MIN_VALUE;
        return this.f9735b.m8799b(null, null, null, this);
    }
}
