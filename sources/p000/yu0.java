package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yu0 extends z80 {

    /* JADX INFO: renamed from: a */
    public wu0 f20013a;

    /* JADX INFO: renamed from: b */
    public lk0 f20014b;

    /* JADX INFO: renamed from: c */
    public n91 f20015c;

    /* JADX INFO: renamed from: d */
    public int f20016d;

    /* JADX INFO: renamed from: e */
    public long f20017e;

    /* JADX INFO: renamed from: f */
    public long f20018f;

    /* JADX INFO: renamed from: v */
    public /* synthetic */ Object f20019v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ wu0 f20020w;

    /* JADX INFO: renamed from: x */
    public int f20021x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yu0(wu0 wu0Var, Continuation<? super yu0> continuation) {
        super(continuation);
        this.f20020w = wu0Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f20019v = obj;
        this.f20021x |= Integer.MIN_VALUE;
        return this.f20020w.m11093a(null, null, this);
    }
}
