package p000;

import java.util.HashMap;
import kotlin.Unit;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wu1 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ at1 f18553a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu1(at1 at1Var) {
        super(1);
        this.f18553a = at1Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        rl1 rl1Var = (rl1) obj;
        rl1Var.getClass();
        ft1 ft1Var = new ft1(this.f18553a);
        v43 v43Var = (v43) rl1Var;
        try {
            HashMap map = new HashMap();
            map.put("message", i53.m4815b(ft1Var.f5394a));
            v43Var.m9740c("OneSignal#onDidDismissInAppMessage", map);
        } catch (JSONException e) {
            e.getStackTrace();
            String str = "Encountered an error attempting to convert IInAppMessageDidDismissEvent object to hash map:" + e.toString();
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, str, null);
        }
        return Unit.INSTANCE;
    }
}
