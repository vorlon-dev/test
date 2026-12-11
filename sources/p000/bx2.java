package p000;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class bx2 implements fn1, um1 {
    public static final C0498a Companion = new C0498a(null);

    /* JADX INFO: renamed from: a */
    public final ck1 f1822a;

    /* JADX INFO: renamed from: b */
    public final mp1 f1823b;

    /* JADX INFO: renamed from: c */
    public final g60 f1824c;

    /* JADX INFO: renamed from: d */
    public final wl1 f1825d;

    /* JADX INFO: renamed from: e */
    public final kp1 f1826e;

    /* JADX INFO: renamed from: f */
    public final xk1 f1827f;

    /* JADX INFO: renamed from: g */
    public final vm1 f1828g;

    /* JADX INFO: renamed from: h */
    public final uo1 f1829h;

    /* JADX INFO: renamed from: i */
    public final ak1 f1830i;

    /* JADX INFO: renamed from: j */
    public final C1497gv f1831j;

    /* JADX INFO: renamed from: k */
    public final C1497gv f1832k;

    /* JADX INFO: renamed from: l */
    public final qt0 f1833l;

    /* JADX INFO: renamed from: m */
    public final qt0 f1834m;

    /* JADX INFO: renamed from: n */
    public final C2869ud f1835n;

    /* JADX INFO: renamed from: o */
    public final LinkedHashSet f1836o;

    public bx2(ck1 ck1Var, mp1 mp1Var, g60 g60Var, wl1 wl1Var, kp1 kp1Var, xk1 xk1Var, vm1 vm1Var, uo1 uo1Var, ak1 ak1Var) {
        ck1Var.getClass();
        mp1Var.getClass();
        g60Var.getClass();
        wl1Var.getClass();
        kp1Var.getClass();
        xk1Var.getClass();
        vm1Var.getClass();
        uo1Var.getClass();
        ak1Var.getClass();
        this.f1822a = ck1Var;
        this.f1823b = mp1Var;
        this.f1824c = g60Var;
        this.f1825d = wl1Var;
        this.f1826e = kp1Var;
        this.f1827f = xk1Var;
        this.f1828g = vm1Var;
        this.f1829h = uo1Var;
        this.f1830i = ak1Var;
        this.f1831j = new C1497gv();
        this.f1832k = new C1497gv();
        this.f1833l = new qt0();
        this.f1834m = new qt0();
        this.f1835n = new C2869ud();
        this.f1836o = new LinkedHashSet();
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var).f3046e;
        context.getClass();
        AndroidUtils.f3031a.getClass();
        Bundle bundleM2593c = AndroidUtils.m2593c(context);
        String string = bundleM2593c != null ? bundleM2593c.getString("com.onesignal.NotificationServiceExtension") : null;
        if (string == null) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.VERBOSE, "No class found, not setting up OSRemoteNotificationReceivedHandler", null);
            return;
        }
        String strM7633i = n32.m7633i("Found class: ", string, ", attempting to call constructor");
        qd2 qd2Var2 = qd2.f14085a;
        qd2.m9188c(gc2.VERBOSE, strM7633i, null);
        try {
            Class.forName(string).newInstance();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (InstantiationException e3) {
            e3.printStackTrace();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:50|58|24|25|56|26|27|(1:60)(1:30)) */
    /* JADX WARN: Code duplicated, block: B:30:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:50:0x0144  */
    /* JADX WARN: Code duplicated, block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bc, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00bd, code lost:
    
        r4 = r20;
        r10 = r21;
        r9 = r22;
        r8 = r23;
        r1 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c7, code lost:
    
        r18 = r12;
        r12 = r2;
        r2 = r11;
        r11 = r4;
        r4 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00cf, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d0, code lost:
    
        r18 = r4;
        r4 = r1;
        r1 = r10;
        r10 = r18;
        r18 = r9;
        r9 = r8;
        r8 = r18;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x013f -> B:13:0x0044). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m1671a(p000.bx2 r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, p000.vk1 r23, p000.z80 r24) throws p000.C2924vm {
        /*
            Method dump skipped, instruction units count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.bx2.m1671a(bx2, java.lang.String, java.lang.String, java.lang.String, vk1, z80):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m1672b(Activity activity, JSONObject jSONObject, z80 z80Var) {
        dx2 dx2Var;
        Object objInvoke;
        yl3 yl3Var;
        if (z80Var instanceof dx2) {
            dx2Var = (dx2) z80Var;
            int i = dx2Var.f3948d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dx2Var.f3948d = i - Integer.MIN_VALUE;
            } else {
                dx2Var = new dx2(this, z80Var);
            }
        } else {
            dx2Var = new dx2(this, z80Var);
        }
        Object obj = dx2Var.f3946b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = dx2Var.f3948d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            yl3 yl3Var2 = new yl3();
            yl3Var2.f19827a = true;
            ex2 ex2Var = new ex2(yl3Var2, activity, jSONObject, null);
            dx2Var.f3945a = yl3Var2;
            dx2Var.f3948d = 1;
            mt1 mt1Var = this.f1831j.f6176a;
            if (mt1Var == null || (objInvoke = ex2Var.invoke(mt1Var, dx2Var)) != vz1.getCOROUTINE_SUSPENDED()) {
                objInvoke = Unit.INSTANCE;
            }
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            yl3Var = yl3Var2;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yl3Var = dx2Var.f3945a;
            AbstractC2425a.m6890b(obj);
        }
        return Boolean.valueOf(yl3Var.f19827a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m1673c(JSONObject jSONObject, z80 z80Var) {
        fx2 fx2Var;
        Object objInvoke;
        yl3 yl3Var;
        if (z80Var instanceof fx2) {
            fx2Var = (fx2) z80Var;
            int i = fx2Var.f5443d;
            if ((i & Integer.MIN_VALUE) != 0) {
                fx2Var.f5443d = i - Integer.MIN_VALUE;
            } else {
                fx2Var = new fx2(this, z80Var);
            }
        } else {
            fx2Var = new fx2(this, z80Var);
        }
        Object obj = fx2Var.f5441b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = fx2Var.f5443d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            yl3 yl3Var2 = new yl3();
            yl3Var2.f19827a = true;
            gx2 gx2Var = new gx2(yl3Var2, jSONObject, null);
            fx2Var.f5440a = yl3Var2;
            fx2Var.f5443d = 1;
            mt1 mt1Var = this.f1831j.f6176a;
            if (mt1Var == null || (objInvoke = gx2Var.invoke(mt1Var, fx2Var)) != vz1.getCOROUTINE_SUSPENDED()) {
                objInvoke = Unit.INSTANCE;
            }
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            yl3Var = yl3Var2;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yl3Var = fx2Var.f5440a;
            AbstractC2425a.m6890b(obj);
        }
        return Boolean.valueOf(yl3Var.f19827a);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX INFO: renamed from: d */
    public final Object m1674d(Activity activity, JSONArray jSONArray, z80 z80Var) throws JSONException {
        kx2 kx2Var;
        JSONObject jSONObject;
        bx2 bx2Var = this;
        JSONArray jSONArray2 = jSONArray;
        if (z80Var instanceof kx2) {
            kx2Var = (kx2) z80Var;
            int i = kx2Var.f9524e;
            if ((i & Integer.MIN_VALUE) != 0) {
                kx2Var.f9524e = i - Integer.MIN_VALUE;
            } else {
                kx2Var = new kx2(bx2Var, z80Var);
            }
        } else {
            kx2Var = new kx2(bx2Var, z80Var);
        }
        kx2 kx2Var2 = kx2Var;
        Object obj = kx2Var2.f9522c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = kx2Var2.f9524e;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            String appId = ((e60) bx2Var.f1824c.m10556a()).getAppId();
            if (appId == null) {
                appId = "";
            }
            String str = appId;
            String strM6356a = ((j84) ((a94) bx2Var.f1826e).f169e.m10336a()).m6356a();
            vk1 vk1VarM6544a = ((jm0) bx2Var.f1827f).m6544a();
            int length = jSONArray2.length();
            boolean zM3268a = false;
            for (int i3 = 0; i3 < length; i3++) {
                xv2 xv2Var = xv2.f19215a;
                JSONObject jSONObject2 = (JSONObject) jSONArray2.get(i3);
                xv2Var.getClass();
                String strM11415a = xv2.m11415a(jSONObject2);
                if (strM11415a != null) {
                    LinkedHashSet linkedHashSet = bx2Var.f1836o;
                    if (!linkedHashSet.contains(strM11415a)) {
                        linkedHashSet.add(strM11415a);
                        lx2 lx2Var = new lx2(bx2Var, str, strM11415a, strM6356a, vk1VarM6544a, null);
                        AtomicBoolean atomicBoolean = xd4.f18916a;
                        new wd4(b43.f1297a).invoke(new vd4(lx2Var, mx2.f10860a, null));
                    }
                }
            }
            mw2.f10847a.getClass();
            ou2 ou2Var = mw2.m7589b(jSONArray2, bx2Var.f1823b).f17870a;
            String str2 = ou2Var.f12921d;
            str2.getClass();
            bx2Var.f1830i.mo1b(str2, mw2.m7591d(ou2Var));
            if (jSONArray2.length() > 0) {
                Object obj2 = jSONArray2.get(0);
                obj2.getClass();
                jSONObject = (JSONObject) obj2;
            } else {
                jSONObject = null;
            }
            xv2.f19215a.getClass();
            String strM11415a2 = xv2.m11415a(jSONObject);
            ViewTreeObserverOnGlobalLayoutListenerC1093a viewTreeObserverOnGlobalLayoutListenerC1093a = (ViewTreeObserverOnGlobalLayoutListenerC1093a) bx2Var.f1822a;
            if (!viewTreeObserverOnGlobalLayoutListenerC1093a.m2608e()) {
                try {
                    e13.f4021a.getClass();
                    zM3268a = e13.m3268a(activity);
                } catch (JSONException e) {
                    e.printStackTrace();
                    zM3268a = true;
                }
            }
            if (zM3268a) {
                EnumC2913vc enumC2913vc = EnumC2913vc.NOTIFICATION_CLICK;
                viewTreeObserverOnGlobalLayoutListenerC1093a.m2610g(enumC2913vc);
                if (strM11415a2 != null) {
                    ow1 ow1Var = (ow1) bx2Var.f1825d;
                    String strM1371j = ba0.m1371j(')', "InfluenceManager.onDirectInfluenceFromNotification(notificationId: ", strM11415a2);
                    qd2 qd2Var = qd2.f14085a;
                    qd2.m9188c(gc2.DEBUG, strM1371j, null);
                    if (strM11415a2.length() != 0) {
                        ow1Var.m8706a(enumC2913vc, strM11415a2);
                    }
                }
            }
            kx2Var2.f9520a = bx2Var;
            kx2Var2.f9521b = jSONArray2;
            kx2Var2.f9524e = 1;
            if (bx2Var.m1675e(activity, jSONArray2, kx2Var2) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            JSONArray jSONArray3 = kx2Var2.f9521b;
            bx2 bx2Var2 = kx2Var2.f9520a;
            AbstractC2425a.m6890b(obj);
            jSONArray2 = jSONArray3;
            bx2Var = bx2Var2;
        }
        if (h10.m4393w0(bx2Var.f1834m.f14378a)) {
            mw2 mw2Var = mw2.f10847a;
            mp1 mp1Var = bx2Var.f1823b;
            mw2Var.getClass();
            bx2Var.f1834m.m9399b(new nx2(mw2.m7589b(jSONArray2, mp1Var)));
        } else {
            bx2Var.f1835n.addLast(jSONArray2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: e */
    public final Object m1675e(Activity activity, JSONArray jSONArray, z80 z80Var) {
        ox2 ox2Var;
        if (z80Var instanceof ox2) {
            ox2Var = (ox2) z80Var;
            int i = ox2Var.f12995c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ox2Var.f12995c = i - Integer.MIN_VALUE;
            } else {
                ox2Var = new ox2(this, z80Var);
            }
        } else {
            ox2Var = new ox2(this, z80Var);
        }
        Object objM11266h = ox2Var.f12993a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = ox2Var.f12995c;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(objM11266h);
                JSONObject jSONObject = jSONArray.getJSONObject(0);
                eb1 eb1Var = eb1.f4217a;
                jSONObject.getClass();
                eb1Var.getClass();
                Intent intentM2955a = eb1.m3350a(activity, jSONObject).m2955a();
                if (intentM2955a != null) {
                    qd2 qd2Var = qd2.f14085a;
                    qd2.m9188c(gc2.DEBUG, "SDK running startActivity with Intent: " + intentM2955a, null);
                    px2 px2Var = new px2(activity, intentM2955a, null);
                    ox2Var.f12995c = 1;
                    objM11266h = xd4.m11266h(px2Var, ox2Var);
                    if (objM11266h == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    qd2 qd2Var2 = qd2.f14085a;
                    qd2.m9188c(gc2.DEBUG, "SDK not showing an Activity automatically due to it's settings.", null);
                }
                return Unit.INSTANCE;
            }
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objM11266h);
            if (objM11266h == null) {
                qd2 qd2Var3 = qd2.f14085a;
                qd2.m9188c(gc2.ERROR, "Could not open notification activity, the main thread is unavailable", null);
            }
        } catch (ActivityNotFoundException e) {
            qd2 qd2Var4 = qd2.f14085a;
            qd2.m9188c(gc2.WARN, "No activity found to handle notification open intent.", e);
        } catch (LinkageError e2) {
            qd2 qd2Var5 = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "Could not open notification activity.", e2);
        } catch (JSONException e3) {
            qd2 qd2Var6 = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "Could not parse JSON to open notification activity.", e3);
        } catch (Exception e4) {
            qd2 qd2Var7 = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "Could not open notification activity.", e4);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: bx2$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C0498a {
        public /* synthetic */ C0498a(si0 si0Var) {
            this();
        }

        private C0498a() {
        }
    }
}
