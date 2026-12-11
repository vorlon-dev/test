package p000;

import java.util.HashMap;
import kotlin.Unit;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class x84 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ hp1 f18793a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x84(hp1 hp1Var) {
        super(1);
        this.f18793a = hp1Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        qo1 qo1Var = (qo1) obj;
        qo1Var.getClass();
        dj3 dj3Var = (dj3) this.f18793a;
        fj3 fj3Var = dj3Var.f3741c;
        String strM6356a = dj3Var.m6356a();
        b94 b94Var = dj3Var.f8260a;
        fj3 fj3Var2 = new fj3(strM6356a, b94Var.getAddress(), b94Var.getOptedIn() && b94Var.getStatus() != o94.NO_PERMISSION && b94Var.getRemoteDisabledReason() == 0);
        dj3Var.f3741c = fj3Var2;
        ej3 ej3Var = new ej3(fj3Var, fj3Var2);
        h53 h53Var = (h53) qo1Var;
        try {
            HashMap map = new HashMap();
            map.put("current", i53.m4821h(ej3Var.f4438b));
            map.put("previous", i53.m4821h(ej3Var.f4437a));
            h53Var.m9740c("OneSignal#onPushSubscriptionChange", map);
        } catch (JSONException e) {
            e.getStackTrace();
            String str = "Encountered an error attempting to convert PushSubscriptionChangedState object to hash map:" + e.toString();
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, str, null);
        }
        return Unit.INSTANCE;
    }
}
