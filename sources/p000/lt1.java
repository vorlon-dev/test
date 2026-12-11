package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class lt1 extends z80 {

    /* JADX INFO: renamed from: a */
    public mt1 f10164a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f10165b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ mt1 f10166c;

    /* JADX INFO: renamed from: d */
    public int f10167d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt1(mt1 mt1Var, Continuation<? super lt1> continuation) {
        super(continuation);
        this.f10166c = mt1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f10165b = obj;
        this.f10167d |= Integer.MIN_VALUE;
        return this.f10166c.m7558b(null, this);
    }
}
