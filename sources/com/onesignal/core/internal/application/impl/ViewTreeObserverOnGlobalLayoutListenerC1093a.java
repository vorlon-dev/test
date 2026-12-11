package com.onesignal.core.internal.application.impl;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.ViewTreeObserver;
import com.onesignal.common.AndroidUtils;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.AbstractC2425a;
import p000.C0518cd;
import p000.C0522cg;
import p000.C1384ed;
import p000.C1435fd;
import p000.C1477gd;
import p000.C1518hd;
import p000.C1566id;
import p000.C2361jd;
import p000.C2410kd;
import p000.EnumC2913vc;
import p000.RunnableC0473bd;
import p000.bk1;
import p000.ck1;
import p000.gc2;
import p000.k61;
import p000.nt4;
import p000.nz1;
import p000.qd2;
import p000.qt0;
import p000.si0;
import p000.vz1;
import p000.w43;
import p000.z80;
import p000.zj1;

/* JADX INFO: renamed from: com.onesignal.core.internal.application.impl.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1093a implements ck1, Application.ActivityLifecycleCallbacks, ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: B */
    public static volatile ViewTreeObserverOnGlobalLayoutListenerC1093a f3040B;
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: A */
    public final b f3041A;

    /* JADX INFO: renamed from: a */
    public final qt0 f3042a = new qt0();

    /* JADX INFO: renamed from: b */
    public final qt0 f3043b = new qt0();

    /* JADX INFO: renamed from: c */
    public final qt0 f3044c = new qt0();

    /* JADX INFO: renamed from: d */
    public EnumC2913vc f3045d = EnumC2913vc.APP_CLOSE;

    /* JADX INFO: renamed from: e */
    public Context f3046e;

    /* JADX INFO: renamed from: f */
    public Activity f3047f;

    /* JADX INFO: renamed from: v */
    public boolean f3048v;

    /* JADX INFO: renamed from: w */
    public int f3049w;

    /* JADX INFO: renamed from: x */
    public boolean f3050x;

    /* JADX INFO: renamed from: y */
    public final Set f3051y;

    /* JADX INFO: renamed from: z */
    public boolean f3052z;

    public ViewTreeObserverOnGlobalLayoutListenerC1093a() {
        Set setSynchronizedSet = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        setSynchronizedSet.getClass();
        this.f3051y = setSynchronizedSet;
        this.f3041A = new b();
    }

    /* JADX INFO: renamed from: a */
    public final void m2604a(zj1 zj1Var) {
        zj1Var.getClass();
        this.f3042a.mo237d(zj1Var);
        Activity activity = this.f3047f;
        if (activity != null) {
            zj1Var.mo3043a(activity);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2605b(bk1 bk1Var) {
        this.f3043b.mo237d(bk1Var);
        if (this.f3047f != null) {
            bk1Var.mo325z(true);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2606c() {
        if (m2608e() && !this.f3048v) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, "ApplicationService.handleFocus: application never lost focus", null);
            return;
        }
        String str = "ApplicationService.handleFocus: application is now in focus, nextResumeIsFirstActivity=" + this.f3048v;
        qd2 qd2Var2 = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, str, null);
        this.f3048v = false;
        if (this.f3045d != EnumC2913vc.NOTIFICATION_CLICK) {
            m2610g(EnumC2913vc.APP_OPEN);
        }
        this.f3043b.m9398a(C1384ed.f4257a);
    }

    /* JADX INFO: renamed from: d */
    public final void m2607d() {
        if (!m2608e()) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, "ApplicationService.handleLostFocus: application already out of focus", null);
        } else {
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, "ApplicationService.handleLostFocus: application is now out of focus", null);
            m2610g(EnumC2913vc.APP_CLOSE);
            this.f3043b.m9398a(C1435fd.f4952a);
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m2608e() {
        EnumC2913vc enumC2913vc = this.f3045d;
        enumC2913vc.getClass();
        if (enumC2913vc == EnumC2913vc.APP_OPEN) {
            return true;
        }
        EnumC2913vc enumC2913vc2 = this.f3045d;
        enumC2913vc2.getClass();
        return enumC2913vc2 == EnumC2913vc.NOTIFICATION_CLICK;
    }

    /* JADX INFO: renamed from: f */
    public final void m2609f(Activity activity) {
        this.f3047f = activity;
        String str = "ApplicationService: current activity=" + this.f3047f;
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, str, null);
        if (activity != null) {
            this.f3042a.m9398a(new C0518cd(activity));
            try {
                activity.getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(this);
            } catch (RuntimeException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m2610g(EnumC2913vc enumC2913vc) {
        enumC2913vc.getClass();
        this.f3045d = enumC2913vc;
    }

    /* JADX INFO: renamed from: h */
    public final void m2611h(Context context) {
        context.getClass();
        boolean z = this.f3052z;
        this.f3046e = context;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        Application application = (Application) applicationContext;
        if (!this.f3052z) {
            this.f3052z = true;
            if (this.f3046e == null) {
                this.f3046e = application;
            }
            application.registerActivityLifecycleCallbacks(this);
            application.registerComponentCallbacks(this.f3041A);
        }
        if (!z) {
            boolean z2 = context instanceof Activity;
            boolean z3 = this.f3047f == null;
            if (!z3 || z2) {
                m2610g(EnumC2913vc.APP_OPEN);
                if (z3 && z2) {
                    Activity activity = (Activity) context;
                    m2609f(activity);
                    this.f3051y.add(activity);
                    this.f3049w = 1;
                    this.f3048v = false;
                }
            } else {
                this.f3048v = true;
                m2610g(EnumC2913vc.APP_CLOSE);
            }
        }
        String str = "ApplicationService.init: entryState=" + this.f3045d;
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, str, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m2612i(z80 z80Var) {
        C2410kd c2410kd;
        if (z80Var instanceof C2410kd) {
            c2410kd = (C2410kd) z80Var;
            int i = c2410kd.f9104c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2410kd.f9104c = i - Integer.MIN_VALUE;
            } else {
                c2410kd = new C2410kd(this, z80Var);
            }
        } else {
            c2410kd = new C2410kd(this, z80Var);
        }
        Object obj = c2410kd.f9102a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c2410kd.f9104c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            Activity activity = this.f3047f;
            if (activity == null) {
                return Boolean.FALSE;
            }
            nt4 nt4Var = new nt4();
            activity.getWindow().getDecorView().post(new RunnableC0473bd((Object) this, (Runnable) new k61(nt4Var, 4), (Object) this, 0));
            c2410kd.f9104c = 1;
            if (nt4Var.f11356a.receive(c2410kd) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0073  */
    /* JADX WARN: Code duplicated, block: B:33:0x007b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0092 A[Catch: NoClassDefFoundError -> 0x00e9, TryCatch #1 {NoClassDefFoundError -> 0x00e9, blocks: (B:37:0x008e, B:39:0x0092, B:41:0x00ad, B:43:0x00b3, B:45:0x00b7), top: B:66:0x008e }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0124  */
    /* JADX WARN: Code duplicated, block: B:60:0x0138  */
    /* JADX WARN: Code duplicated, block: B:66:0x008e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0087, code lost:
    
        if (p000.t93.m9976k(100, r0) == r1) goto L59;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0087 -> B:22:0x0055). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m2613j(p000.z80 r12) {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a.m2613j(z80):java.lang.Object");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        String str = "ApplicationService.onActivityCreated(" + this.f3049w + ',' + this.f3045d + "): " + activity;
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, str, null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
        String str = "ApplicationService.onActivityDestroyed(" + this.f3049w + ',' + this.f3045d + "): " + activity;
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, str, null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
        String str = "ApplicationService.onActivityPaused(" + this.f3049w + ',' + this.f3045d + "): " + activity;
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, str, null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
        String str = "ApplicationService.onActivityResumed(" + this.f3049w + ',' + this.f3045d + "): " + activity;
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, str, null);
        if (activity instanceof w43) {
            return;
        }
        if (!nz1.m7903b(this.f3047f, activity)) {
            m2609f(activity);
        }
        if ((!m2608e() || this.f3048v) && !this.f3050x) {
            Set set = this.f3051y;
            set.clear();
            set.add(activity);
            this.f3049w = 1;
            m2606c();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
        String str = "ApplicationService.onActivityStarted(" + this.f3049w + ',' + this.f3045d + "): " + activity;
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, str, null);
        boolean zM7903b = nz1.m7903b(this.f3047f, activity);
        Set set = this.f3051y;
        if (zM7903b && set.contains(activity)) {
            return;
        }
        boolean z = activity instanceof w43;
        boolean z2 = this.f3050x;
        if (!z && this.f3047f == null && !z2) {
            this.f3048v = true;
        }
        if (!z && !nz1.m7903b(this.f3047f, activity)) {
            m2609f(activity);
        }
        boolean zAdd = set.add(activity);
        if (!z && ((!m2608e() || this.f3048v) && !this.f3050x)) {
            set.clear();
            set.add(activity);
            this.f3049w = 1;
            m2606c();
            return;
        }
        if (!z && z2) {
            this.f3050x = false;
        } else if (zAdd) {
            this.f3049w++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Activity activity2;
        activity.getClass();
        String str = "ApplicationService.onActivityStopped(" + this.f3049w + ',' + this.f3045d + "): " + activity;
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, str, null);
        boolean z = activity instanceof w43;
        if (!z) {
            this.f3050x = activity.isChangingConfigurations();
        }
        if (z || !this.f3050x) {
            if (this.f3051y.remove(activity)) {
                int i = this.f3049w - 1;
                this.f3049w = i;
                if (i <= 0) {
                    this.f3049w = 0;
                    if (!z || (activity2 = this.f3047f) != null) {
                        m2609f(null);
                        m2607d();
                    } else if (z && activity2 == null && this.f3045d == EnumC2913vc.NOTIFICATION_CLICK) {
                        m2610g(EnumC2913vc.APP_CLOSE);
                    }
                } else if (z && this.f3047f == null && this.f3045d == EnumC2913vc.NOTIFICATION_CLICK) {
                    m2610g(EnumC2913vc.APP_CLOSE);
                }
            } else if (z) {
                m2610g(EnumC2913vc.APP_CLOSE);
            }
        }
        this.f3042a.m9398a(new C1477gd(activity));
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f3044c.m9398a(C1518hd.f6508a);
    }

    /* JADX INFO: renamed from: com.onesignal.core.internal.application.impl.a$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class a {
        public /* synthetic */ a(si0 si0Var) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.onesignal.core.internal.application.impl.a$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class b implements ComponentCallbacks {
        public b() {
        }

        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(Configuration configuration) {
            configuration.getClass();
            ViewTreeObserverOnGlobalLayoutListenerC1093a viewTreeObserverOnGlobalLayoutListenerC1093a = ViewTreeObserverOnGlobalLayoutListenerC1093a.this;
            Activity activity = viewTreeObserverOnGlobalLayoutListenerC1093a.f3047f;
            if (activity != null) {
                AndroidUtils.f3031a.getClass();
                try {
                    if ((activity.getPackageManager().getActivityInfo(activity.getComponentName(), 0).configChanges & 128) != 0) {
                        int i = configuration.orientation;
                        Activity activity2 = viewTreeObserverOnGlobalLayoutListenerC1093a.f3047f;
                        activity2.getClass();
                        qt0 qt0Var = viewTreeObserverOnGlobalLayoutListenerC1093a.f3042a;
                        if (i == 1) {
                            qd2 qd2Var = qd2.f14085a;
                            qd2.m9188c(gc2.DEBUG, "ApplicationService.onOrientationChanged: Configuration Orientation Change: PORTRAIT (" + i + ") on activity: " + activity2, null);
                        } else if (i == 2) {
                            qd2 qd2Var2 = qd2.f14085a;
                            qd2.m9188c(gc2.DEBUG, "ApplicationService.onOrientationChanged: Configuration Orientation Change: LANDSCAPE (" + i + ") on activity: " + activity2, null);
                        }
                        viewTreeObserverOnGlobalLayoutListenerC1093a.m2607d();
                        qt0Var.m9398a(new C1566id(activity2));
                        qt0Var.m9398a(new C2361jd(activity2));
                        activity2.getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC1093a);
                        viewTreeObserverOnGlobalLayoutListenerC1093a.m2606c();
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
        }
    }
}
