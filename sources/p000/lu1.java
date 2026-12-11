package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class lu1 extends z80 {

    /* JADX INFO: renamed from: a */
    public uu1 f10184a;

    /* JADX INFO: renamed from: b */
    public String f10185b;

    /* JADX INFO: renamed from: c */
    public boolean f10186c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f10187d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ uu1 f10188e;

    /* JADX INFO: renamed from: f */
    public int f10189f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu1(uu1 uu1Var, Continuation<? super lu1> continuation) {
        super(continuation);
        this.f10188e = uu1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f10187d = obj;
        this.f10189f |= Integer.MIN_VALUE;
        return this.f10188e.m10449D(null, null, null, null, this);
    }
}
