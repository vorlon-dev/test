package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class fx2 extends z80 {

    /* JADX INFO: renamed from: a */
    public yl3 f5440a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f5441b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ bx2 f5442c;

    /* JADX INFO: renamed from: d */
    public int f5443d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx2(bx2 bx2Var, Continuation<? super fx2> continuation) {
        super(continuation);
        this.f5442c = bx2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f5441b = obj;
        this.f5443d |= Integer.MIN_VALUE;
        return this.f5442c.m1673c(null, this);
    }
}
