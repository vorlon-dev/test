package p000;

import java.util.HashSet;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class lp0 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f10122a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lp0(String str) {
        super(1);
        this.f10122a = str;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        ((op1) obj).getClass();
        String str = this.f10122a;
        str.getClass();
        String strConcat = "InAppMessagesManager.onTriggerCompleted: called with triggerId: ".concat(str);
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, strConcat, null);
        new HashSet().add(str);
        return Unit.INSTANCE;
    }
}
