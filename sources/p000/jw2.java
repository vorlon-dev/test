package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jw2 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f8753a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ lw2 f8754b;

    /* JADX INFO: renamed from: c */
    public int f8755c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jw2(lw2 lw2Var, Continuation<? super jw2> continuation) {
        super(continuation);
        this.f8754b = lw2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f8753a = obj;
        this.f8755c |= Integer.MIN_VALUE;
        return this.f8754b.m7315f(null, false, this);
    }
}
