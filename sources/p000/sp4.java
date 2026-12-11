package p000;

import kotlin.Unit;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sp4 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ xp4 f15629a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sp4(xp4 xp4Var) {
        super(1);
        this.f15629a = xp4Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        zp1 zp1Var = (zp1) obj;
        zp1Var.getClass();
        try {
            ((m53) zp1Var).m9740c("OneSignal#onUserStateChange", i53.m4820g(new qp4(this.f15629a)));
        } catch (JSONException e) {
            e.getStackTrace();
            String str = "Encountered an error attempting to convert UserChangedState object to hash map:" + e.toString();
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, str, null);
        }
        return Unit.INSTANCE;
    }
}
