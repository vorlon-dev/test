package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class b70 extends z80 {

    /* JADX INFO: renamed from: a */
    public d70 f1361a;

    /* JADX INFO: renamed from: b */
    public aq1 f1362b;

    /* JADX INFO: renamed from: c */
    public fr2 f1363c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f1364d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ d70 f1365e;

    /* JADX INFO: renamed from: f */
    public int f1366f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b70(d70 d70Var, Continuation<? super b70> continuation) {
        super(continuation);
        this.f1365e = d70Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f1364d = obj;
        this.f1366f |= Integer.MIN_VALUE;
        return this.f1365e.m2913b(null, this);
    }
}
