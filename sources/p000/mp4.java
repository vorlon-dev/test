package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mp4 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f10728a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ pp4 f10729b;

    /* JADX INFO: renamed from: c */
    public int f10730c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp4(pp4 pp4Var, Continuation<? super mp4> continuation) {
        super(continuation);
        this.f10729b = pp4Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f10728a = obj;
        this.f10730c |= Integer.MIN_VALUE;
        return this.f10729b.m8922a(null, null, null, null, null, this);
    }
}
