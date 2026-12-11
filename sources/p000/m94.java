package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class m94 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f10422a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ h94 f10423b;

    /* JADX INFO: renamed from: c */
    public int f10424c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m94(h94 h94Var, Continuation<? super m94> continuation) {
        super(continuation);
        this.f10423b = h94Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f10422a = obj;
        this.f10424c |= Integer.MIN_VALUE;
        h94.C1514a c1514a = h94.Companion;
        return this.f10423b.m4451f(null, this);
    }
}
