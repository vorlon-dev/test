package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class cc2 extends z80 {

    /* JADX INFO: renamed from: a */
    public dc2 f2168a;

    /* JADX INFO: renamed from: b */
    public c93[] f2169b;

    /* JADX INFO: renamed from: c */
    public c93[] f2170c;

    /* JADX INFO: renamed from: d */
    public String f2171d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f2172e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ dc2 f2173f;

    /* JADX INFO: renamed from: v */
    public int f2174v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc2(dc2 dc2Var, Continuation<? super cc2> continuation) {
        super(continuation);
        this.f2173f = dc2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f2172e = obj;
        this.f2174v |= Integer.MIN_VALUE;
        return this.f2173f.m3038a(this);
    }
}
