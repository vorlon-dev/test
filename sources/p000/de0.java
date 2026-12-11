package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class de0 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f3605a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ be0 f3606b;

    /* JADX INFO: renamed from: c */
    public int f3607c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de0(be0 be0Var, Continuation<? super de0> continuation) {
        super(continuation);
        this.f3606b = be0Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f3605a = obj;
        this.f3607c |= Integer.MIN_VALUE;
        return this.f3606b.mo1429a(null, this);
    }
}
