package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class hj3 extends z80 {

    /* JADX INFO: renamed from: a */
    public ij3 f6642a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f6643b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ij3 f6644c;

    /* JADX INFO: renamed from: d */
    public int f6645d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hj3(ij3 ij3Var, Continuation<? super hj3> continuation) {
        super(continuation);
        this.f6644c = ij3Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f6643b = obj;
        this.f6645d |= Integer.MIN_VALUE;
        return this.f6644c.m4948a(this);
    }
}
