package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class np4 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f11295a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ pp4 f11296b;

    /* JADX INFO: renamed from: c */
    public int f11297c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public np4(pp4 pp4Var, Continuation<? super np4> continuation) {
        super(continuation);
        this.f11296b = pp4Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f11295a = obj;
        this.f11297c |= Integer.MIN_VALUE;
        return this.f11296b.m8923b(null, null, null, null, this);
    }
}
