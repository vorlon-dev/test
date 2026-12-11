package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ky2 extends z80 {

    /* JADX INFO: renamed from: a */
    public iy2 f9535a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f9536b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ iy2 f9537c;

    /* JADX INFO: renamed from: d */
    public int f9538d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky2(iy2 iy2Var, Continuation<? super ky2> continuation) {
        super(continuation);
        this.f9537c = iy2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f9536b = obj;
        this.f9538d |= Integer.MIN_VALUE;
        return iy2.m5803e(this.f9537c, this);
    }
}
