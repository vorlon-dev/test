package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zv1 extends z80 {

    /* JADX INFO: renamed from: a */
    public Object f20769a;

    /* JADX INFO: renamed from: b */
    public Object f20770b;

    /* JADX INFO: renamed from: c */
    public Object f20771c;

    /* JADX INFO: renamed from: d */
    public fr2 f20772d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f20773e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ bw1 f20774f;

    /* JADX INFO: renamed from: v */
    public int f20775v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv1(bw1 bw1Var, Continuation<? super zv1> continuation) {
        super(continuation);
        this.f20774f = bw1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f20773e = obj;
        this.f20775v |= Integer.MIN_VALUE;
        return this.f20774f.m1664a(null, null, this);
    }
}
