package p000;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* JADX INFO: renamed from: vb */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2912vb implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC2696qb f17568a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2952wb f17569b;

    public C2912vb(C2952wb c2952wb, ViewTreeObserverOnGlobalLayoutListenerC2696qb viewTreeObserverOnGlobalLayoutListenerC2696qb) {
        this.f17569b = c2952wb;
        this.f17568a = viewTreeObserverOnGlobalLayoutListenerC2696qb;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ViewTreeObserver viewTreeObserver = this.f17569b.f18191V.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f17568a);
        }
    }
}
