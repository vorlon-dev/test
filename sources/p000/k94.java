package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class k94 extends z80 {

    /* JADX INFO: renamed from: a */
    public h94 f9035a;

    /* JADX INFO: renamed from: b */
    public tl0 f9036b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f9037c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ h94 f9038d;

    /* JADX INFO: renamed from: e */
    public int f9039e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k94(h94 h94Var, Continuation<? super k94> continuation) {
        super(continuation);
        this.f9038d = h94Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f9037c = obj;
        this.f9039e |= Integer.MIN_VALUE;
        h94.C1514a c1514a = h94.Companion;
        return this.f9038d.m4450e(null, this);
    }
}
