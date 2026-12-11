package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class js1 extends z80 {

    /* JADX INFO: renamed from: a */
    public qs1 f8663a;

    /* JADX INFO: renamed from: b */
    public yr3 f8664b;

    /* JADX INFO: renamed from: c */
    public l91 f8665c;

    /* JADX INFO: renamed from: d */
    public String f8666d;

    /* JADX INFO: renamed from: e */
    public String f8667e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f8668f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ qs1 f8669v;

    /* JADX INFO: renamed from: w */
    public int f8670w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js1(qs1 qs1Var, Continuation<? super js1> continuation) {
        super(continuation);
        this.f8669v = qs1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f8668f = obj;
        this.f8670w |= Integer.MIN_VALUE;
        return this.f8669v.m9356g(null, null, null, null, null, null, null, this);
    }
}
