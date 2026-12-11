package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class tc2 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f16032a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ oc2 f16033b;

    /* JADX INFO: renamed from: c */
    public int f16034c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc2(oc2 oc2Var, Continuation<? super tc2> continuation) {
        super(continuation);
        this.f16033b = oc2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f16032a = obj;
        this.f16034c |= Integer.MIN_VALUE;
        oc2.C2601a c2601a = oc2.Companion;
        return this.f16033b.m8031e(null, this);
    }
}
