package p000;

import android.app.Activity;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;

/* JADX INFO: renamed from: dd */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1310dd extends C2946w5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC1093a f3591a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Runnable f3592b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC1093a f3593c;

    public C1310dd(ViewTreeObserverOnGlobalLayoutListenerC1093a viewTreeObserverOnGlobalLayoutListenerC1093a, Runnable runnable, ViewTreeObserverOnGlobalLayoutListenerC1093a viewTreeObserverOnGlobalLayoutListenerC1093a2) {
        this.f3591a = viewTreeObserverOnGlobalLayoutListenerC1093a;
        this.f3592b = runnable;
        this.f3593c = viewTreeObserverOnGlobalLayoutListenerC1093a2;
    }

    @Override // p000.C2946w5, p000.zj1
    /* JADX INFO: renamed from: a */
    public final void mo3043a(Activity activity) {
        activity.getClass();
        ViewTreeObserverOnGlobalLayoutListenerC1093a viewTreeObserverOnGlobalLayoutListenerC1093a = this.f3591a;
        viewTreeObserverOnGlobalLayoutListenerC1093a.getClass();
        viewTreeObserverOnGlobalLayoutListenerC1093a.f3042a.m9400e(this);
        AndroidUtils.f3031a.getClass();
        boolean zM2596f = AndroidUtils.m2596f(activity);
        Runnable runnable = this.f3592b;
        if (zM2596f) {
            runnable.run();
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC1093a viewTreeObserverOnGlobalLayoutListenerC1093a2 = this.f3593c;
        viewTreeObserverOnGlobalLayoutListenerC1093a2.getClass();
        runnable.getClass();
        runnable.toString();
        activity.getWindow().getDecorView().post(new RunnableC0473bd((Object) viewTreeObserverOnGlobalLayoutListenerC1093a2, runnable, (Object) viewTreeObserverOnGlobalLayoutListenerC1093a2, 0));
    }
}
