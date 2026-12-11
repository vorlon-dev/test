package p000;

import android.content.Context;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class o03 implements xn1, kn1, bk1 {

    /* JADX INFO: renamed from: a */
    public final ck1 f11505a;

    /* JADX INFO: renamed from: b */
    public final ln1 f11506b;

    /* JADX INFO: renamed from: c */
    public final fn1 f11507c;

    /* JADX INFO: renamed from: d */
    public final pn1 f11508d;

    /* JADX INFO: renamed from: e */
    public final vn1 f11509e;

    /* JADX INFO: renamed from: f */
    public boolean f11510f;

    /* JADX INFO: renamed from: v */
    public final qt0 f11511v;

    /* JADX INFO: renamed from: o03$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2586a extends pa4 implements n91 {

        /* JADX INFO: renamed from: a */
        public int f11512a;

        public C2586a(Continuation<? super C2586a> continuation) {
            super(1, continuation);
        }

        @Override // p000.AbstractC2620on
        public final Continuation create(Continuation continuation) {
            return o03.this.new C2586a(continuation);
        }

        @Override // p000.n91
        public final Object invoke(Object obj) {
            return ((C2586a) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.f11512a;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                pn1 pn1Var = o03.this.f11508d;
                this.f11512a = 1;
                kj0 kj0Var = in0.f7320a;
                Object objM11678K = ym4.m11678K(cj0.f2297b, new dz2((yy2) pn1Var, null), this);
                if (objM11678K != vz1.getCOROUTINE_SUSPENDED()) {
                    objM11678K = Unit.INSTANCE;
                }
                if (objM11678K == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public o03(ck1 ck1Var, ln1 ln1Var, rn1 rn1Var, fn1 fn1Var, pn1 pn1Var, vn1 vn1Var) {
        ck1Var.getClass();
        ln1Var.getClass();
        rn1Var.getClass();
        fn1Var.getClass();
        pn1Var.getClass();
        vn1Var.getClass();
        this.f11505a = ck1Var;
        this.f11506b = ln1Var;
        this.f11507c = fn1Var;
        this.f11508d = pn1Var;
        this.f11509e = vn1Var;
        mw2 mw2Var = mw2.f10847a;
        ViewTreeObserverOnGlobalLayoutListenerC1093a viewTreeObserverOnGlobalLayoutListenerC1093a = (ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var;
        Context context = viewTreeObserverOnGlobalLayoutListenerC1093a.f3046e;
        context.getClass();
        mw2Var.getClass();
        this.f11510f = mw2.m7588a(context, null);
        this.f11511v = new qt0();
        viewTreeObserverOnGlobalLayoutListenerC1093a.m2605b(this);
        ((iy2) ln1Var).mo237d(this);
        xd4.m11264f(true, new C2586a(null));
    }

    @Override // p000.xn1
    /* JADX INFO: renamed from: a */
    public final void mo2002a(en1 en1Var) {
        en1Var.getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "NotificationsManager.removeForegroundLifecycleListener(listener: " + en1Var + ')', null);
        ((bx2) this.f11507c).f1833l.m9400e(en1Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.xn1
    /* JADX INFO: renamed from: b */
    public final Object mo2003b(boolean z, Continuation continuation) {
        t03 t03Var;
        if (continuation instanceof t03) {
            t03Var = (t03) continuation;
            int i = t03Var.f15786c;
            if ((i & Integer.MIN_VALUE) != 0) {
                t03Var.f15786c = i - Integer.MIN_VALUE;
            } else {
                t03Var = new t03(this, continuation);
            }
        } else {
            t03Var = new t03(this, continuation);
        }
        Object objM11266h = t03Var.f15784a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = t03Var.f15786c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM11266h);
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, "NotificationsManager.requestPermission()", null);
            u03 u03Var = new u03(this, z, null);
            t03Var.f15786c = 1;
            objM11266h = xd4.m11266h(u03Var, t03Var);
            if (objM11266h == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objM11266h);
        }
        Boolean bool = (Boolean) objM11266h;
        if (bool != null) {
            return bool;
        }
        qd2 qd2Var2 = qd2.f14085a;
        qd2.m9188c(gc2.ERROR, "Could not prompt for notification permission, the main thread is unavailable", null);
        return Boolean.FALSE;
    }

    @Override // p000.xn1
    /* JADX INFO: renamed from: c */
    public final void mo2004c(zm1 zm1Var) {
        zm1Var.getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "NotificationsManager.removeClickListener(listener: " + zm1Var + ')', null);
        ((bx2) this.f11507c).f1834m.m9400e(zm1Var);
    }

    @Override // p000.xn1
    /* JADX INFO: renamed from: d */
    public final void mo2005d(io1 io1Var) {
        io1Var.getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "NotificationsManager.removePermissionObserver(observer: " + io1Var + ')', null);
        this.f11511v.m9400e(io1Var);
    }

    @Override // p000.xn1
    /* JADX INFO: renamed from: e */
    public final void mo2006e() {
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "NotificationsManager.clearAllNotifications()", null);
        xd4.m11264f(true, new p03(this, null));
    }

    @Override // p000.xn1
    /* JADX INFO: renamed from: f */
    public final void mo2007f(zm1 zm1Var) {
        zm1Var.getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "NotificationsManager.addClickListener(handler: " + zm1Var + ')', null);
        bx2 bx2Var = (bx2) this.f11507c;
        C2869ud<JSONArray> c2869ud = bx2Var.f1835n;
        qt0 qt0Var = bx2Var.f1834m;
        qt0Var.mo237d(zm1Var);
        if (h10.m4393w0(qt0Var.f14378a) && h10.m4393w0(c2869ud)) {
            for (JSONArray jSONArray : c2869ud) {
                mw2 mw2Var = mw2.f10847a;
                mp1 mp1Var = bx2Var.f1823b;
                mw2Var.getClass();
                qt0Var.m9399b(new cx2(mw2.m7589b(jSONArray, mp1Var)));
            }
            c2869ud.clear();
        }
    }

    @Override // p000.xn1
    /* JADX INFO: renamed from: g */
    public final void mo2008g(io1 io1Var) {
        io1Var.getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "NotificationsManager.addPermissionObserver(observer: " + io1Var + ')', null);
        this.f11511v.mo237d(io1Var);
    }

    @Override // p000.xn1
    /* JADX INFO: renamed from: h */
    public final void mo2009h(en1 en1Var) {
        en1Var.getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "NotificationsManager.addForegroundLifecycleListener(listener: " + en1Var + ')', null);
        ((bx2) this.f11507c).f1833l.mo237d(en1Var);
    }

    @Override // p000.xn1
    /* JADX INFO: renamed from: i */
    public final boolean mo2010i() {
        return this.f11510f;
    }

    @Override // p000.xn1
    /* JADX INFO: renamed from: j */
    public final void mo2011j(String str) {
        str.getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "NotificationsManager.removeGroupedNotifications(group: " + str + ')', null);
        xd4.m11264f(true, new r03(this, str, null));
    }

    @Override // p000.xn1
    /* JADX INFO: renamed from: k */
    public final void mo2012k(int i) {
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "NotificationsManager.removeNotification(id: " + i + ')', null);
        xd4.m11264f(true, new s03(this, i, null));
    }

    @Override // p000.xn1
    /* JADX INFO: renamed from: l */
    public final boolean mo2013l() {
        Boolean bool = (Boolean) ((jf3) ((iy2) this.f11506b).f7622d).m6470a("OneSignal", "USER_RESOLVED_PERMISSION_android.permission.POST_NOTIFICATIONS", Boolean.TYPE, Boolean.FALSE);
        bool.getClass();
        return !bool.booleanValue();
    }

    /* JADX INFO: renamed from: m */
    public final void m7937m(boolean z) {
        boolean z2 = this.f11510f;
        this.f11510f = z;
        if (z2 != z) {
            this.f11511v.m9399b(new v03(z));
        }
    }

    @Override // p000.bk1
    /* JADX INFO: renamed from: z */
    public final void mo325z(boolean z) {
        xd4.m11263e(new q03(this));
    }

    @Override // p000.bk1
    /* JADX INFO: renamed from: o */
    public final void mo324o() {
    }
}
