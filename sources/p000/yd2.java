package p000;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yd2 implements bo1 {
    public static final C3043a Companion = new C3043a(null);

    /* JADX INFO: renamed from: a */
    public final ip1 f19599a;

    /* JADX INFO: renamed from: b */
    public final mq1 f19600b;

    /* JADX INFO: renamed from: c */
    public final xg3 f19601c;

    /* JADX INFO: renamed from: d */
    public final rq1 f19602d;

    public yd2(ip1 ip1Var, mq1 mq1Var, xg3 xg3Var, rq1 rq1Var) {
        ip1Var.getClass();
        mq1Var.getClass();
        xg3Var.getClass();
        rq1Var.getClass();
        this.f19599a = ip1Var;
        this.f19600b = mq1Var;
        this.f19601c = xg3Var;
        this.f19602d = rq1Var;
    }

    @Override // p000.bo1
    /* JADX INFO: renamed from: a */
    public final Object mo1429a(List list, Continuation continuation) throws Exception {
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "LoginUserFromSubscriptionOperationExecutor(operation: " + list + ')', null);
        rq1 rq1Var = this.f19602d;
        if (rq1Var.m9629c() && rq1Var.m9628a()) {
            qd2.m9189d("LoginUserFromSubscriptionOperation is not supported when identity verification is enabled. Dropping.");
            return new vt0(wt0.FAIL_NORETRY, null, null, null, null, null, null, 126, null);
        }
        if (((ArrayList) list).size() > 1) {
            qg1.m9213v(list, "Only supports one operation! Attempted operations:\n");
            return null;
        }
        v53 v53Var = (v53) h10.m4361C0(list);
        if (v53Var instanceof xd2) {
            return m11590c((xd2) v53Var, (z80) continuation);
        }
        qg1.m9213v(v53Var, "Unrecognized operation: ");
        return null;
    }

    @Override // p000.bo1
    /* JADX INFO: renamed from: b */
    public final List mo1430b() {
        return jd1.m6413S("login-user-from-subscription");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: c */
    public final Object m11590c(xd2 xd2Var, z80 z80Var) throws JSONException {
        ae2 ae2Var;
        xd2 xd2Var2;
        yd2 yd2Var = this;
        if (z80Var instanceof ae2) {
            ae2Var = (ae2) z80Var;
            int i = ae2Var.f237e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ae2Var.f237e = i - Integer.MIN_VALUE;
            } else {
                ae2Var = new ae2(yd2Var, z80Var);
            }
        } else {
            ae2Var = new ae2(yd2Var, z80Var);
        }
        Object objM8800c = ae2Var.f235c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = ae2Var.f237e;
        String str = null;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(objM8800c);
                ip1 ip1Var = yd2Var.f19599a;
                String appId = xd2Var.getAppId();
                String subscriptionId = xd2Var.getSubscriptionId();
                ae2Var.f233a = yd2Var;
                xd2Var2 = xd2Var;
                ae2Var.f234b = xd2Var2;
                ae2Var.f237e = 1;
                objM8800c = ((p84) ip1Var).m8800c(appId, subscriptionId, ae2Var);
                if (objM8800c == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xd2 xd2Var3 = ae2Var.f234b;
                yd2 yd2Var2 = ae2Var.f233a;
                AbstractC2425a.m6890b(objM8800c);
                xd2Var2 = xd2Var3;
                yd2Var = yd2Var2;
            }
            String str2 = (String) ((Map) objM8800c).get("onesignal_id");
            if (str2 != null) {
                str = str2;
            }
            if (str == null) {
                qd2.m9189d("Subscription " + xd2Var2.getSubscriptionId() + " has no onesignal_id!");
                return new vt0(wt0.FAIL_NORETRY, null, null, null, null, null, null, 126, null);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(xd2Var2.getOnesignalId(), str);
            lq1 lq1Var = (lq1) yd2Var.f19600b.m10556a();
            wg3 wg3Var = (wg3) yd2Var.f19601c.m10556a();
            if (nz1.m7903b(lq1Var.getOnesignalId(), xd2Var2.getOnesignalId())) {
                fm2.m3679E(lq1Var, "onesignal_id", str, 8);
            }
            if (nz1.m7903b(wg3Var.getOnesignalId(), xd2Var2.getOnesignalId())) {
                fm2.m3679E(wg3Var, "onesignalId", str, 8);
            }
            xd2 xd2Var4 = xd2Var2;
            return new vt0(wt0.SUCCESS, linkedHashMap, jd1.m6413S(new im3(xd2Var4.getAppId(), str, xd2Var4.getExternalId())), null, null, null, null, 120, null);
        } catch (C2924vm e) {
            ss2.f15676a.getClass();
            int i3 = zd2.f20447a[ss2.m9906a(e.f17760a).ordinal()];
            if (i3 != 1) {
                return i3 != 2 ? new vt0(wt0.FAIL_NORETRY, null, null, null, null, null, null, 126, null) : new vt0(wt0.FAIL_UNAUTHORIZED, null, null, null, null, null, null, 126, null);
            }
            return new vt0(wt0.FAIL_RETRY, null, null, e.f17762c, null, null, null, 118, null);
        }
    }

    /* JADX INFO: renamed from: yd2$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3043a {
        public /* synthetic */ C3043a(si0 si0Var) {
            this();
        }

        private C3043a() {
        }
    }
}
