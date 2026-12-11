package p000;

import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ry4 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f15080a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ty4 f15081b;

    /* JADX INFO: renamed from: c */
    public int f15082c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ry4(ty4 ty4Var, z80 z80Var) {
        super(z80Var);
        this.f15081b = ty4Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f15080a = obj;
        this.f15082c |= Integer.MIN_VALUE;
        Object objM10208i = this.f15081b.m10208i(null, this);
        return objM10208i == vz1.getCOROUTINE_SUSPENDED() ? objM10208i : Result.m12272boximpl(objM10208i);
    }
}
