package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ja2 extends z80 {

    /* JADX INFO: renamed from: a */
    public yl3 f8297a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f8298b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ na2 f8299c;

    /* JADX INFO: renamed from: d */
    public int f8300d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja2(na2 na2Var, Continuation<? super ja2> continuation) {
        super(continuation);
        this.f8299c = na2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f8298b = obj;
        this.f8300d |= Integer.MIN_VALUE;
        return this.f8299c.mo1573a(this);
    }
}
