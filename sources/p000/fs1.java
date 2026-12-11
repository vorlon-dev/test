package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class fs1 extends z80 {

    /* JADX INFO: renamed from: a */
    public qs1 f5358a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f5359b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ qs1 f5360c;

    /* JADX INFO: renamed from: d */
    public int f5361d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs1(qs1 qs1Var, Continuation<? super fs1> continuation) {
        super(continuation);
        this.f5360c = qs1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f5359b = obj;
        this.f5361d |= Integer.MIN_VALUE;
        return this.f5360c.m9351b(null, null, null, this);
    }
}
