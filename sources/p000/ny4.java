package p000;

import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ny4 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f11464a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ty4 f11465b;

    /* JADX INFO: renamed from: c */
    public int f11466c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny4(ty4 ty4Var, z80 z80Var) {
        super(z80Var);
        this.f11465b = ty4Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f11464a = obj;
        this.f11466c |= Integer.MIN_VALUE;
        Object objM10204e = this.f11465b.m10204e(null, null, null, this);
        return objM10204e == vz1.getCOROUTINE_SUSPENDED() ? objM10204e : Result.m12272boximpl(objM10204e);
    }
}
