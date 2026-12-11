package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class d63 extends z80 {

    /* JADX INFO: renamed from: a */
    public be2 f3468a;

    /* JADX INFO: renamed from: b */
    public long f3469b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f3470c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ z53 f3471d;

    /* JADX INFO: renamed from: e */
    public int f3472e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d63(z53 z53Var, Continuation<? super d63> continuation) {
        super(continuation);
        this.f3471d = z53Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f3470c = obj;
        this.f3472e |= Integer.MIN_VALUE;
        return this.f3471d.m11887e(null, this);
    }
}
