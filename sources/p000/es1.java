package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class es1 extends z80 {

    /* JADX INFO: renamed from: a */
    public qs1 f4551a;

    /* JADX INFO: renamed from: b */
    public String f4552b;

    /* JADX INFO: renamed from: c */
    public yr3 f4553c;

    /* JADX INFO: renamed from: d */
    public l91 f4554d;

    /* JADX INFO: renamed from: e */
    public String f4555e;

    /* JADX INFO: renamed from: f */
    public int f4556f;

    /* JADX INFO: renamed from: v */
    public int f4557v;

    /* JADX INFO: renamed from: w */
    public /* synthetic */ Object f4558w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ qs1 f4559x;

    /* JADX INFO: renamed from: y */
    public int f4560y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es1(qs1 qs1Var, Continuation<? super es1> continuation) {
        super(continuation);
        this.f4559x = qs1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f4558w = obj;
        this.f4560y |= Integer.MIN_VALUE;
        return this.f4559x.m9350a(null, null, null, null, this);
    }
}
