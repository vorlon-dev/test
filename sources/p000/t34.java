package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class t34 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ gm2 f15836a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f15837b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t34(gm2 gm2Var, String str) {
        super(1);
        this.f15836a = gm2Var;
        this.f15837b = str;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        ep1 ep1Var = (ep1) obj;
        ep1Var.getClass();
        ep1Var.mo3433b(this.f15836a, this.f15837b);
        return Unit.INSTANCE;
    }
}
