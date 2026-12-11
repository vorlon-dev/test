package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yi1 extends z80 {

    /* JADX INFO: renamed from: a */
    public bm3 f19700a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f19701b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ vi1 f19702c;

    /* JADX INFO: renamed from: d */
    public int f19703d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi1(vi1 vi1Var, Continuation<? super yi1> continuation) {
        super(continuation);
        this.f19702c = vi1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f19701b = obj;
        this.f19703d |= Integer.MIN_VALUE;
        return vi1.m10686b(this.f19702c, null, null, null, 0, null, this);
    }
}
