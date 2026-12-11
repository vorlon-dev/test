package p000;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.SystemClock;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class dm0 implements fp1, bk1 {
    public static final C1321a Companion = new C1321a(null);

    /* JADX INFO: renamed from: a */
    public final ck1 f3802a;

    /* JADX INFO: renamed from: b */
    public final g60 f3803b;

    /* JADX INFO: renamed from: c */
    public final el1 f3804c;

    /* JADX INFO: renamed from: d */
    public final zn1 f3805d;

    /* JADX INFO: renamed from: e */
    public final C1323c f3806e;

    /* JADX INFO: renamed from: f */
    public Long f3807f;

    /* JADX INFO: renamed from: v */
    public final ArrayList f3808v;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 dm0$b[], still in use, count: 1, list:
  (r0v1 dm0$b[]) from 0x002c: CONSTRUCTOR (r0v1 dm0$b[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:45) call: hs0.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: dm0$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class EnumC1322b {
        COPIED("copied"),
        NO_ID("no_id"),
        DISABLED("disabled");

        private static final /* synthetic */ gs0 $ENTRIES;
        private final String wire;

        static {
            $ENTRIES = new hs0(enumC1322bArr);
        }

        private EnumC1322b(String str) {
            super(str, i);
            this.wire = str;
        }

        public static EnumC1322b valueOf(String str) {
            return (EnumC1322b) Enum.valueOf(EnumC1322b.class, str);
        }

        public static EnumC1322b[] values() {
            return (EnumC1322b[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: a */
        public final String m3133a() {
            return this.wire;
        }
    }

    /* JADX INFO: renamed from: dm0$c */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1323c extends o52 implements l91 {

        /* JADX INFO: renamed from: a */
        public static final C1323c f3809a = new C1323c();

        public C1323c() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            return Long.valueOf(SystemClock.elapsedRealtime());
        }
    }

    public dm0(ck1 ck1Var, g60 g60Var, el1 el1Var, zn1 zn1Var) {
        ck1Var.getClass();
        g60Var.getClass();
        el1Var.getClass();
        zn1Var.getClass();
        this.f3802a = ck1Var;
        this.f3803b = g60Var;
        this.f3804c = el1Var;
        this.f3805d = zn1Var;
        this.f3806e = C1323c.f3809a;
        this.f3808v = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m3131a(EnumC1322b enumC1322b, String str) {
        Map map;
        Object objInvoke;
        LinkedHashMap linkedHashMapM6507M = jh2.m6507M(new c93("gesture.result", enumC1322b.m3133a()));
        if (str != null) {
            linkedHashMapM6507M.put("gesture.push_subscription_id", str);
        }
        zn1 zn1Var = this.f3805d;
        s13 s13Var = s13.DEVICE_GESTURE;
        t13 t13Var = (t13) zn1Var;
        s13Var.getClass();
        try {
            if (!s13Var.m9711a(t13Var.f15793a)) {
                t13Var.m9925b("dropped " + s13Var.m9713c() + ", " + s13Var.m9712b());
                return;
            }
            kc2 kc2Var = kc2.INFO;
            String strM9713c = s13Var.m9713c();
            String strM9713c2 = s13Var.m9713c();
            if (linkedHashMapM6507M.isEmpty()) {
                Map mapSingletonMap = Collections.singletonMap("event.name", strM9713c2);
                mapSingletonMap.getClass();
                map = mapSingletonMap;
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap(linkedHashMapM6507M);
                linkedHashMap.put("event.name", strM9713c2);
                map = linkedHashMap;
            }
            ic2 ic2Var = new ic2(kc2Var, strM9713c, map, null, Long.valueOf(System.currentTimeMillis() * 1000000), 8, null);
            wb3 wb3Var = t13Var.f15798f;
            x13 x13Var = new x13(t13Var, s13Var, ic2Var);
            synchronized (wb3Var) {
                objInvoke = x13Var.invoke();
            }
            String str2 = (String) objInvoke;
            if (str2 != null) {
                t13Var.m9925b(str2);
            }
        } catch (Throwable th) {
            t13Var.m9927d("failed to record " + s13Var.m9713c() + ": " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3132b(String str, EnumC1322b enumC1322b, String str2) {
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f3802a).f3046e;
        context.getClass();
        Object systemService = context.getSystemService("clipboard");
        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (clipboardManager == null) {
            qd2.m9189d("DeviceGestureDetector: clipboard service unavailable, nothing copied");
            return;
        }
        try {
            clipboardManager.setPrimaryClip(ClipData.newPlainText("OneSignal subscription ID", str));
            String str3 = "DeviceGestureDetector: clipboard set, gesture result " + enumC1322b.m3133a();
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.INFO, str3, null);
            m3131a(enumC1322b, str2);
        } catch (Exception e) {
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.WARN, "DeviceGestureDetector: clipboard write failed, nothing copied", e);
        }
    }

    @Override // p000.bk1
    /* JADX INFO: renamed from: o */
    public final void mo324o() {
        long jLongValue = ((Number) this.f3806e.invoke()).longValue();
        synchronized (this) {
            this.f3807f = Long.valueOf(jLongValue);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // p000.fp1
    public final void start() {
        AndroidUtils androidUtils = AndroidUtils.f3031a;
        ViewTreeObserverOnGlobalLayoutListenerC1093a viewTreeObserverOnGlobalLayoutListenerC1093a = (ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f3802a;
        Context context = viewTreeObserverOnGlobalLayoutListenerC1093a.f3046e;
        context.getClass();
        androidUtils.getClass();
        if (!AndroidUtils.m2592b(context, "com.onesignal.subscriptionIdCopyDisabled")) {
            viewTreeObserverOnGlobalLayoutListenerC1093a.m2605b(this);
        } else {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.INFO, "DeviceGestureDetector: disabled by com.onesignal.subscriptionIdCopyDisabled in the manifest, not starting", null);
        }
    }

    @Override // p000.bk1
    /* JADX INFO: renamed from: z */
    public final void mo325z(boolean z) {
        String str;
        boolean z2;
        if (z) {
            return;
        }
        long jLongValue = ((Number) this.f3806e.invoke()).longValue();
        synchronized (this) {
            try {
                Long l = this.f3807f;
                this.f3807f = null;
                if (l == null) {
                    str = null;
                } else if (jLongValue - l.longValue() < 250) {
                    str = "ignored a " + (jLongValue - l.longValue()) + "ms background blip (rotation filter)";
                } else {
                    this.f3808v.add(Long.valueOf(jLongValue));
                    h10.m4375Q0(this.f3808v, new em0(jLongValue));
                    str = "cycle " + this.f3808v.size() + "/6 within the window (background " + (jLongValue - l.longValue()) + "ms)";
                    if (this.f3808v.size() >= 6) {
                        this.f3808v.clear();
                        z2 = true;
                    }
                }
                z2 = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (str != null) {
            String strConcat = "DeviceGestureDetector: ".concat(str);
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.VERBOSE, strConcat, null);
        }
        if (z2) {
            e60 e60Var = (e60) this.f3803b.m10556a();
            String pushSubscriptionId = e60Var.getPushSubscriptionId();
            Boolean consentRequired = e60Var.getConsentRequired();
            Boolean bool = Boolean.TRUE;
            if (nz1.m7903b(consentRequired, bool) && !nz1.m7903b(e60Var.getConsentGiven(), bool)) {
                qd2 qd2Var2 = qd2.f14085a;
                qd2.m9188c(gc2.DEBUG, "DeviceGestureDetector: gesture detected but privacy consent is not granted", null);
                return;
            }
            if (((jx0) this.f3804c).m6608a(uw0.SDK_DEVICE_GESTURE_DISABLED)) {
                qd2 qd2Var3 = qd2.f14085a;
                qd2.m9188c(gc2.DEBUG, "DeviceGestureDetector: gesture detected but disabled remotely", null);
                m3131a(EnumC1322b.DISABLED, null);
                return;
            }
            if (pushSubscriptionId != null && pushSubscriptionId.length() != 0) {
                tk1.f16166a.getClass();
                if (!v74.m10604R0(pushSubscriptionId, "local-", false)) {
                    Companion.getClass();
                    m3132b("os: ".concat(pushSubscriptionId), EnumC1322b.COPIED, pushSubscriptionId);
                    return;
                }
            }
            m3132b("os: no subscription ID yet", EnumC1322b.NO_ID, null);
        }
    }

    /* JADX INFO: renamed from: dm0$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1321a {
        public /* synthetic */ C1321a(si0 si0Var) {
            this();
        }

        private C1321a() {
        }
    }
}
