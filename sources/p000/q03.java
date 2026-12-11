package p000;

import android.content.Context;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import com.onesignal.notifications.internal.restoration.impl.NotificationRestoreWorkManager;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class q03 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ o03 f13792a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q03(o03 o03Var) {
        super(0);
        this.f13792a = o03Var;
    }

    @Override // p000.l91
    public final Object invoke() {
        o03 o03Var = this.f13792a;
        ck1 ck1Var = o03Var.f11505a;
        try {
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var).f3046e;
            context.getClass();
            NotificationRestoreWorkManager.Companion.getClass();
            NotificationRestoreWorkManager.C1105a.m2630a(context, false);
        } catch (Exception e) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "Exception in notification restore enqueue", e);
        } catch (LinkageError e2) {
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "LinkageError in notification restore enqueue", e2);
        }
        mw2 mw2Var = mw2.f10847a;
        Context context2 = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var).f3046e;
        context2.getClass();
        mw2Var.getClass();
        o03Var.m7937m(mw2.m7588a(context2, null));
        return Unit.INSTANCE;
    }
}
