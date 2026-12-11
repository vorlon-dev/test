package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jq1 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f8618a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ kq1 f8619b;

    /* JADX INFO: renamed from: c */
    public int f8620c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jq1(kq1 kq1Var, Continuation<? super jq1> continuation) {
        super(continuation);
        this.f8619b = kq1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f8618a = obj;
        this.f8620c |= Integer.MIN_VALUE;
        return this.f8619b.m6902b(null, null, null, null, null, this);
    }
}
