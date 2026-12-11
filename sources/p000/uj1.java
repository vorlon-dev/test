package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class uj1 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ at1 f17040a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj1(at1 at1Var) {
        super(1);
        this.f17040a = at1Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        nl1 nl1Var = (nl1) obj;
        nl1Var.getClass();
        at1 at1Var = this.f17040a;
        at1Var.getClass();
        qt0 qt0Var = ((uu1) nl1Var).f17220K;
        if (h10.m4393w0(qt0Var.f14378a)) {
            qt0Var.m9399b(new ev1(at1Var));
        } else {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.VERBOSE, "InAppMessagesManager.onMessageWillDismiss: inAppMessageLifecycleHandler is null", null);
        }
        return Unit.INSTANCE;
    }
}
