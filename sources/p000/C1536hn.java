package p000;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.io.IOException;

/* JADX INFO: renamed from: hn */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1536hn implements hk1 {
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a */
    public final ck1 f6717a;

    /* JADX INFO: renamed from: b */
    public final mn1 f6718b;

    /* JADX INFO: renamed from: c */
    public final uk1 f6719c;

    /* JADX INFO: renamed from: d */
    public final int f6720d;

    /* JADX INFO: renamed from: e */
    public int f6721e;

    private C1536hn(ck1 ck1Var, mn1 mn1Var, uk1 uk1Var, int i) {
        this.f6717a = ck1Var;
        this.f6718b = mn1Var;
        this.f6719c = uk1Var;
        this.f6720d = i;
        this.f6721e = -1;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m4529a() {
        ck1 ck1Var = this.f6717a;
        int i = this.f6721e;
        if (i != -1) {
            return i == 1;
        }
        try {
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var).f3046e;
            context.getClass();
            PackageManager packageManager = context.getPackageManager();
            Context context2 = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var).f3046e;
            context2.getClass();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context2.getPackageName(), 128);
            applicationInfo.getClass();
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                this.f6721e = !"DISABLE".equals(bundle.getString("com.onesignal.BadgeCount")) ? 1 : 0;
            } else {
                this.f6721e = 1;
            }
        } catch (PackageManager.NameNotFoundException e) {
            this.f6721e = 0;
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "Error reading meta-data tag 'com.onesignal.BadgeCount'. Disabling badge setting.", e);
        }
        return this.f6721e == 1;
    }

    /* JADX INFO: renamed from: b */
    public final void m4530b() throws IOException {
        int i;
        if (m4529a()) {
            mw2 mw2Var = mw2.f10847a;
            ViewTreeObserverOnGlobalLayoutListenerC1093a viewTreeObserverOnGlobalLayoutListenerC1093a = (ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f6717a;
            Context context = viewTreeObserverOnGlobalLayoutListenerC1093a.f3046e;
            context.getClass();
            mw2Var.getClass();
            if (!mw2.m7588a(context, null) || (i = this.f6720d) >= 26) {
                return;
            }
            if (i < 23) {
                zl3 zl3Var = new zl3();
                d13 d13VarM1955a = ((ch0) this.f6719c).m1955a();
                String string = ((wy2) this.f6718b).m11138a().toString();
                gn1.f6036a.getClass();
                AbstractC2606oe.m8066U(d13VarM1955a, "notification", null, string, null, null, String.valueOf(gn1.f6037b), new C1576in(zl3Var), 122);
                m4531c(zl3Var.f20617a);
                return;
            }
            Context context2 = viewTreeObserverOnGlobalLayoutListenerC1093a.f3046e;
            context2.getClass();
            int i2 = 0;
            for (StatusBarNotification statusBarNotification : mw2.m7590c(context2)) {
                mw2.f10847a.getClass();
                if (!mw2.m7594g(statusBarNotification)) {
                    i2++;
                }
            }
            m4531c(i2);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4531c(int i) {
        if (m4529a() && this.f6720d < 26) {
            try {
                Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f6717a).f3046e;
                context.getClass();
                g24.m4007a(context, i);
            } catch (f24 unused) {
            }
        }
    }

    /* JADX INFO: renamed from: hn$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class a {
        public /* synthetic */ a(si0 si0Var) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ C1536hn(ck1 ck1Var, mn1 mn1Var, uk1 uk1Var, int i, si0 si0Var) {
        this(ck1Var, mn1Var, uk1Var, i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1536hn(ck1 ck1Var, mn1 mn1Var, uk1 uk1Var) {
        this(ck1Var, mn1Var, uk1Var, Build.VERSION.SDK_INT);
        ck1Var.getClass();
        mn1Var.getClass();
        uk1Var.getClass();
    }
}
