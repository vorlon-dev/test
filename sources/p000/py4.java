package p000;

import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class py4 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f13764a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ty4 f13765b;

    /* JADX INFO: renamed from: c */
    public int f13766c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py4(ty4 ty4Var, z80 z80Var) {
        super(z80Var);
        this.f13765b = ty4Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f13764a = obj;
        this.f13766c |= Integer.MIN_VALUE;
        Object objM10206g = this.f13765b.m10206g(null, this);
        return objM10206g == vz1.getCOROUTINE_SUSPENDED() ? objM10206g : Result.m12272boximpl(objM10206g);
    }
}
