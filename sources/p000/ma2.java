package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ma2 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f10431a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ na2 f10432b;

    /* JADX INFO: renamed from: c */
    public int f10433c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma2(na2 na2Var, Continuation<? super ma2> continuation) {
        super(continuation);
        this.f10432b = na2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f10431a = obj;
        this.f10433c |= Integer.MIN_VALUE;
        return na2.m7708d(this.f10432b, this);
    }
}
