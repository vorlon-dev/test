package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ql3 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f14235a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ rl3 f14236b;

    /* JADX INFO: renamed from: c */
    public int f14237c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql3(rl3 rl3Var, Continuation<? super ql3> continuation) {
        super(continuation);
        this.f14236b = rl3Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f14235a = obj;
        this.f14237c |= Integer.MIN_VALUE;
        return this.f14236b.m9564a(null, null, null, this);
    }
}
