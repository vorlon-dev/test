package p000;

import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sy4 extends z80 {

    /* JADX INFO: renamed from: a */
    public e22 f15759a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f15760b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ty4 f15761c;

    /* JADX INFO: renamed from: d */
    public int f15762d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy4(ty4 ty4Var, z80 z80Var) {
        super(z80Var);
        this.f15761c = ty4Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f15760b = obj;
        this.f15762d |= Integer.MIN_VALUE;
        Object objM10209j = this.f15761c.m10209j(this);
        return objM10209j == vz1.getCOROUTINE_SUSPENDED() ? objM10209j : Result.m12272boximpl(objM10209j);
    }
}
