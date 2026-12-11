package p000;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xa2 implements InterfaceC0512c8 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ pa2 f18834a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Activity f18835b;

    public xa2(pa2 pa2Var, Activity activity) {
        this.f18834a = pa2Var;
        this.f18835b = activity;
    }

    @Override // p000.InterfaceC0512c8
    /* JADX INFO: renamed from: a */
    public final void mo1862a() {
        pa2 pa2Var = this.f18834a;
        ((ViewTreeObserverOnGlobalLayoutListenerC1093a) pa2Var.f13282b).m2605b(new va2(pa2Var));
        sr2.f15659a.getClass();
        Activity activity = this.f18835b;
        activity.getClass();
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + activity.getPackageName()));
        activity.startActivity(intent);
    }

    @Override // p000.InterfaceC0512c8
    /* JADX INFO: renamed from: b */
    public final void mo1863b() throws Exception {
        pa2 pa2Var = this.f18834a;
        pa2Var.f13283c.m8987a(Boolean.FALSE);
        pa2Var.f13285e.m9398a(wa2.f18180a);
    }
}
