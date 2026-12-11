package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class hz2 extends z80 {

    /* JADX INFO: renamed from: a */
    public bm3 f6871a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f6872b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ yy2 f6873c;

    /* JADX INFO: renamed from: d */
    public int f6874d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz2(yy2 yy2Var, Continuation<? super hz2> continuation) {
        super(continuation);
        this.f6873c = yy2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f6872b = obj;
        this.f6874d |= Integer.MIN_VALUE;
        return this.f6873c.m11809c(null, false, this);
    }
}
