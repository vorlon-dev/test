package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xz2 extends z80 {

    /* JADX INFO: renamed from: a */
    public yl3 f19289a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f19290b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ yy2 f19291c;

    /* JADX INFO: renamed from: d */
    public int f19292d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xz2(yy2 yy2Var, Continuation<? super xz2> continuation) {
        super(continuation);
        this.f19291c = yy2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f19290b = obj;
        this.f19292d |= Integer.MIN_VALUE;
        yy2.C3066a c3066a = yy2.Companion;
        return this.f19291c.m11814h(0, false, this);
    }
}
