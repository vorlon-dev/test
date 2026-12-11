package p000;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.common.ApiException;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zi3 implements no1, oo1 {
    public static final C3093a Companion = new C3093a(null);

    /* JADX INFO: renamed from: a */
    public final ck1 f20565a;

    /* JADX INFO: renamed from: b */
    public pt4 f20566b;

    public zi3(xk1 xk1Var, ck1 ck1Var) {
        xk1Var.getClass();
        ck1Var.getClass();
        this.f20565a = ck1Var;
    }

    @Override // p000.oo1
    /* JADX INFO: renamed from: a */
    public final Object mo7245a(String str) throws Exception {
        pt4 pt4Var = this.f20566b;
        if (pt4Var != null) {
            pt4Var.m8987a(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.no1
    /* JADX INFO: renamed from: b */
    public final Object mo7246b(Continuation continuation) {
        cj3 cj3Var;
        mo1 mo1Var;
        if (continuation instanceof cj3) {
            cj3Var = (cj3) continuation;
            int i = cj3Var.f2302c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cj3Var.f2302c = i - Integer.MIN_VALUE;
            } else {
                cj3Var = new cj3(this, continuation);
            }
        } else {
            cj3Var = new cj3(this, continuation);
        }
        Object objM11995c = cj3Var.f2300a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = cj3Var.f2302c;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(objM11995c);
                Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f20565a).f3046e;
                context.getClass();
                cj3Var.f2302c = 1;
                objM11995c = m11995c(context, cj3Var);
                if (objM11995c == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(objM11995c);
            }
            mo1Var = (mo1) objM11995c;
        } catch (ApiException e) {
            Throwable th = e;
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "HMS ApiException getting Huawei push token!", th);
            mo1Var = new mo1(null, e.getStatusCode() == 907135000 ? o94.HMS_ARGUMENTS_INVALID : o94.HMS_API_EXCEPTION_OTHER, false, 4, null);
        }
        mo1Var.getClass();
        return mo1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m11995c(Context context, z80 z80Var) {
        aj3 aj3Var;
        bm3 bm3Var;
        if (z80Var instanceof aj3) {
            aj3Var = (aj3) z80Var;
            int i = aj3Var.f394d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aj3Var.f394d = i - Integer.MIN_VALUE;
            } else {
                aj3Var = new aj3(this, z80Var);
            }
        } else {
            aj3Var = new aj3(this, z80Var);
        }
        Object obj = aj3Var.f392b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = aj3Var.f394d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            try {
                Class.forName("com.huawei.agconnect.config.AGConnectServicesConfig");
                Class.forName("com.huawei.hms.aaid.HmsInstanceId");
                this.f20566b = new pt4();
                String string = AGConnectServicesConfig.fromContext(context).getString("client/app_id");
                HmsInstanceId hmsInstanceId = HmsInstanceId.getInstance(context);
                bm3 bm3Var2 = new bm3();
                String token = hmsInstanceId.getToken(string, "HCM");
                bm3Var2.f1638a = token;
                if (!TextUtils.isEmpty(token)) {
                    String str = "Device registered for HMS, push token = " + ((String) bm3Var2.f1638a);
                    qd2 qd2Var = qd2.f14085a;
                    qd2.m9188c(gc2.INFO, str, null);
                    return new mo1((String) bm3Var2.f1638a, o94.SUBSCRIBED, false, 4, null);
                }
                bj3 bj3Var = new bj3(bm3Var2, this, null);
                aj3Var.f391a = bm3Var2;
                aj3Var.f394d = 1;
                if (q65.m9063C(30000L, bj3Var, aj3Var) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bm3Var = bm3Var2;
            } catch (ClassNotFoundException unused) {
                return new mo1(null, o94.MISSING_HMS_PUSHKIT_LIBRARY, false, 4, null);
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bm3Var = aj3Var.f391a;
            AbstractC2425a.m6890b(obj);
        }
        if (bm3Var.f1638a == null) {
            qd2.m9189d("HmsMessageServiceOneSignal.onNewToken timed out.");
            return new mo1(null, o94.HMS_TOKEN_TIMEOUT, false, 4, null);
        }
        String str2 = "HMS registered with ID:" + ((String) bm3Var.f1638a);
        qd2 qd2Var2 = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, str2, null);
        return new mo1((String) bm3Var.f1638a, o94.SUBSCRIBED, false, 4, null);
    }

    /* JADX INFO: renamed from: zi3$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3093a {
        public /* synthetic */ C3093a(si0 si0Var) {
            this();
        }

        private C3093a() {
        }
    }
}
