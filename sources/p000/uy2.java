package p000;

import android.app.Activity;
import android.content.Intent;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class uy2 implements InterfaceC0512c8 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ iy2 f17359a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Activity f17360b;

    public uy2(iy2 iy2Var, Activity activity) {
        this.f17359a = iy2Var;
        this.f17360b = activity;
    }

    @Override // p000.InterfaceC0512c8
    /* JADX INFO: renamed from: a */
    public final void mo1862a() {
        iy2 iy2Var = this.f17359a;
        ((ViewTreeObserverOnGlobalLayoutListenerC1093a) iy2Var.f7621c).m2605b(new ty2(iy2Var));
        tr2.f16462a.getClass();
        Activity activity = this.f17360b;
        activity.getClass();
        Intent intent = new Intent();
        intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        intent.addFlags(268435456);
        intent.putExtra("app_package", activity.getPackageName());
        intent.putExtra("app_uid", activity.getApplicationInfo().uid);
        intent.putExtra("android.provider.extra.APP_PACKAGE", activity.getPackageName());
        activity.startActivity(intent);
    }

    @Override // p000.InterfaceC0512c8
    /* JADX INFO: renamed from: b */
    public final void mo1863b() throws Exception {
        iy2.C2136b c2136b = iy2.Companion;
        this.f17359a.m5807i(false);
    }
}
