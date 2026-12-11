package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ez2 extends z80 {

    /* JADX INFO: renamed from: a */
    public yl3 f4695a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f4696b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ yy2 f4697c;

    /* JADX INFO: renamed from: d */
    public int f4698d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez2(yy2 yy2Var, Continuation<? super ez2> continuation) {
        super(continuation);
        this.f4697c = yy2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f4696b = obj;
        this.f4698d |= Integer.MIN_VALUE;
        return this.f4697c.m11808b(null, this);
    }
}
