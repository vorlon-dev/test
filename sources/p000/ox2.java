package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ox2 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f12993a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ bx2 f12994b;

    /* JADX INFO: renamed from: c */
    public int f12995c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox2(bx2 bx2Var, Continuation<? super ox2> continuation) {
        super(continuation);
        this.f12994b = bx2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f12993a = obj;
        this.f12995c |= Integer.MIN_VALUE;
        return this.f12994b.m1675e(null, null, this);
    }
}
