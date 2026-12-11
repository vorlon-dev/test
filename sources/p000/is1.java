package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class is1 extends z80 {

    /* JADX INFO: renamed from: a */
    public qs1 f7505a;

    /* JADX INFO: renamed from: b */
    public String f7506b;

    /* JADX INFO: renamed from: c */
    public String f7507c;

    /* JADX INFO: renamed from: d */
    public yr3 f7508d;

    /* JADX INFO: renamed from: e */
    public nu1 f7509e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f7510f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ qs1 f7511v;

    /* JADX INFO: renamed from: w */
    public int f7512w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public is1(qs1 qs1Var, Continuation<? super is1> continuation) {
        super(continuation);
        this.f7511v = qs1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f7510f = obj;
        this.f7512w |= Integer.MIN_VALUE;
        return this.f7511v.m9355f(null, null, null, null, this);
    }
}
