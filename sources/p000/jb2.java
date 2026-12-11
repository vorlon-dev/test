package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jb2 extends z80 {

    /* JADX INFO: renamed from: a */
    public Object f8315a;

    /* JADX INFO: renamed from: b */
    public dr2 f8316b;

    /* JADX INFO: renamed from: c */
    public fr2 f8317c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f8318d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ib2 f8319e;

    /* JADX INFO: renamed from: f */
    public int f8320f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb2(ib2 ib2Var, Continuation<? super jb2> continuation) {
        super(continuation);
        this.f8319e = ib2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f8318d = obj;
        this.f8320f |= Integer.MIN_VALUE;
        return this.f8319e.m4895a(this);
    }
}
