package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ax0 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f1174a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ bx0 f1175b;

    /* JADX INFO: renamed from: c */
    public int f1176c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax0(bx0 bx0Var, Continuation<? super ax0> continuation) {
        super(continuation);
        this.f1175b = bx0Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f1174a = obj;
        this.f1176c |= Integer.MIN_VALUE;
        return this.f1175b.m1670a(null, this);
    }
}
