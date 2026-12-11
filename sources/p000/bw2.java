package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class bw2 extends z80 {

    /* JADX INFO: renamed from: a */
    public lw2 f1802a;

    /* JADX INFO: renamed from: b */
    public yv2 f1803b;

    /* JADX INFO: renamed from: c */
    public boolean f1804c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f1805d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ lw2 f1806e;

    /* JADX INFO: renamed from: f */
    public int f1807f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bw2(lw2 lw2Var, Continuation<? super bw2> continuation) {
        super(continuation);
        this.f1806e = lw2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f1805d = obj;
        this.f1807f |= Integer.MIN_VALUE;
        return this.f1806e.m7311b(null, false, false, this);
    }
}
