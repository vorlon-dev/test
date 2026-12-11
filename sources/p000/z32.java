package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class z32 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f20267a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z32(String str) {
        super(1);
        this.f20267a = str;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        yl1 yl1Var = (yl1) obj;
        yl1Var.getClass();
        String str = this.f20267a;
        uu1 uu1Var = (uu1) yl1Var;
        str.getClass();
        String str2 = uu1Var.f17232W;
        yr3 yr3Var = uu1Var.f17233X;
        if (str2 != null && str2.equals(str) && yr3Var != null) {
            uu1Var.f17232W = null;
            uu1Var.f17233X = null;
            String strM7633i = n32.m7633i("InAppMessagesManager: JWT refreshed for ", str, ", retrying IAM fetch");
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.INFO, strM7633i, null);
            xd4.m11264f(true, new xu1(uu1Var, yr3Var, null));
        }
        return Unit.INSTANCE;
    }
}
