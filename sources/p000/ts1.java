package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ts1 extends z80 {

    /* JADX INFO: renamed from: a */
    public rs1 f16475a;

    /* JADX INFO: renamed from: b */
    public at1 f16476b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f16477c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ rs1 f16478d;

    /* JADX INFO: renamed from: e */
    public int f16479e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts1(rs1 rs1Var, Continuation<? super ts1> continuation) {
        super(continuation);
        this.f16478d = rs1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f16477c = obj;
        this.f16479e |= Integer.MIN_VALUE;
        return this.f16478d.m9645c(null, this);
    }
}
