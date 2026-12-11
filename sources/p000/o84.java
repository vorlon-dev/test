package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class o84 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f11664a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ p84 f11665b;

    /* JADX INFO: renamed from: c */
    public int f11666c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o84(p84 p84Var, Continuation<? super o84> continuation) {
        super(continuation);
        this.f11665b = p84Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f11664a = obj;
        this.f11666c |= Integer.MIN_VALUE;
        return this.f11665b.m8802e(null, null, null, null, this);
    }
}
