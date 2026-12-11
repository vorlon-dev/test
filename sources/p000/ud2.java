package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ud2 extends o52 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f16912a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud2(String str) {
        super(2);
        this.f16912a = str;
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        lq1 lq1Var = (lq1) obj;
        lq1Var.getClass();
        ((wg3) obj2).getClass();
        fm2.m3678D(lq1Var, "external_id", this.f16912a, null, 12);
        return Unit.INSTANCE;
    }
}
