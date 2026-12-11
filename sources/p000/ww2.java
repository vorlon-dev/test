package p000;

import android.content.Context;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import com.onesignal.notifications.internal.ingress.C1102b;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ww2 implements fp1 {

    /* JADX INFO: renamed from: a */
    public final ck1 f18578a;

    public ww2(ck1 ck1Var) {
        ck1Var.getClass();
        this.f18578a = ck1Var;
    }

    @Override // p000.fp1
    public final void start() {
        try {
            C1102b c1102b = C1102b.f3081a;
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f18578a).f3046e;
            context.getClass();
            c1102b.getClass();
            C1102b.m2626a(context);
        } catch (Exception e) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.WARN, "Notification ingress startup drain scheduling failed", e);
        }
    }
}
