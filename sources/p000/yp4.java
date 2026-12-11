package p000;

import android.content.Context;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yp4 {

    /* JADX INFO: renamed from: a */
    public final lo1 f19912a;

    /* JADX INFO: renamed from: b */
    public final co1 f19913b;

    /* JADX INFO: renamed from: c */
    public final wx3 f19914c;

    /* JADX INFO: renamed from: d */
    public final tk1 f19915d;

    /* JADX INFO: renamed from: e */
    public final mq1 f19916e;

    /* JADX INFO: renamed from: f */
    public final xg3 f19917f;

    /* JADX INFO: renamed from: g */
    public final c94 f19918g;

    /* JADX INFO: renamed from: h */
    public final e60 f19919h;

    /* JADX INFO: renamed from: i */
    public final o53 f19920i;

    /* JADX INFO: renamed from: j */
    public final String f19921j;

    /* JADX INFO: renamed from: k */
    public final String f19922k;

    /* JADX INFO: renamed from: l */
    public final AndroidUtils f19923l;

    /* JADX INFO: renamed from: m */
    public final l91 f19924m;

    public /* synthetic */ yp4(lo1 lo1Var, co1 co1Var, wx3 wx3Var, tk1 tk1Var, mq1 mq1Var, xg3 xg3Var, c94 c94Var, e60 e60Var, o53 o53Var, String str, String str2, AndroidUtils androidUtils, l91 l91Var, int i, si0 si0Var) {
        this(lo1Var, co1Var, wx3Var, (i & 8) != 0 ? tk1.f16166a : tk1Var, mq1Var, xg3Var, c94Var, e60Var, (i & 256) != 0 ? o53.f11607a : o53Var, (i & 512) != 0 ? null : str, (i & 1024) != 0 ? null : str2, (i & 2048) != 0 ? AndroidUtils.f3031a : androidUtils, l91Var);
    }

    /* JADX INFO: renamed from: a */
    public static void m11733a(yp4 yp4Var, boolean z, ud2 ud2Var, int i) {
        Object next;
        String strM10066a;
        String address;
        o94 status;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            ud2Var = null;
        }
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "createAndSwitchToNewUser()", null);
        yp4Var.f19915d.getClass();
        String strM10066a2 = tk1.m10066a();
        lq1 lq1Var = new lq1();
        fm2.m3679E(lq1Var, "onesignal_id", strM10066a2, 12);
        wg3 wg3Var = new wg3();
        fm2.m3679E(wg3Var, "onesignalId", strM10066a2, 12);
        if (ud2Var != null) {
            ud2Var.invoke(lq1Var, wg3Var);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = yp4Var.f19918g.m7277i().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!nz1.m7903b(((b94) next).getId(), yp4Var.f19919h.getPushSubscriptionId()));
        b94 b94Var = (b94) next;
        b94 b94Var2 = new b94();
        if (b94Var == null || (strM10066a = b94Var.getId()) == null) {
            yp4Var.f19915d.getClass();
            strM10066a = tk1.m10066a();
        }
        fm2.m3679E(b94Var2, TtmlNode.ATTR_ID, strM10066a, 12);
        b94Var2.m1351J(p94.PUSH);
        b94Var2.m1348G(b94Var != null ? b94Var.getOptedIn() : true);
        if (b94Var == null || (address = b94Var.getAddress()) == null) {
            address = "";
        }
        fm2.m3679E(b94Var2, "address", address, 12);
        if (b94Var == null || (status = b94Var.getStatus()) == null) {
            status = o94.NO_PERMISSION;
        }
        b94Var2.m1350I(status);
        fm2.m3686w(b94Var2, "remoteDisabledReason", b94Var != null ? b94Var.getRemoteDisabledReason() : 0, null, 12);
        b94Var2.f1390e = b94Var != null ? b94Var.getRemoteDisableClearedByUser() : false;
        yp4Var.f19920i.getClass();
        b94Var2.m1349H(o53.m7961a());
        String str = yp4Var.f19922k;
        if (str == null) {
            str = "";
        }
        fm2.m3679E(b94Var2, "deviceOS", str, 12);
        String str2 = yp4Var.f19921j;
        if (str2 == null) {
            str2 = "";
        }
        fm2.m3679E(b94Var2, "carrier", str2, 12);
        AndroidUtils androidUtils = yp4Var.f19923l;
        Context context = (Context) yp4Var.f19924m.invoke();
        androidUtils.getClass();
        String strM2591a = AndroidUtils.m2591a(context);
        fm2.m3679E(b94Var2, "appVersion", strM2591a != null ? strM2591a : "", 12);
        yp4Var.f19919h.m3318G(b94Var2.getId());
        arrayList.add(b94Var2);
        yp4Var.f19918g.m7275e("NO_PROPOGATE");
        yp4Var.f19916e.m10557e(lq1Var, "NORMAL");
        yp4Var.f19917f.m10557e(wg3Var, "NORMAL");
        c94 c94Var = yp4Var.f19918g;
        if (z) {
            c94Var.mo1877n("NO_PROPOGATE", arrayList);
        } else {
            c94Var.mo1877n("NORMAL", arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:34:0x0113  */
    /* JADX INFO: renamed from: b */
    public final void m11734b(boolean z) {
        boolean z2;
        boolean z3;
        o94 o94VarM8014a;
        mq1 mq1Var = this.f19916e;
        if (!z) {
            mq1Var.getClass();
            if (((lq1) mq1Var.m10556a()).f5136c.containsKey("onesignal_id")) {
                String str = "initWithContext: using cached user " + ((lq1) mq1Var.m10556a()).getOnesignalId();
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.DEBUG, str, null);
                return;
            }
        }
        lo1 lo1Var = this.f19912a;
        lo1Var.getClass();
        String strM6409N = jd1.m6409N("GT_PLAYER_ID", lo1Var);
        e60 e60Var = this.f19919h;
        co1 co1Var = this.f19913b;
        if (strM6409N == null) {
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, "initWithContext: creating new device-scoped user", null);
            m11733a(this, false, null, 3);
            ((z53) co1Var).m11886d(new be2(e60Var.getAppId(), ((lq1) mq1Var.m10556a()).getOnesignalId(), ((lq1) mq1Var.m10556a()).getExternalId(), null, null, 24, null), false);
            return;
        }
        String strConcat = "initWithContext: creating user linked to subscription ".concat(strM6409N);
        qd2 qd2Var3 = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, strConcat, null);
        String strM6409N2 = jd1.m6409N("ONESIGNAL_USERSTATE_SYNCVALYES_CURRENT_STATE", lo1Var);
        if (strM6409N2 != null) {
            JSONObject jSONObject = new JSONObject(strM6409N2);
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ((ck1) this.f19914c.mo3527a(ck1.class))).f3046e;
            context.getClass();
            e60Var.getClass();
            c94 c94Var = this.f19918g;
            c94Var.getClass();
            Integer numM4187A = gk5.m4187A("notification_types", jSONObject);
            b94 b94Var = new b94();
            fm2.m3679E(b94Var, TtmlNode.ATTR_ID, strM6409N, 12);
            b94Var.m1351J(p94.PUSH);
            int iM8012b = o94.NO_PERMISSION.m8012b();
            if (numM4187A != null && numM4187A.intValue() == iM8012b) {
                z3 = false;
            } else {
                int iM8012b2 = o94.UNSUBSCRIBE.m8012b();
                if (numM4187A != null && numM4187A.intValue() == iM8012b2) {
                    z3 = false;
                } else {
                    z3 = true;
                }
            }
            b94Var.m1348G(z3);
            String strM4190D = gk5.m4190D(Constants.IDENTIFIER, jSONObject);
            if (strM4190D == null) {
                strM4190D = "";
            }
            fm2.m3679E(b94Var, "address", strM4190D, 12);
            if (numM4187A != null) {
                int iIntValue = numM4187A.intValue();
                o94.Companion.getClass();
                o94VarM8014a = o94.C2597a.m8014a(iIntValue);
                if (o94VarM8014a == null) {
                    o94VarM8014a = o94.SUBSCRIBED;
                }
            } else {
                o94VarM8014a = o94.SUBSCRIBED;
            }
            b94Var.m1350I(o94VarM8014a);
            o53.f11607a.getClass();
            b94Var.m1349H(o53.m7961a());
            String str2 = this.f19922k;
            if (str2 == null) {
                str2 = "";
            }
            fm2.m3679E(b94Var, "deviceOS", str2, 12);
            String str3 = this.f19921j;
            if (str3 == null) {
                str3 = "";
            }
            fm2.m3679E(b94Var, "carrier", str3, 12);
            AndroidUtils.f3031a.getClass();
            String strM2591a = AndroidUtils.m2591a(context);
            fm2.m3679E(b94Var, "appVersion", strM2591a != null ? strM2591a : "", 12);
            e60Var.m3318G(strM6409N);
            c94Var.m7273a(b94Var, "NO_PROPOGATE");
            z2 = true;
        } else {
            z2 = false;
        }
        m11733a(this, z2, null, 2);
        ((z53) co1Var).m11886d(new xd2(e60Var.getAppId(), ((lq1) mq1Var.m10556a()).getOnesignalId(), ((lq1) mq1Var.m10556a()).getExternalId(), strM6409N), false);
        ((jf3) lo1Var).m6472c("OneSignal", "GT_PLAYER_ID", null);
    }

    public yp4(lo1 lo1Var, co1 co1Var, wx3 wx3Var, tk1 tk1Var, mq1 mq1Var, xg3 xg3Var, c94 c94Var, e60 e60Var, o53 o53Var, String str, String str2, AndroidUtils androidUtils, l91 l91Var) {
        lo1Var.getClass();
        co1Var.getClass();
        wx3Var.getClass();
        tk1Var.getClass();
        mq1Var.getClass();
        xg3Var.getClass();
        c94Var.getClass();
        e60Var.getClass();
        o53Var.getClass();
        androidUtils.getClass();
        l91Var.getClass();
        this.f19912a = lo1Var;
        this.f19913b = co1Var;
        this.f19914c = wx3Var;
        this.f19915d = tk1Var;
        this.f19916e = mq1Var;
        this.f19917f = xg3Var;
        this.f19918g = c94Var;
        this.f19919h = e60Var;
        this.f19920i = o53Var;
        this.f19921j = str;
        this.f19922k = str2;
        this.f19923l = androidUtils;
        this.f19924m = l91Var;
    }
}
