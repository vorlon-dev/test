package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sa3 extends z80 {

    /* JADX INFO: renamed from: a */
    public ra3 f15299a;

    /* JADX INFO: renamed from: b */
    public String f15300b;

    /* JADX INFO: renamed from: c */
    public String f15301c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f15302d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ra3 f15303e;

    /* JADX INFO: renamed from: f */
    public int f15304f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa3(ra3 ra3Var, Continuation<? super sa3> continuation) {
        super(continuation);
        this.f15303e = ra3Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f15302d = obj;
        this.f15304f |= Integer.MIN_VALUE;
        return this.f15303e.m9487e(null, null, null, this);
    }
}
