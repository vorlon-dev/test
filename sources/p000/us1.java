package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class us1 extends z80 {

    /* JADX INFO: renamed from: a */
    public rs1 f17156a;

    /* JADX INFO: renamed from: b */
    public ju4 f17157b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f17158c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ rs1 f17159d;

    /* JADX INFO: renamed from: e */
    public int f17160e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public us1(rs1 rs1Var, Continuation<? super us1> continuation) {
        super(continuation);
        this.f17159d = rs1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f17158c = obj;
        this.f17160e |= Integer.MIN_VALUE;
        rs1.C2758a c2758a = rs1.Companion;
        return this.f17159d.m9646d(null, null, null, this);
    }
}
