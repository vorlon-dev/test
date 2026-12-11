package p000;

import android.app.Activity;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.io.UnsupportedEncodingException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC2425a;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rs1 implements ml1 {
    public static final C2758a Companion = new C2758a(null);

    /* JADX INFO: renamed from: a */
    public final ck1 f14978a;

    /* JADX INFO: renamed from: b */
    public final ol1 f14979b;

    /* JADX INFO: renamed from: c */
    public final sl1 f14980c;

    /* JADX INFO: renamed from: d */
    public final ll1 f14981d;

    /* JADX INFO: renamed from: e */
    public final wl1 f14982e;

    /* JADX INFO: renamed from: f */
    public final g60 f14983f;

    /* JADX INFO: renamed from: g */
    public final zl1 f14984g;

    /* JADX INFO: renamed from: h */
    public final mp1 f14985h;

    /* JADX INFO: renamed from: i */
    public final AtomicReference f14986i;

    public rs1(ck1 ck1Var, ol1 ol1Var, sl1 sl1Var, ll1 ll1Var, wl1 wl1Var, g60 g60Var, zl1 zl1Var, mp1 mp1Var) {
        ck1Var.getClass();
        ol1Var.getClass();
        sl1Var.getClass();
        ll1Var.getClass();
        wl1Var.getClass();
        g60Var.getClass();
        zl1Var.getClass();
        mp1Var.getClass();
        this.f14978a = ck1Var;
        this.f14979b = ol1Var;
        this.f14980c = sl1Var;
        this.f14981d = ll1Var;
        this.f14982e = wl1Var;
        this.f14983f = g60Var;
        this.f14984g = zl1Var;
        this.f14985h = mp1Var;
        this.f14986i = new AtomicReference(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m9643a() {
        ju4 ju4Var = (ju4) this.f14986i.get();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "WebViewManager IAM dismissAndAwaitNextMessage lastInstance: " + ju4Var, null);
        if (ju4Var != null) {
            xd4.m11264f(false, new lu4(ju4Var, null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m9644b(at1 at1Var, z80 z80Var) {
        ss1 ss1Var;
        if (z80Var instanceof ss1) {
            ss1Var = (ss1) z80Var;
            int i = ss1Var.f15675e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ss1Var.f15675e = i - Integer.MIN_VALUE;
            } else {
                ss1Var = new ss1(this, z80Var);
            }
        } else {
            ss1Var = new ss1(this, z80Var);
        }
        Object objM9352c = ss1Var.f15673c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = ss1Var.f15675e;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM9352c);
            String appId = ((e60) this.f14983f.m10556a()).getAppId();
            String str = at1Var.f1080a;
            ys1.f19985a.getClass();
            String strM11739a = ys1.m11739a(at1Var, this.f14984g);
            ss1Var.f15671a = this;
            ss1Var.f15672b = at1Var;
            ss1Var.f15675e = 1;
            objM9352c = ((qs1) this.f14981d).m9352c(appId, str, strM11739a, ss1Var);
            if (objM9352c != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                AbstractC2425a.m6890b(objM9352c);
                return objM9352c;
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        at1Var = ss1Var.f15672b;
        this = ss1Var.f15671a;
        AbstractC2425a.m6890b(objM9352c);
        pb1 pb1Var = (pb1) objM9352c;
        et1 et1Var = pb1Var.f13302a;
        if (et1Var == null) {
            if (pb1Var.f13303b) {
                return null;
            }
            return Boolean.FALSE;
        }
        Double d = et1Var.f4575f;
        d.getClass();
        at1Var.f1085f = d.doubleValue();
        wl1 wl1Var = this.f14982e;
        String str2 = at1Var.f1080a;
        str2.getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "InfluenceManager.onInAppMessageReceived(messageId: " + str2 + ')', null);
        AbstractC1548hx abstractC1548hxM8708c = ((ow1) wl1Var).m8708c();
        abstractC1548hxM8708c.m4744m(str2);
        abstractC1548hxM8708c.m4742k();
        et1 et1Var2 = pb1Var.f13302a;
        et1Var2.getClass();
        ss1Var.f15671a = null;
        ss1Var.f15672b = null;
        ss1Var.f15675e = 2;
        Object objM9647e = this.m9647e(at1Var, et1Var2, ss1Var);
        return objM9647e == coroutine_suspended ? coroutine_suspended : objM9647e;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m9645c(String str, z80 z80Var) {
        ts1 ts1Var;
        rs1 rs1Var;
        at1 at1Var;
        if (z80Var instanceof ts1) {
            ts1Var = (ts1) z80Var;
            int i = ts1Var.f16479e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ts1Var.f16479e = i - Integer.MIN_VALUE;
            } else {
                ts1Var = new ts1(this, z80Var);
            }
        } else {
            ts1Var = new ts1(this, z80Var);
        }
        Object obj = ts1Var.f16477c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = ts1Var.f16479e;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            at1 at1Var2 = new at1(true, this.f14985h);
            String appId = ((e60) this.f14983f.m10556a()).getAppId();
            ts1Var.f16475a = this;
            ts1Var.f16476b = at1Var2;
            ts1Var.f16479e = 1;
            Object objM9353d = ((qs1) this.f14981d).m9353d(appId, str, ts1Var);
            if (objM9353d != coroutine_suspended) {
                rs1Var = this;
                at1Var = at1Var2;
                obj = objM9353d;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        at1Var = ts1Var.f16476b;
        rs1Var = ts1Var.f16475a;
        AbstractC2425a.m6890b(obj);
        et1 et1Var = (et1) obj;
        if (et1Var == null) {
            return Boolean.FALSE;
        }
        Double d = et1Var.f4575f;
        d.getClass();
        at1Var.f1085f = d.doubleValue();
        ts1Var.f16475a = null;
        ts1Var.f16476b = null;
        ts1Var.f16479e = 2;
        Object objM9647e = rs1Var.m9647e(at1Var, et1Var, ts1Var);
        return objM9647e == coroutine_suspended ? coroutine_suspended : objM9647e;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: d */
    public final Object m9646d(Activity activity, at1 at1Var, et1 et1Var, z80 z80Var) {
        us1 us1Var;
        ju4 ju4Var;
        if (z80Var instanceof us1) {
            us1Var = (us1) z80Var;
            int i = us1Var.f17160e;
            if ((i & Integer.MIN_VALUE) != 0) {
                us1Var.f17160e = i - Integer.MIN_VALUE;
            } else {
                us1Var = new us1(this, z80Var);
            }
        } else {
            us1Var = new us1(this, z80Var);
        }
        Object objM11266h = us1Var.f17158c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = us1Var.f17160e;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(objM11266h);
                ju4 ju4Var2 = new ju4(at1Var, activity, et1Var, this.f14979b, this.f14978a, this.f14980c);
                ju4Var2.f8732q = new vs1(this, ju4Var2);
                this.f14986i.set(ju4Var2);
                ws1 ws1Var = new ws1(ju4Var2, activity, ju4.m6592e(et1Var, activity), et1Var, null);
                ju4Var = ju4Var2;
                us1Var.f17156a = this;
                us1Var.f17157b = ju4Var;
                us1Var.f17160e = 1;
                objM11266h = xd4.m11266h(ws1Var, us1Var);
                if (objM11266h == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ju4 ju4Var3 = us1Var.f17157b;
                rs1 rs1Var = us1Var.f17156a;
                AbstractC2425a.m6890b(objM11266h);
                ju4Var = ju4Var3;
                this = rs1Var;
            }
            if (((Unit) objM11266h) != null) {
                return Boolean.TRUE;
            }
            AtomicReference atomicReference = this.f14986i;
            while (!atomicReference.compareAndSet(ju4Var, null) && atomicReference.get() == ju4Var) {
            }
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "Could not set up the in app message web view, the main thread is unavailable", null);
            return Boolean.FALSE;
        } catch (UnsupportedEncodingException e) {
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "Catch on initInAppMessage: ", e);
            return Boolean.TRUE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0095 A[PHI: r9 r10 r11 r12
  0x0095: PHI (r9v1 'this' rs1) = 
  (r9v0 'this' rs1 A[IMMUTABLE_TYPE, THIS])
  (r9v0 'this' rs1 A[IMMUTABLE_TYPE, THIS])
  (r9v0 'this' rs1 A[IMMUTABLE_TYPE, THIS])
  (r9v6 'this' rs1)
 binds: [B:25:0x0078, B:27:0x0082, B:29:0x0092, B:21:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x0095: PHI (r10v1 at1) = (r10v0 at1), (r10v0 at1), (r10v0 at1), (r10v3 at1) binds: [B:25:0x0078, B:27:0x0082, B:29:0x0092, B:21:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x0095: PHI (r11v1 et1) = (r11v0 et1), (r11v0 et1), (r11v0 et1), (r11v3 et1) binds: [B:25:0x0078, B:27:0x0082, B:29:0x0092, B:21:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x0095: PHI (r12v6 android.app.Activity) = (r12v4 android.app.Activity), (r12v4 android.app.Activity), (r12v4 android.app.Activity), (r12v7 android.app.Activity) binds: [B:25:0x0078, B:27:0x0082, B:29:0x0092, B:21:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m9647e(at1 at1Var, et1 et1Var, z80 z80Var) {
        xs1 xs1Var;
        Activity activity;
        ju4 ju4Var;
        Object objM9646d;
        Object objM9647e;
        if (z80Var instanceof xs1) {
            xs1Var = (xs1) z80Var;
            int i = xs1Var.f19153v;
            if ((i & Integer.MIN_VALUE) != 0) {
                xs1Var.f19153v = i - Integer.MIN_VALUE;
            } else {
                xs1Var = new xs1(this, z80Var);
            }
        } else {
            xs1Var = new xs1(this, z80Var);
        }
        Object obj = xs1Var.f19151e;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = xs1Var.f19153v;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            activity = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f14978a).f3047f;
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, "InAppDisplayer.showMessageContent: in app message on currentActivity: " + activity, null);
            if (activity == null) {
                xs1Var.f19147a = this;
                xs1Var.f19148b = at1Var;
                xs1Var.f19149c = et1Var;
                xs1Var.f19153v = 3;
                if (t93.m9976k(200L, xs1Var) != coroutine_suspended) {
                    xs1Var.f19147a = null;
                    xs1Var.f19148b = null;
                    xs1Var.f19149c = null;
                    xs1Var.f19153v = 4;
                    objM9647e = this.m9647e(at1Var, et1Var, xs1Var);
                    if (objM9647e == coroutine_suspended) {
                        return objM9647e;
                    }
                }
            } else if (!at1Var.f1090k || (ju4Var = (ju4) this.f14986i.getAndSet(null)) == null) {
                xs1Var.f19147a = null;
                xs1Var.f19148b = null;
                xs1Var.f19149c = null;
                xs1Var.f19150d = null;
                xs1Var.f19153v = 2;
                objM9646d = this.m9646d(activity, at1Var, et1Var, xs1Var);
                if (objM9646d != coroutine_suspended) {
                    return objM9646d;
                }
            } else {
                xs1Var.f19147a = this;
                xs1Var.f19148b = at1Var;
                xs1Var.f19149c = et1Var;
                xs1Var.f19150d = activity;
                xs1Var.f19153v = 1;
                if (ju4Var.m6593d(xs1Var) != coroutine_suspended) {
                    xs1Var.f19147a = null;
                    xs1Var.f19148b = null;
                    xs1Var.f19149c = null;
                    xs1Var.f19150d = null;
                    xs1Var.f19153v = 2;
                    objM9646d = this.m9646d(activity, at1Var, et1Var, xs1Var);
                    if (objM9646d != coroutine_suspended) {
                        return objM9646d;
                    }
                }
            }
        } else if (i2 == 1) {
            Activity activity2 = xs1Var.f19150d;
            et1Var = xs1Var.f19149c;
            at1Var = xs1Var.f19148b;
            rs1 rs1Var = xs1Var.f19147a;
            AbstractC2425a.m6890b(obj);
            activity = activity2;
            this = rs1Var;
            xs1Var.f19147a = null;
            xs1Var.f19148b = null;
            xs1Var.f19149c = null;
            xs1Var.f19150d = null;
            xs1Var.f19153v = 2;
            objM9646d = this.m9646d(activity, at1Var, et1Var, xs1Var);
            if (objM9646d != coroutine_suspended) {
                return objM9646d;
            }
        } else {
            if (i2 == 2) {
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    AbstractC2425a.m6890b(obj);
                    return obj;
                }
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et1Var = xs1Var.f19149c;
            at1Var = xs1Var.f19148b;
            this = xs1Var.f19147a;
            AbstractC2425a.m6890b(obj);
            xs1Var.f19147a = null;
            xs1Var.f19148b = null;
            xs1Var.f19149c = null;
            xs1Var.f19153v = 4;
            objM9647e = this.m9647e(at1Var, et1Var, xs1Var);
            if (objM9647e == coroutine_suspended) {
                return objM9647e;
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: renamed from: rs1$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2758a {
        public /* synthetic */ C2758a(si0 si0Var) {
            this();
        }

        private C2758a() {
        }
    }
}
