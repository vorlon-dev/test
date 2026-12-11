package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class j63 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ z53 f8215a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j63(z53 z53Var) {
        super(1);
        this.f8215a = z53Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        z53 z53Var = this.f8215a;
        z53Var.getClass();
        xd4.m11264f(true, new h63(z53Var, zBooleanValue, null));
        return Unit.INSTANCE;
    }
}
