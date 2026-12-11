package p000;

import java.util.LinkedHashSet;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class tj1 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ at1 f16143a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj1(at1 at1Var) {
        super(1);
        this.f16143a = at1Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        nl1 nl1Var = (nl1) obj;
        nl1Var.getClass();
        uu1 uu1Var = (uu1) nl1Var;
        LinkedHashSet linkedHashSet = uu1Var.f17224O;
        at1 at1Var = this.f16143a;
        at1Var.getClass();
        String str = at1Var.f1080a;
        qt0 qt0Var = uu1Var.f17220K;
        if (h10.m4393w0(qt0Var.f14378a)) {
            qt0Var.m9399b(new cv1(at1Var));
        } else {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.VERBOSE, "InAppMessagesManager.onMessageWasDisplayed: inAppMessageLifecycleHandler is null", null);
        }
        if (!at1Var.f1090k && !linkedHashSet.contains(str)) {
            linkedHashSet.add(str);
            ys1 ys1Var = ys1.f19985a;
            zl1 zl1Var = uu1Var.f17215F;
            ys1Var.getClass();
            String strM11739a = ys1.m11739a(at1Var, zl1Var);
            if (strM11739a != null) {
                xd4.m11264f(true, new dv1(uu1Var, strM11739a, at1Var, null));
            }
        }
        return Unit.INSTANCE;
    }
}
