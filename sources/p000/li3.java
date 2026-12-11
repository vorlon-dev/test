package p000;

import android.content.Context;
import com.amazon.device.messaging.ADM;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class li3 implements no1, oo1 {

    /* JADX INFO: renamed from: a */
    public final ck1 f9959a;

    /* JADX INFO: renamed from: b */
    public pt4 f9960b;

    public li3(ck1 ck1Var) {
        ck1Var.getClass();
        this.f9959a = ck1Var;
    }

    @Override // p000.oo1
    /* JADX INFO: renamed from: a */
    public final Object mo7245a(String str) throws Exception {
        pt4 pt4Var = this.f9960b;
        if (pt4Var != null) {
            pt4Var.m8987a(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.no1
    /* JADX INFO: renamed from: b */
    public final Object mo7246b(Continuation continuation) {
        ji3 ji3Var;
        bm3 bm3Var;
        if (continuation instanceof ji3) {
            ji3Var = (ji3) continuation;
            int i = ji3Var.f8492d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ji3Var.f8492d = i - Integer.MIN_VALUE;
            } else {
                ji3Var = new ji3(this, continuation);
            }
        } else {
            ji3Var = new ji3(this, continuation);
        }
        Object obj = ji3Var.f8490b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = ji3Var.f8492d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            this.f9960b = new pt4();
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f9959a).f3046e;
            context.getClass();
            ADM adm = new ADM(context);
            bm3 bm3Var2 = new bm3();
            String registrationId = adm.getRegistrationId();
            bm3Var2.f1638a = registrationId;
            if (registrationId != null) {
                String str = "ADM Already registered with ID:" + ((String) bm3Var2.f1638a);
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.DEBUG, str, null);
                return new mo1((String) bm3Var2.f1638a, o94.SUBSCRIBED, false, 4, null);
            }
            adm.startRegister();
            ki3 ki3Var = new ki3(bm3Var2, this, null);
            ji3Var.f8489a = bm3Var2;
            ji3Var.f8492d = 1;
            if (q65.m9063C(30000L, ki3Var, ji3Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
            bm3Var = bm3Var2;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bm3Var = ji3Var.f8489a;
            AbstractC2425a.m6890b(obj);
        }
        if (bm3Var.f1638a == null) {
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.INFO, "com.onesignal.ADMMessageHandler timed out, please check that your have the receiver, service, and your package name matches(NOTE: Case Sensitive) per the OneSignal instructions.", null);
            return new mo1(null, o94.ERROR, false, 4, null);
        }
        String str2 = "ADM registered with ID:" + ((String) bm3Var.f1638a);
        qd2 qd2Var3 = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, str2, null);
        return new mo1((String) bm3Var.f1638a, o94.SUBSCRIBED, false, 4, null);
    }
}
