package p000;

import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ly4 extends z80 {

    /* JADX INFO: renamed from: a */
    public String f10270a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f10271b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ty4 f10272c;

    /* JADX INFO: renamed from: d */
    public int f10273d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly4(ty4 ty4Var, z80 z80Var) {
        super(z80Var);
        this.f10272c = ty4Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f10271b = obj;
        this.f10273d |= Integer.MIN_VALUE;
        Object objM10202a = this.f10272c.m10202a(null, this);
        return objM10202a == vz1.getCOROUTINE_SUSPENDED() ? objM10202a : Result.m12272boximpl(objM10202a);
    }
}
