package p000;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class c94 extends l34 {

    /* JADX INFO: renamed from: c94$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C0514a extends o52 implements l91 {

        /* JADX INFO: renamed from: a */
        public static final C0514a f2128a = new C0514a();

        public C0514a() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            return new b94();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c94(lo1 lo1Var) {
        super(C0514a.f2128a, "subscriptions", lo1Var);
        lo1Var.getClass();
    }

    @Override // p000.lm2
    /* JADX INFO: renamed from: n */
    public final void mo1877n(String str, ArrayList arrayList) {
        if (!str.equals("HYDRATE")) {
            super.mo1877n(str, arrayList);
            return;
        }
        synchronized (arrayList) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    b94 b94Var = (b94) it.next();
                    if (b94Var.getType() == p94.PUSH) {
                        b94 b94Var2 = (b94) m7276f(b94Var.getId());
                        if (b94Var2 == null) {
                            break;
                        }
                        b94Var.m1349H(b94Var2.getSdk());
                        String deviceOS = b94Var2.getDeviceOS();
                        deviceOS.getClass();
                        fm2.m3679E(b94Var, "deviceOS", deviceOS, 12);
                        String carrier = b94Var2.getCarrier();
                        carrier.getClass();
                        fm2.m3679E(b94Var, "carrier", carrier, 12);
                        String appVersion = b94Var2.getAppVersion();
                        appVersion.getClass();
                        fm2.m3679E(b94Var, "appVersion", appVersion, 12);
                        b94Var.m1350I(b94Var2.getStatus());
                        fm2.m3686w(b94Var, "remoteDisabledReason", b94Var2.getRemoteDisabledReason(), null, 12);
                        break;
                    }
                }
                super.mo1877n(str, arrayList);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.lm2
    /* JADX INFO: renamed from: o */
    public final JSONObject mo1878o(fm2 fm2Var, JSONObject jSONObject) throws JSONException {
        String strOptString = jSONObject.optString("type", "");
        strOptString.getClass();
        if (strOptString.length() != 0 && !strOptString.equals(p94.PUSH.toString())) {
            String strOptString2 = jSONObject.optString("address", "");
            strOptString2.getClass();
            if (strOptString2.length() > 0) {
                u83.f16831a.getClass();
                if (!u83.f16832b.m9609b(strOptString2)) {
                    jSONObject.put("address", u83.m10335a(strOptString2));
                }
            }
        }
        return jSONObject;
    }
}
