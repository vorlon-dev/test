package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qu2 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f14405a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ru2 f14406b;

    /* JADX INFO: renamed from: c */
    public int f14407c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu2(ru2 ru2Var, Continuation<? super qu2> continuation) {
        super(continuation);
        this.f14406b = ru2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f14405a = obj;
        this.f14407c |= Integer.MIN_VALUE;
        return this.f14406b.m9659b(null, null, null, null, this);
    }
}
