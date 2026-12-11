package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class fu1 extends z80 {

    /* JADX INFO: renamed from: a */
    public ut1 f5405a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f5406b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ut1 f5407c;

    /* JADX INFO: renamed from: d */
    public int f5408d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu1(ut1 ut1Var, Continuation<? super fu1> continuation) {
        super(continuation);
        this.f5407c = ut1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f5406b = obj;
        this.f5408d |= Integer.MIN_VALUE;
        ut1.C2886a c2886a = ut1.Companion;
        return this.f5407c.m10438k(null, this);
    }
}
