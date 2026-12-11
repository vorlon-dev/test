package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.media3.common.PlaybackException;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wj4 implements fp1, bk1 {

    /* JADX INFO: renamed from: C */
    public static Class f18397C;

    /* JADX INFO: renamed from: A */
    public boolean f18398A;

    /* JADX INFO: renamed from: a */
    public final ck1 f18399a;

    /* JADX INFO: renamed from: b */
    public final lo1 f18400b;

    /* JADX INFO: renamed from: c */
    public final co1 f18401c;

    /* JADX INFO: renamed from: d */
    public final g60 f18402d;

    /* JADX INFO: renamed from: e */
    public final mq1 f18403e;

    /* JADX INFO: renamed from: f */
    public xj4 f18404f;

    /* JADX INFO: renamed from: v */
    public Object f18405v;

    /* JADX INFO: renamed from: w */
    public Method f18406w;

    /* JADX INFO: renamed from: x */
    public Method f18407x;

    /* JADX INFO: renamed from: y */
    public final ArrayList f18408y;

    /* JADX INFO: renamed from: z */
    public boolean f18409z;
    public static final C2963a Companion = new C2963a(null);

    /* JADX INFO: renamed from: B */
    public static int f18396B = -99;

    public wj4(ck1 ck1Var, lo1 lo1Var, co1 co1Var, g60 g60Var, mq1 mq1Var) {
        ck1Var.getClass();
        lo1Var.getClass();
        co1Var.getClass();
        g60Var.getClass();
        mq1Var.getClass();
        this.f18399a = ck1Var;
        this.f18400b = lo1Var;
        this.f18401c = co1Var;
        this.f18402d = g60Var;
        this.f18403e = mq1Var;
        this.f18408y = new ArrayList();
        this.f18409z = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m11043a(ArrayList arrayList, ArrayList arrayList2) {
        lo1 lo1Var = this.f18400b;
        ArrayList arrayList3 = this.f18408y;
        mq1 mq1Var = this.f18403e;
        try {
            if (this.f18407x == null) {
                Method methodM11046b = C2963a.m11046b(Companion, f18397C);
                this.f18407x = methodM11046b;
                methodM11046b.getClass();
                methodM11046b.setAccessible(true);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList);
            Method method = this.f18407x;
            method.getClass();
            Object obj = this.f18405v;
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f18399a).f3046e;
            context.getClass();
            Object objInvoke = method.invoke(obj, 3, context.getPackageName(), "inapp", bundle);
            objInvoke.getClass();
            Bundle bundle2 = (Bundle) objInvoke;
            if (bundle2.getInt("RESPONSE_CODE") == 0) {
                ArrayList<String> stringArrayList = bundle2.getStringArrayList("DETAILS_LIST");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                stringArrayList.getClass();
                Iterator<String> it = stringArrayList.iterator();
                while (it.hasNext()) {
                    JSONObject jSONObject = new JSONObject(it.next());
                    String string = jSONObject.getString("productId");
                    String string2 = jSONObject.getString("price_currency_code");
                    BigDecimal bigDecimalDivide = new BigDecimal(jSONObject.getString("price_amount_micros")).divide(new BigDecimal(PlaybackException.CUSTOM_ERROR_CODE_BASE));
                    bigDecimalDivide.getClass();
                    string.getClass();
                    string2.getClass();
                    linkedHashMap.put(string, new hi3(string, string2, bigDecimalDivide));
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String str = (String) it2.next();
                    if (linkedHashMap.containsKey(str)) {
                        Object obj2 = linkedHashMap.get(str);
                        obj2.getClass();
                        arrayList4.add(obj2);
                    }
                }
                if (arrayList4.isEmpty()) {
                    return;
                }
                ((z53) this.f18401c).m11886d(new yj4(((e60) this.f18402d.m10556a()).getAppId(), ((lq1) mq1Var.m10556a()).getOnesignalId(), ((lq1) mq1Var.m10556a()).getExternalId(), this.f18409z, new BigDecimal(0), arrayList4), false);
                arrayList3.addAll(arrayList2);
                ((jf3) lo1Var).m6472c("GTPlayerPurchases", "purchaseTokens", arrayList3.toString());
                ((jf3) lo1Var).m6472c("GTPlayerPurchases", "ExistingPurchases", Boolean.TRUE);
                this.f18409z = false;
                this.f18398A = false;
            }
        } catch (Throwable th) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.WARN, "Failed to track IAP purchases", th);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11044b() {
        if (this.f18404f != null) {
            if (this.f18405v == null || this.f18398A) {
                return;
            }
            new Thread(new vl2(this, 16)).start();
            return;
        }
        xj4 xj4Var = new xj4(this);
        this.f18404f = xj4Var;
        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
        intent.setPackage("com.android.vending");
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f18399a).f3046e;
        context.getClass();
        context.getApplicationContext().bindService(intent, xj4Var, 1);
    }

    @Override // p000.fp1
    public final void start() {
        lo1 lo1Var = this.f18400b;
        C2963a c2963a = Companion;
        ViewTreeObserverOnGlobalLayoutListenerC1093a viewTreeObserverOnGlobalLayoutListenerC1093a = (ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f18399a;
        Context context = viewTreeObserverOnGlobalLayoutListenerC1093a.f3046e;
        context.getClass();
        c2963a.getClass();
        if (f18396B == -99) {
            f18396B = context.checkCallingOrSelfPermission("com.android.vending.BILLING");
        }
        try {
            if (f18396B == 0) {
                f18397C = Class.forName("com.android.vending.billing.IInAppBillingService");
            }
            if (f18396B == 0) {
                try {
                    JSONArray jSONArray = new JSONArray((String) ((jf3) lo1Var).m6470a("GTPlayerPurchases", "purchaseTokens", String.class, "[]"));
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        this.f18408y.add(jSONArray.get(i).toString());
                    }
                    boolean z = jSONArray.length() == 0;
                    this.f18409z = z;
                    if (z) {
                        Boolean bool = (Boolean) ((jf3) lo1Var).m6470a("GTPlayerPurchases", "ExistingPurchases", Boolean.TYPE, Boolean.TRUE);
                        bool.getClass();
                        this.f18409z = bool.booleanValue();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                viewTreeObserverOnGlobalLayoutListenerC1093a.m2605b(this);
                m11044b();
            }
        } catch (Throwable unused) {
            f18396B = 0;
        }
    }

    @Override // p000.bk1
    /* JADX INFO: renamed from: z */
    public final void mo325z(boolean z) {
        m11044b();
    }

    /* JADX INFO: renamed from: wj4$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2963a {
        public /* synthetic */ C2963a(si0 si0Var) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static final Method m11045a(C2963a c2963a, Class cls) {
            c2963a.getClass();
            cls.getClass();
            Method[] methods = cls.getMethods();
            methods.getClass();
            for (Method method : methods) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 4 && nz1.m7903b(parameterTypes[0], Integer.TYPE) && nz1.m7903b(parameterTypes[1], String.class) && nz1.m7903b(parameterTypes[2], String.class) && nz1.m7903b(parameterTypes[3], String.class)) {
                    return method;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public static final Method m11046b(C2963a c2963a, Class cls) {
            c2963a.getClass();
            cls.getClass();
            Method[] methods = cls.getMethods();
            methods.getClass();
            for (Method method : methods) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                Class<?> returnType = method.getReturnType();
                if (parameterTypes.length == 4 && nz1.m7903b(parameterTypes[0], Integer.TYPE) && nz1.m7903b(parameterTypes[1], String.class) && nz1.m7903b(parameterTypes[2], String.class) && nz1.m7903b(parameterTypes[3], Bundle.class) && nz1.m7903b(returnType, Bundle.class)) {
                    return method;
                }
            }
            return null;
        }

        private C2963a() {
        }
    }

    @Override // p000.bk1
    /* JADX INFO: renamed from: o */
    public final void mo324o() {
    }
}
