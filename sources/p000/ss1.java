package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ss1 extends z80 {

    /* JADX INFO: renamed from: a */
    public rs1 f15671a;

    /* JADX INFO: renamed from: b */
    public at1 f15672b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f15673c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ rs1 f15674d;

    /* JADX INFO: renamed from: e */
    public int f15675e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ss1(rs1 rs1Var, Continuation<? super ss1> continuation) {
        super(continuation);
        this.f15674d = rs1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f15673c = obj;
        this.f15675e |= Integer.MIN_VALUE;
        return this.f15674d.m9644b(null, this);
    }
}
