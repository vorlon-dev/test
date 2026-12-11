package p000;

import android.content.Context;
import android.os.Bundle;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class si3 extends oa1 implements l91 {
    public si3(Object obj) {
        super(0, obj, ri3.class, "installationIdFlag", "installationIdFlag()Lcom/onesignal/notifications/internal/registration/impl/FCMTokenProvider$InstallationIdFlag;", 0);
    }

    @Override // p000.l91
    public final Object invoke() {
        String string;
        Object obj;
        ri3 ri3Var = (ri3) this.receiver;
        ri3.C2747a c2747a = ri3.Companion;
        ri3Var.getClass();
        AndroidUtils androidUtils = AndroidUtils.f3031a;
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ri3Var.f14782d).f3046e;
        context.getClass();
        androidUtils.getClass();
        Bundle bundleM2593c = AndroidUtils.m2593c(context);
        boolean z = bundleM2593c != null ? bundleM2593c.getBoolean("firebase_messaging_installation_id_enabled") : false;
        if (bundleM2593c == null || (obj = bundleM2593c.get("firebase_messaging_installation_id_enabled")) == null || (string = obj.toString()) == null) {
            string = "not set";
        }
        return new zv0.C3110a(z, string);
    }
}
