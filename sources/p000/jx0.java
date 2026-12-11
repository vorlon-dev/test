package p000;

import android.content.Context;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jx0 implements el1, fp1, ep1 {
    public static final C2391a Companion = new C2391a(null);

    /* JADX INFO: renamed from: e */
    public static final mr0 f8763e = mr0.f10746a;

    /* JADX INFO: renamed from: a */
    public final g60 f8764a;

    /* JADX INFO: renamed from: b */
    public final ck1 f8765b;

    /* JADX INFO: renamed from: c */
    public final qx0 f8766c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f8767d;

    /* JADX INFO: renamed from: jx0$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2392b extends o52 implements l91 {
        public C2392b() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            C2391a c2391a = jx0.Companion;
            jx0 jx0Var = jx0.this;
            jx0Var.getClass();
            try {
                Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) jx0Var.f8765b).f3046e;
                context.getClass();
                return context;
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    public jx0(g60 g60Var, ck1 ck1Var) {
        Object objInvoke;
        Object objInvoke2;
        g60Var.getClass();
        ck1Var.getClass();
        this.f8764a = g60Var;
        this.f8765b = ck1Var;
        qx0 qx0Var = new qx0();
        this.f8766c = qx0Var;
        qd2 qd2Var = qd2.f14085a;
        gc2 gc2Var = gc2.DEBUG;
        qd2.m9188c(gc2Var, "OneSignal: FeatureManager initializing from cached config features", null);
        mr0 mr0Var = f8763e;
        mr0Var.getClass();
        t54 t54Var = t54.f15872a;
        C2392b c2392b = new C2392b();
        t54Var.getClass();
        w54 w54Var = t54.f15873b;
        s54 s54Var = new s54(c2392b);
        w54Var.getClass();
        wb3 wb3Var = w54Var.f18068a;
        v54 v54Var = new v54(w54Var, s54Var);
        synchronized (wb3Var) {
            objInvoke = v54Var.invoke();
        }
        r54 r54Var = (r54) objInvoke;
        qd2.m9188c(gc2Var, "OneSignal: startup flags source=" + r54Var.f14593a + " enabled=" + r54Var.f14594b, null);
        try {
            List<String> sdkRemoteFeatureFlags = ((e60) g60Var.m10556a()).getSdkRemoteFeatureFlags();
            sdkRemoteFeatureFlags.getClass();
            wb3 wb3Var2 = qx0Var.f14431a;
            px0 px0Var = new px0(qx0Var, r54Var, sdkRemoteFeatureFlags, mr0Var);
            synchronized (wb3Var2) {
                objInvoke2 = px0Var.invoke();
            }
            m6607c((List) objInvoke2);
        } catch (Throwable th) {
            qd2.m9188c(gc2.ERROR, "OneSignal: Failed to initialize feature states from cached config", th);
            qx0 qx0Var2 = this.f8766c;
            mr0 mr0Var2 = mr0.f10746a;
            qx0Var2.getClass();
            wb3 wb3Var3 = qx0Var2.f14431a;
            px0 px0Var2 = new px0(qx0Var2, r54Var, mr0Var2, mr0Var);
            synchronized (wb3Var3) {
                px0Var2.invoke();
            }
        }
        this.f8764a.f17448b.mo237d(this);
    }

    /* JADX INFO: renamed from: c */
    public static void m6607c(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ok0 ok0Var = (ok0) it.next();
            String str = "OneSignal: Feature " + ok0Var.f11884a + " changed remotely to " + ok0Var.f11885b + " but is NEXT_RUN, keeping current run value=" + ok0Var.f11886c;
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.INFO, str, null);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6608a(uw0 uw0Var) {
        uw0Var.getClass();
        qx0 qx0Var = this.f8766c;
        qx0Var.getClass();
        return ((Boolean) qx0Var.f14431a.m10974a(new mx0(qx0Var, uw0Var))).booleanValue();
    }

    @Override // p000.ep1
    /* JADX INFO: renamed from: b */
    public final void mo3433b(gm2 gm2Var, String str) {
        gm2Var.getClass();
        str.getClass();
        if (gm2Var.f6023c.equals("sdkRemoteFeatureFlags") || gm2Var.f6023c.equals("sdkRemoteFeatureFlagMetadata")) {
            String str2 = "OneSignal: FeatureManager.onModelUpdated(property=" + gm2Var.f6023c + ", tag=" + str + ')';
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, str2, null);
            if (this.f8767d && gm2Var.f6023c.equals("sdkRemoteFeatureFlags")) {
                m6609d();
            }
            try {
                m6610e((e60) this.f8764a.m10556a());
            } catch (Throwable th) {
                qd2.m9188c(gc2.ERROR, "OneSignal: Failed to refresh features on model update", th);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m6609d() {
        try {
            t54 t54Var = t54.f15872a;
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f8765b).f3046e;
            context.getClass();
            nx0 nx0Var = new nx0(this);
            t54Var.getClass();
            w54 w54Var = t54.f15873b;
            mf3 mf3Var = new mf3(context);
            w54Var.getClass();
            wb3 wb3Var = w54Var.f18070c;
            u54 u54Var = new u54(nx0Var, mf3Var);
            synchronized (wb3Var) {
                u54Var.invoke();
            }
        } catch (Throwable th) {
            String strM7638n = n32.m7638n(th, new StringBuilder("OneSignal: failed to mirror startup flags: "));
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, strM7638n, th);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m6610e(e60 e60Var) {
        Object objInvoke;
        qx0 qx0Var = this.f8766c;
        List<String> sdkRemoteFeatureFlags = e60Var.getSdkRemoteFeatureFlags();
        mr0 mr0Var = f8763e;
        qx0Var.getClass();
        sdkRemoteFeatureFlags.getClass();
        mr0Var.getClass();
        wb3 wb3Var = qx0Var.f14431a;
        ox0 ox0Var = new ox0(qx0Var, sdkRemoteFeatureFlags, false, mr0Var);
        synchronized (wb3Var) {
            objInvoke = ox0Var.invoke();
        }
        m6607c((List) objInvoke);
    }

    @Override // p000.ep1
    /* JADX INFO: renamed from: p */
    public final void mo3434p(fm2 fm2Var, String str) {
        e60 e60Var = (e60) fm2Var;
        e60Var.getClass();
        str.getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "OneSignal: FeatureManager.onModelReplaced(tag=" + str + ')', null);
        if (this.f8767d) {
            m6609d();
        }
        if (str.equals("HYDRATE") || str.equals("NORMAL")) {
            try {
                m6610e(e60Var);
            } catch (Throwable th) {
                qd2.m9188c(gc2.ERROR, "OneSignal: Failed to refresh features on model replace", th);
            }
        }
    }

    @Override // p000.fp1
    public final void start() {
        this.f8767d = true;
        m6609d();
    }

    /* JADX INFO: renamed from: jx0$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2391a {
        public /* synthetic */ C2391a(si0 si0Var) {
            this();
        }

        private C2391a() {
        }
    }
}
