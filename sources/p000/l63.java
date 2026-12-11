package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class l63 extends z80 {

    /* JADX INFO: renamed from: a */
    public z53 f9692a;

    /* JADX INFO: renamed from: b */
    public bm3 f9693b;

    /* JADX INFO: renamed from: c */
    public bm3 f9694c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f9695d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ z53 f9696e;

    /* JADX INFO: renamed from: f */
    public int f9697f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l63(z53 z53Var, Continuation<? super l63> continuation) {
        super(continuation);
        this.f9696e = z53Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f9695d = obj;
        this.f9697f |= Integer.MIN_VALUE;
        z53.C3075a c3075a = z53.Companion;
        return this.f9696e.m11893k(this);
    }
}
