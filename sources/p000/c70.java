package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class c70 extends z80 {

    /* JADX INFO: renamed from: a */
    public d70 f2076a;

    /* JADX INFO: renamed from: b */
    public String f2077b;

    /* JADX INFO: renamed from: c */
    public bq1 f2078c;

    /* JADX INFO: renamed from: d */
    public yr3 f2079d;

    /* JADX INFO: renamed from: e */
    public fr2 f2080e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f2081f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ d70 f2082v;

    /* JADX INFO: renamed from: w */
    public int f2083w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c70(d70 d70Var, Continuation<? super c70> continuation) {
        super(continuation);
        this.f2082v = d70Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f2081f = obj;
        this.f2083w |= Integer.MIN_VALUE;
        return this.f2082v.m2915d(null, null, null, this);
    }
}
