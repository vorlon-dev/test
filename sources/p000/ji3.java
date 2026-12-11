package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ji3 extends z80 {

    /* JADX INFO: renamed from: a */
    public bm3 f8489a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f8490b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ li3 f8491c;

    /* JADX INFO: renamed from: d */
    public int f8492d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji3(li3 li3Var, Continuation<? super ji3> continuation) {
        super(continuation);
        this.f8491c = li3Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f8490b = obj;
        this.f8492d |= Integer.MIN_VALUE;
        return this.f8491c.mo7246b(this);
    }
}
