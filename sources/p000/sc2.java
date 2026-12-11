package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sc2 extends z80 {

    /* JADX INFO: renamed from: a */
    public oc2 f15349a;

    /* JADX INFO: renamed from: b */
    public dr2 f15350b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f15351c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ oc2 f15352d;

    /* JADX INFO: renamed from: e */
    public int f15353e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc2(oc2 oc2Var, Continuation<? super sc2> continuation) {
        super(continuation);
        this.f15352d = oc2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f15351c = obj;
        this.f15353e |= Integer.MIN_VALUE;
        oc2.C2601a c2601a = oc2.Companion;
        return this.f15352d.m8030d(this);
    }
}
