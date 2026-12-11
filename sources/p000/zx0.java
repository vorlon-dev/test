package p000;

import android.content.Context;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zx0 implements fl1 {

    /* JADX INFO: renamed from: a */
    public final ck1 f20803a;

    /* JADX INFO: renamed from: b */
    public final g60 f20804b;

    /* JADX INFO: renamed from: c */
    public final bb4 f20805c;

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f20806d;

    /* JADX INFO: renamed from: zx0$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3114a extends o52 implements l91 {
        public C3114a() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) zx0.this.f20803a).f3046e;
            context.getClass();
            return new C2825t8(context);
        }
    }

    public zx0(ck1 ck1Var, g60 g60Var) {
        ck1Var.getClass();
        g60Var.getClass();
        this.f20803a = ck1Var;
        this.f20804b = g60Var;
        this.f20805c = new bb4(new C3114a());
        this.f20806d = new AtomicBoolean(false);
    }

    /* JADX INFO: renamed from: a */
    public final String m12093a() {
        try {
            e60 e60Var = (e60) this.f20804b.m10556a();
            boolean zIsInitializedWithRemote = e60Var.isInitializedWithRemote();
            String appId = e60Var.getAppId();
            String dashboardSenderAppId = e60Var.getDashboardSenderAppId();
            String googleProjectNumber = e60Var.getGoogleProjectNumber();
            appId.getClass();
            if (!zIsInitializedWithRemote || !nz1.m7903b(dashboardSenderAppId, appId)) {
                googleProjectNumber = null;
            }
            String strM1290a = ((C2825t8) this.f20805c.getValue()).m9954a(googleProjectNumber).m1290a();
            if (this.f20806d.compareAndSet(false, true)) {
                String strConcat = "HttpClient: OneSignal-Fid-Env ".concat(strM1290a);
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.DEBUG, strConcat, null);
            }
            return strM1290a;
        } catch (Throwable th) {
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, "HttpClient: OneSignal-Fid-Env probe failed", th);
            return "";
        }
    }
}
