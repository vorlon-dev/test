package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mp0 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f10727a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp0(String str) {
        super(1);
        this.f10727a = str;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        op1 op1Var = (op1) obj;
        op1Var.getClass();
        uu1 uu1Var = (uu1) op1Var;
        String str = this.f10727a;
        str.getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "InAppMessagesManager.onTriggerConditionChanged()", null);
        uu1Var.m10450E(jd1.m6413S(str), false);
        xd4.m11264f(false, new hv1(uu1Var, null));
        return Unit.INSTANCE;
    }
}
