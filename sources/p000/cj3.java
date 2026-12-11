package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class cj3 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f2300a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ zi3 f2301b;

    /* JADX INFO: renamed from: c */
    public int f2302c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj3(zi3 zi3Var, Continuation<? super cj3> continuation) {
        super(continuation);
        this.f2301b = zi3Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f2300a = obj;
        this.f2302c |= Integer.MIN_VALUE;
        return this.f2301b.mo7246b(this);
    }
}
