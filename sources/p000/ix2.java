package p000;

import java.util.HashMap;
import kotlin.Unit;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ix2 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ wn1 f7585a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ix2(wn1 wn1Var) {
        super(1);
        this.f7585a = wn1Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        en1 en1Var = (en1) obj;
        en1Var.getClass();
        d53 d53Var = (d53) en1Var;
        wn1 wn1Var = this.f7585a;
        d53Var.f3448e.put(((n03) wn1Var).f10910a.f12921d, wn1Var);
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "NotificationWillDisplayEvent.preventDefault(false)", null);
        ((n03) wn1Var).f10911b = true;
        try {
            HashMap map = new HashMap();
            map.put("notification", i53.m4819f(((n03) wn1Var).f10910a));
            d53Var.m9740c("OneSignal#onWillDisplayNotification", map);
        } catch (JSONException e) {
            e.getStackTrace();
            qd2.m9188c(gc2.ERROR, "Encountered an error attempting to convert INotificationWillDisplayEvent object to hash map:" + e.toString(), null);
        }
        return Unit.INSTANCE;
    }
}
