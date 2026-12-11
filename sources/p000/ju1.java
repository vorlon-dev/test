package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ju1 extends z80 {

    /* JADX INFO: renamed from: a */
    public uu1 f8708a;

    /* JADX INFO: renamed from: b */
    public bm3 f8709b;

    /* JADX INFO: renamed from: c */
    public fr2 f8710c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f8711d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ uu1 f8712e;

    /* JADX INFO: renamed from: f */
    public int f8713f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ju1(uu1 uu1Var, Continuation<? super ju1> continuation) {
        super(continuation);
        this.f8712e = uu1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f8711d = obj;
        this.f8713f |= Integer.MIN_VALUE;
        return this.f8712e.m10447B(this);
    }
}
