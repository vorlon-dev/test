package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class su1 extends z80 {

    /* JADX INFO: renamed from: a */
    public uu1 f15700a;

    /* JADX INFO: renamed from: b */
    public String f15701b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f15702c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ uu1 f15703d;

    /* JADX INFO: renamed from: e */
    public int f15704e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su1(uu1 uu1Var, Continuation<? super su1> continuation) {
        super(continuation);
        this.f15703d = uu1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f15702c = obj;
        this.f15704e |= Integer.MIN_VALUE;
        return uu1.m10440A(this.f15703d, null, null, this);
    }
}
