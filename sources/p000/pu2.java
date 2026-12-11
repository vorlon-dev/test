package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pu2 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f13690a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ru2 f13691b;

    /* JADX INFO: renamed from: c */
    public int f13692c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu2(ru2 ru2Var, Continuation<? super pu2> continuation) {
        super(continuation);
        this.f13691b = ru2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f13690a = obj;
        this.f13692c |= Integer.MIN_VALUE;
        return this.f13691b.m9658a(null, null, null, null, this);
    }
}
