package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class uu4 extends z80 {

    /* JADX INFO: renamed from: a */
    public Object f17255a;

    /* JADX INFO: renamed from: b */
    public Object f17256b;

    /* JADX INFO: renamed from: c */
    public Object f17257c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f17258d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ju4 f17259e;

    /* JADX INFO: renamed from: f */
    public int f17260f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uu4(ju4 ju4Var, Continuation<? super uu4> continuation) {
        super(continuation);
        this.f17259e = ju4Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f17258d = obj;
        this.f17260f |= Integer.MIN_VALUE;
        ju4.C2384a c2384a = ju4.Companion;
        return this.f17259e.m6598j(null, this);
    }
}
