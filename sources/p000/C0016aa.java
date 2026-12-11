package p000;

import com.pichillilorenzo.flutter_inappwebview_android.in_app_browser.InAppBrowserActivity;

/* JADX INFO: renamed from: aa */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0016aa implements f33 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InAppBrowserActivity f174a;

    public C0016aa(InAppBrowserActivity inAppBrowserActivity) {
        this.f174a = inAppBrowserActivity;
    }

    @Override // p000.f33
    /* JADX INFO: renamed from: a */
    public final void mo268a(d50 d50Var) {
        InAppBrowserActivity inAppBrowserActivity = this.f174a;
        AbstractC2557na delegate = inAppBrowserActivity.getDelegate();
        delegate.mo7689a();
        inAppBrowserActivity.getSavedStateRegistry().m6921a("androidx:appcompat");
        delegate.mo7691d();
    }
}
